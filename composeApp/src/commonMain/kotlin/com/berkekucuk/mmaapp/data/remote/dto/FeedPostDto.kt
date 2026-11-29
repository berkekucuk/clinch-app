package com.berkekucuk.mmaapp.data.remote.dto

import kotlin.time.Instant
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class FeedPostDto(
    val id: String,
    @SerialName("tweet_id") val tweetId: String,
    @SerialName("tweet_url") val tweetUrl: String,
    @SerialName("author_name") val authorName: String,
    @SerialName("author_username") val authorUsername: String,
    @SerialName("author_avatar_url") val authorAvatarUrl: String? = null,
    @SerialName("ai_title_tr") val titleTr: String,
    @SerialName("ai_summary_tr") val summaryTr: String,
    @SerialName("ai_title_en") val titleEn: String,
    @SerialName("ai_summary_en") val summaryEn: String,
    @SerialName("media_type") val mediaType: String,
    @SerialName("media_url") val mediaUrl: String? = null,
    @SerialName("video_url") val videoUrl: String? = null,
    @SerialName("media_width") val mediaWidth: Int? = null,
    @SerialName("media_height") val mediaHeight: Int? = null,
    @SerialName("fighter_names") val fighterNames: List<String>? = null,
    @SerialName("published_at") val publishedAt: Instant,
    @SerialName("comment_count") val commentCount: Int = 0,
)
