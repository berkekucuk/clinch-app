package com.berkekucuk.mmaapp.presentation.screens.feed_detail

import com.berkekucuk.mmaapp.domain.enums.ReportReason
import com.berkekucuk.mmaapp.domain.model.FeedComment

sealed interface FeedDetailUiAction {
    data object OnBackClicked : FeedDetailUiAction
    data object OnRefresh : FeedDetailUiAction
    data object OnEditPostClicked : FeedDetailUiAction
    data object OnDeletePostClicked : FeedDetailUiAction
    data object OnConfirmDeletePost : FeedDetailUiAction
    data object OnDismissDeletePostDialog : FeedDetailUiAction
    data object OnLoadOlderComments : FeedDetailUiAction
    data class OnCommentInputChanged(val text: String) : FeedDetailUiAction
    data object OnSendClicked : FeedDetailUiAction
    data class OnUserClicked(val userId: String) : FeedDetailUiAction
    data class OnDeleteClicked(val comment: FeedComment) : FeedDetailUiAction
    data class OnReplyClicked(val comment: FeedComment) : FeedDetailUiAction
    data object OnCancelReply : FeedDetailUiAction
    data class OnToggleReplies(val parentId: String) : FeedDetailUiAction
    data object OnConfirmDelete : FeedDetailUiAction
    data object OnDismissDeleteDialog : FeedDetailUiAction
    data class OnReportClicked(val commentId: String) : FeedDetailUiAction
    data class OnReportReasonChanged(val reason: ReportReason) : FeedDetailUiAction
    data object OnSubmitReport : FeedDetailUiAction
    data object OnDismissReportDialog : FeedDetailUiAction
    data object OnMessageShown : FeedDetailUiAction
}
