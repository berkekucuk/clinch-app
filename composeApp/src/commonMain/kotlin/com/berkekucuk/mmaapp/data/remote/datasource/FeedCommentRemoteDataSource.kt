package com.berkekucuk.mmaapp.data.remote.datasource

import com.berkekucuk.mmaapp.data.remote.dto.FeedCommentDto
import kotlin.time.Instant

interface FeedCommentRemoteDataSource {
    suspend fun fetchComments(
        postId: String,
        limit: Int,
        beforeCreatedAt: Instant? = null,
        beforeId: String? = null,
    ): List<FeedCommentDto>
    suspend fun addComment(postId: String, content: String, replyToCommentId: String?): FeedCommentDto
    suspend fun deleteComment(commentId: String)
}
