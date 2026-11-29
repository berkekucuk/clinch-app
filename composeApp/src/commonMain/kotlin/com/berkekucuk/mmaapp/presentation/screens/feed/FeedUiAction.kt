package com.berkekucuk.mmaapp.presentation.screens.feed

sealed interface FeedUiAction {
    data object OnRefresh : FeedUiAction
    data object OnNextPage : FeedUiAction
    data object OnPreviousPage : FeedUiAction
    data class OnPostClicked(val postId: String) : FeedUiAction
}
