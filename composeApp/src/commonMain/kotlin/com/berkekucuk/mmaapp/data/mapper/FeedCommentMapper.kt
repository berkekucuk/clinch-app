package com.berkekucuk.mmaapp.data.mapper

import com.berkekucuk.mmaapp.data.remote.dto.FeedCommentDto
import com.berkekucuk.mmaapp.domain.model.FeedComment

fun FeedCommentDto.toDomain(): FeedComment = FeedComment(
    id = id,
    postId = postId,
    userId = userId,
    content = content,
    createdAt = createdAt,
    username = username ?: "",
    avatarUrl = avatarUrl ?: "",
    parentId = parentId,
    replyToUserId = replyToUserId,
    replyToUsername = replyToUsername,
)
