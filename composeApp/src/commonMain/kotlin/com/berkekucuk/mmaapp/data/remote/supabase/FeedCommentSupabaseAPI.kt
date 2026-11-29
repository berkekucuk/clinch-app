package com.berkekucuk.mmaapp.data.remote.supabase

import com.berkekucuk.mmaapp.data.remote.datasource.FeedCommentRemoteDataSource
import com.berkekucuk.mmaapp.data.remote.dto.FeedCommentDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put
import kotlin.time.Instant

class FeedCommentSupabaseAPI(
    private val client: SupabaseClient
) : FeedCommentRemoteDataSource {

    override suspend fun fetchComments(
        postId: String,
        limit: Int,
        beforeCreatedAt: Instant?,
        beforeId: String?,
    ): List<FeedCommentDto> {
        return client.postgrest.rpc(
            function = "get_x_feed_comments",
            parameters = buildJsonObject {
                put("p_post_id", postId)
                put("p_limit", limit)
                if (beforeCreatedAt != null && beforeId != null) {
                    put("p_before_created_at", beforeCreatedAt.toString())
                    put("p_before_id", beforeId)
                }
            }
        ).decodeList<FeedCommentDto>()
    }

    override suspend fun addComment(postId: String, content: String, replyToCommentId: String?): FeedCommentDto {
        return client.postgrest.rpc(
            function = "add_x_feed_comment",
            parameters = buildJsonObject {
                put("p_post_id", postId)
                put("p_content", content)
                replyToCommentId?.let { put("p_reply_to_comment_id", it) }
            }
        ).decodeList<FeedCommentDto>().first()
    }

    override suspend fun deleteComment(commentId: String) {
        client.postgrest.rpc(
            function = "delete_x_feed_comment",
            parameters = buildJsonObject {
                put("p_comment_id", commentId)
            }
        )
    }
}
