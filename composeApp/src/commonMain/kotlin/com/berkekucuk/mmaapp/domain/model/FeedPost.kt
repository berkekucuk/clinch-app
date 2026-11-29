package com.berkekucuk.mmaapp.domain.model

import androidx.compose.runtime.Immutable
import kotlin.time.Instant

enum class FeedMediaType {
    PHOTO, VIDEO, NONE;

    companion object {
        fun fromValue(value: String?): FeedMediaType = when (value?.lowercase()) {
            "photo" -> PHOTO
            "video" -> VIDEO
            else -> NONE
        }
    }
}

@Immutable
data class FeedPost(
    val id: String,
    val tweetUrl: String,
    val authorName: String,
    val authorUsername: String,
    val authorAvatarUrl: String?,
    val titleTr: String,
    val summaryTr: String,
    val titleEn: String,
    val summaryEn: String,
    val mediaType: FeedMediaType,
    val mediaUrl: String?,
    val videoUrl: String?,
    val mediaAspectRatio: Float?,
    val fighterNames: List<String>,
    val publishedAt: Instant,
    val commentCount: Int = 0,
)
