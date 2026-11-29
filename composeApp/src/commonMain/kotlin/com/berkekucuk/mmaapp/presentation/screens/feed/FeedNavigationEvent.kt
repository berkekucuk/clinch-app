package com.berkekucuk.mmaapp.presentation.screens.feed

sealed interface FeedNavigationEvent {
    data class ToFeedDetail(val postId: String) : FeedNavigationEvent
}
