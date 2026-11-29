package com.berkekucuk.mmaapp.data.repository

import com.berkekucuk.mmaapp.core.utils.RateLimiter
import com.berkekucuk.mmaapp.core.utils.runSuspendCatching
import com.berkekucuk.mmaapp.data.mapper.toDomain
import com.berkekucuk.mmaapp.data.remote.datasource.FeedCommentRemoteDataSource
import com.berkekucuk.mmaapp.domain.model.FeedComment
import com.berkekucuk.mmaapp.domain.repository.FeedCommentRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.Dispatchers

class FeedCommentRepositoryImpl(
    private val remoteDataSource: FeedCommentRemoteDataSource,
    private val rateLimiter: RateLimiter
) : FeedCommentRepository {

    private companion object {
        const val PAGE_SIZE = 20
        val OLDEST_FIRST = compareBy<FeedComment> { it.createdAt }.thenBy { it.id }
    }

    private val cache = MutableStateFlow<Map<String, List<FeedComment>>>(emptyMap())
    private val fetchMutex = Mutex()

    private fun refreshKey(postId: String) = "refresh_x_feed_comments_$postId"

    override fun getComments(postId: String): Flow<List<FeedComment>> {
        return cache
            .map { it[postId].orEmpty() }
            .distinctUntilChanged()
    }

    override suspend fun refreshComments(postId: String, force: Boolean): Result<Boolean> {
        val key = refreshKey(postId)
        return runSuspendCatching(Dispatchers.Default) {
            val canFetch = rateLimiter.shouldFetch(key)
            val cachedComments = cache.value[postId]
            if (!force && cachedComments != null && !canFetch) return@runSuspendCatching cachedComments.topLevelCount() >= PAGE_SIZE

            fetchMutex.withLock { fetchFirstPage(postId) }
        }.onFailure {
            rateLimiter.reset(key)
        }
    }

    override suspend fun loadOlderComments(postId: String): Result<Boolean> {
        return runSuspendCatching(Dispatchers.Default) {
            fetchMutex.withLock {
                val oldestComment = cache.value[postId]?.firstOrNull { it.parentId == null } ?: return@withLock false

                val olderComments = remoteDataSource.fetchComments(
                    postId = postId,
                    limit = PAGE_SIZE,
                    beforeCreatedAt = oldestComment.createdAt,
                    beforeId = oldestComment.id,
                ).map { it.toDomain() }

                addToCache(postId, olderComments)
                olderComments.topLevelCount() == PAGE_SIZE
            }
        }
    }

    override suspend fun addComment(postId: String, content: String, replyToCommentId: String?): Result<Unit> {
        return runSuspendCatching(Dispatchers.Default) {
            val comment = remoteDataSource.addComment(postId, content, replyToCommentId)
            addToCache(postId, listOf(comment.toDomain()))
        }
    }

    override suspend fun deleteComment(postId: String, comment: FeedComment): Result<Int> {
        return runSuspendCatching {
            remoteDataSource.deleteComment(comment.id)
            removeFromCache(postId, comment.id)
        }
    }

    private suspend fun fetchFirstPage(postId: String): Boolean {
        val comments = remoteDataSource.fetchComments(postId = postId, limit = PAGE_SIZE)
        cache.update { it + (postId to comments.map { comment -> comment.toDomain() }.sortedWith(OLDEST_FIRST)) }
        return comments.count { it.parentId == null } == PAGE_SIZE
    }

    private fun addToCache(postId: String, newComments: List<FeedComment>) {
        cache.update { caches ->
            val comments = (caches[postId].orEmpty() + newComments)
                .distinctBy { it.id }
                .sortedWith(OLDEST_FIRST)
            caches + (postId to comments)
        }
    }

    private fun removeFromCache(postId: String, commentId: String): Int {
        var removedCount = 0
        cache.update { caches ->
            val comments = caches[postId] ?: return@update caches
            val remaining = comments.filterNot { it.id == commentId || it.parentId == commentId }
            removedCount = comments.size - remaining.size
            caches + (postId to remaining)
        }
        return removedCount
    }

    private fun List<FeedComment>.topLevelCount(): Int = count { it.parentId == null }
}
