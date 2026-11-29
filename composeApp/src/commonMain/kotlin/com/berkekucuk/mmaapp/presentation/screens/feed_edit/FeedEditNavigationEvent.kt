package com.berkekucuk.mmaapp.presentation.screens.feed_edit

sealed interface FeedEditNavigationEvent {
    data object Back : FeedEditNavigationEvent
}
