package com.berkekucuk.mmaapp.data.repository

import com.berkekucuk.mmaapp.core.utils.RateLimiter
import com.berkekucuk.mmaapp.core.utils.runSuspendCatching
import com.berkekucuk.mmaapp.data.local.dao.FeedDao
import com.berkekucuk.mmaapp.data.mapper.toDomain
import com.berkekucuk.mmaapp.data.mapper.toEntity
import com.berkekucuk.mmaapp.data.remote.datasource.FeedRemoteDataSource
import com.berkekucuk.mmaapp.domain.model.FeedPost
import com.berkekucuk.mmaapp.domain.repository.FeedRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map

class FeedRepositoryImpl(
    private val remoteDataSource: FeedRemoteDataSource,
    private val dao: FeedDao,
    private val rateLimiter: RateLimiter
) : FeedRepository {

    private fun syncKey(limit: Int, offset: Int) = "sync_x_feed_limit_${limit}_offset_${offset}"
    private fun postSyncKey(id: String) = "sync_x_feed_post_$id"

    override fun getPosts(limit: Int, offset: Int): Flow<List<FeedPost>> {
        return dao.getPosts(limit, offset)
            .map { entities ->
                entities.map { it.toDomain() }
            }
            .distinctUntilChanged()
            .flowOn(Dispatchers.Default)
    }

    override suspend fun syncPosts(limit: Int, offset: Int): Result<Unit> {
        val key = syncKey(limit, offset)
        return runSuspendCatching(Dispatchers.Default) {
            if (!rateLimiter.shouldFetch(key)) {
                return@runSuspendCatching
            }

            val remotePosts = remoteDataSource.fetchPosts(limit, offset).map { it.toEntity() }

            if (offset == 0) {
                dao.replacePosts(remotePosts)
            } else if (remotePosts.isNotEmpty()) {
                dao.upsertPosts(remotePosts)
            }
        }.onFailure {
            rateLimiter.reset(key)
        }
    }

    override suspend fun hasData(offset: Int): Boolean {
        return dao.hasPosts(offset)
    }

    override fun getPost(id: String): Flow<FeedPost?> {
        return dao.getPost(id)
            .map { it?.toDomain() }
            .distinctUntilChanged()
            .flowOn(Dispatchers.Default)
    }

    override suspend fun adjustCommentCount(id: String, delta: Int) {
        runSuspendCatching(Dispatchers.Default) {
            dao.adjustCommentCount(id, delta)
        }
    }

    override suspend fun updatePost(
        id: String,
        titleTr: String,
        summaryTr: String,
        titleEn: String,
        summaryEn: String,
    ): Result<Unit> {
        return runSuspendCatching(Dispatchers.Default) {
            val dto = remoteDataSource.updatePost(id, titleTr, summaryTr, titleEn, summaryEn)
            dao.upsertPosts(listOf(dto.toEntity()))
        }
    }

    override suspend fun deletePost(id: String): Result<Unit> {
        return runSuspendCatching(Dispatchers.Default) {
            remoteDataSource.deletePost(id)
            dao.deletePost(id)
        }
    }

    override suspend fun syncPost(id: String): Result<Unit> {
        val key = postSyncKey(id)
        return runSuspendCatching(Dispatchers.Default) {
            if (!rateLimiter.shouldFetch(key)) {
                return@runSuspendCatching
            }
            val dto = remoteDataSource.fetchPost(id) ?: return@runSuspendCatching
            dao.upsertPosts(listOf(dto.toEntity()))
        }.onFailure {
            rateLimiter.reset(key)
        }
    }
}
