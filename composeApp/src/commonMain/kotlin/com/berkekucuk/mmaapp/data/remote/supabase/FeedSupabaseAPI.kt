package com.berkekucuk.mmaapp.data.remote.supabase

import com.berkekucuk.mmaapp.data.remote.datasource.FeedRemoteDataSource
import com.berkekucuk.mmaapp.data.remote.dto.FeedPostDto
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.postgrest
import kotlinx.serialization.json.buildJsonObject
import kotlinx.serialization.json.put

class FeedSupabaseAPI(
    private val client: SupabaseClient
) : FeedRemoteDataSource {

    override suspend fun fetchPosts(limit: Int, offset: Int): List<FeedPostDto> {
        return client.postgrest.rpc(
            function = "get_x_feed_posts",
            parameters = buildJsonObject {
                put("p_limit", limit)
                put("p_offset", offset)
            }
        ).decodeList<FeedPostDto>()
    }

    override suspend fun fetchPost(id: String): FeedPostDto? {
        return client.postgrest.rpc(
            function = "get_x_feed_post",
            parameters = buildJsonObject {
                put("p_id", id)
            }
        ).decodeList<FeedPostDto>().firstOrNull()
    }

    override suspend fun updatePost(
        id: String,
        titleTr: String,
        summaryTr: String,
        titleEn: String,
        summaryEn: String,
    ): FeedPostDto {
        return client.postgrest.rpc(
            function = "update_x_feed_post",
            parameters = buildJsonObject {
                put("p_id", id)
                put("p_title_tr", titleTr)
                put("p_summary_tr", summaryTr)
                put("p_title_en", titleEn)
                put("p_summary_en", summaryEn)
            }
        ).decodeList<FeedPostDto>().first()
    }

    override suspend fun deletePost(id: String) {
        client.postgrest.rpc(
            function = "delete_x_feed_post",
            parameters = buildJsonObject {
                put("p_id", id)
            }
        )
    }
}
