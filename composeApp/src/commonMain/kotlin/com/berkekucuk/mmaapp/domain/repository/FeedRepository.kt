package com.berkekucuk.mmaapp.domain.repository

import com.berkekucuk.mmaapp.domain.model.FeedPost
import kotlinx.coroutines.flow.Flow

interface FeedRepository {
    fun getPosts(limit: Int, offset: Int): Flow<List<FeedPost>>
    suspend fun syncPosts(limit: Int, offset: Int): Result<Unit>
    suspend fun hasData(offset: Int): Boolean
    fun getPost(id: String): Flow<FeedPost?>
    suspend fun syncPost(id: String): Result<Unit>
    suspend fun adjustCommentCount(id: String, delta: Int)
    suspend fun updatePost(id: String, titleTr: String, summaryTr: String, titleEn: String, summaryEn: String): Result<Unit>
    suspend fun deletePost(id: String): Result<Unit>
}
