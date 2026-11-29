package com.berkekucuk.mmaapp.presentation.screens.feed_edit

sealed interface FeedEditUiAction {
    data object OnBackClicked : FeedEditUiAction
    data class OnTitleTrChanged(val text: String) : FeedEditUiAction
    data class OnSummaryTrChanged(val text: String) : FeedEditUiAction
    data class OnTitleEnChanged(val text: String) : FeedEditUiAction
    data class OnSummaryEnChanged(val text: String) : FeedEditUiAction
    data object OnSaveClicked : FeedEditUiAction
    data object OnMessageShown : FeedEditUiAction
}
