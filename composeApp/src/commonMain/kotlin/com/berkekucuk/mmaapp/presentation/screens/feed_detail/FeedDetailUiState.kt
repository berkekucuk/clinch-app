package com.berkekucuk.mmaapp.presentation.screens.feed_detail

import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.enums.ReportReason
import com.berkekucuk.mmaapp.domain.model.FeedPost
import com.berkekucuk.mmaapp.domain.model.FeedComment

data class FeedDetailUiState(
    val isRefreshing: Boolean = false,
    val post: FeedPost? = null,
    val comments: List<FeedComment> = emptyList(),
    val replies: Map<String, List<FeedComment>> = emptyMap(),
    val expandedReplyParentIds: Set<String> = emptySet(),
    val replyingTo: FeedComment? = null,
    val focusInputTrigger: Int = 0,
    val currentUserId: String? = null,
    val canModerate: Boolean = false,
    val showDeletePostDialog: Boolean = false,
    val isDeletingPost: Boolean = false,
    val isLoadingComments: Boolean = true,
    val commentsLoadFailed: Boolean = false,
    val isLoadingOlderComments: Boolean = false,
    val hasOlderComments: Boolean = false,
    val commentInput: String = "",
    val isSending: Boolean = false,
    val pendingDeleteComment: FeedComment? = null,
    val pendingReportCommentId: String? = null,
    val selectedReportReason: ReportReason? = null,
    val isReporting: Boolean = false,
    val isReportSent: Boolean = false,
    val scrollToCommentsTrigger: Int = 0,
    val error: AppError? = null,
)
