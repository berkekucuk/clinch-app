package com.berkekucuk.mmaapp.data.mapper

import com.berkekucuk.mmaapp.data.local.entity.FeedPostEntity
import com.berkekucuk.mmaapp.data.remote.dto.FeedPostDto
import com.berkekucuk.mmaapp.domain.model.FeedMediaType
import com.berkekucuk.mmaapp.domain.model.FeedPost

fun FeedPostDto.toEntity(): FeedPostEntity {
    return FeedPostEntity(
        id = id,
        tweetId = tweetId,
        tweetUrl = tweetUrl,
        authorName = authorName,
        authorUsername = authorUsername,
        authorAvatarUrl = authorAvatarUrl?.takeIf { it.isNotBlank() },
        titleTr = titleTr,
        summaryTr = summaryTr,
        titleEn = titleEn,
        summaryEn = summaryEn,
        mediaType = mediaType,
        mediaUrl = mediaUrl?.takeIf { it.isNotBlank() },
        videoUrl = videoUrl?.takeIf { it.isNotBlank() },
        mediaWidth = mediaWidth,
        mediaHeight = mediaHeight,
        fighterNames = fighterNames.orEmpty(),
        publishedAt = publishedAt,
        commentCount = commentCount,
    )
}

fun FeedPostEntity.toDomain(): FeedPost {
    val type = FeedMediaType.fromValue(mediaType)
    return FeedPost(
        id = id,
        tweetUrl = tweetUrl,
        authorName = authorName,
        authorUsername = authorUsername,
        authorAvatarUrl = authorAvatarUrl,
        titleTr = titleTr,
        summaryTr = summaryTr,
        titleEn = titleEn,
        summaryEn = summaryEn,
        mediaType = if (type == FeedMediaType.PHOTO && mediaUrl == null) FeedMediaType.NONE else type,
        mediaUrl = mediaUrl,
        videoUrl = videoUrl,
        mediaAspectRatio = mediaAspectRatio(mediaWidth, mediaHeight),
        fighterNames = fighterNames,
        publishedAt = publishedAt,
        commentCount = commentCount,
    )
}

private fun mediaAspectRatio(width: Int?, height: Int?): Float? {
    if (width == null || height == null || width <= 0 || height <= 0) return null
    return width.toFloat() / height
}
