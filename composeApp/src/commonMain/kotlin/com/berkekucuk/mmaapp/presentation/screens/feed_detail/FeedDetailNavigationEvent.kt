package com.berkekucuk.mmaapp.presentation.screens.feed_detail

sealed interface FeedDetailNavigationEvent {
    data object Back : FeedDetailNavigationEvent
    data class ToUserProfile(val userId: String) : FeedDetailNavigationEvent
    data class ToEditPost(val postId: String) : FeedDetailNavigationEvent
}
