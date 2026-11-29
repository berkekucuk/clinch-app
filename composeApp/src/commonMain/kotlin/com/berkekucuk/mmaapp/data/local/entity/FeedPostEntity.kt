package com.berkekucuk.mmaapp.data.local.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import kotlin.time.Instant

@Entity(
    tableName = "x_feed_posts",
    indices = [Index(value = ["published_at"])]
)
data class FeedPostEntity(
    @PrimaryKey @ColumnInfo(name = "id") val id: String,
    @ColumnInfo(name = "tweet_id") val tweetId: String,
    @ColumnInfo(name = "tweet_url") val tweetUrl: String,
    @ColumnInfo(name = "author_name") val authorName: String,
    @ColumnInfo(name = "author_username") val authorUsername: String,
    @ColumnInfo(name = "author_avatar_url") val authorAvatarUrl: String? = null,
    @ColumnInfo(name = "title_tr") val titleTr: String,
    @ColumnInfo(name = "summary_tr") val summaryTr: String,
    @ColumnInfo(name = "title_en") val titleEn: String,
    @ColumnInfo(name = "summary_en") val summaryEn: String,
    @ColumnInfo(name = "media_type") val mediaType: String,
    @ColumnInfo(name = "media_url") val mediaUrl: String? = null,
    @ColumnInfo(name = "video_url") val videoUrl: String? = null,
    @ColumnInfo(name = "media_width") val mediaWidth: Int? = null,
    @ColumnInfo(name = "media_height") val mediaHeight: Int? = null,
    @ColumnInfo(name = "fighter_names") val fighterNames: List<String>,
    @ColumnInfo(name = "published_at") val publishedAt: Instant,
    @ColumnInfo(name = "comment_count", defaultValue = "0") val commentCount: Int = 0,
)
