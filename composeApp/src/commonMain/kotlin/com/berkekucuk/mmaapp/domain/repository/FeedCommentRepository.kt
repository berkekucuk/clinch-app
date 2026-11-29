package com.berkekucuk.mmaapp.domain.repository

import com.berkekucuk.mmaapp.domain.model.FeedComment
import kotlinx.coroutines.flow.Flow

interface FeedCommentRepository {
    fun getComments(postId: String): Flow<List<FeedComment>>
    suspend fun refreshComments(postId: String, force: Boolean = false): Result<Boolean>
    suspend fun loadOlderComments(postId: String): Result<Boolean>
    suspend fun addComment(postId: String, content: String, replyToCommentId: String? = null): Result<Unit>
    suspend fun deleteComment(postId: String, comment: FeedComment): Result<Int>
}
