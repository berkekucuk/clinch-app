package com.berkekucuk.mmaapp.presentation.screens.feed

import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.model.FeedPost

data class FeedUiState(
    val isRefreshing: Boolean = false,
    val posts: List<FeedPost> = emptyList(),
    val error: AppError? = null,
    val currentPage: Int = 0,
    val canGoNext: Boolean = true,
)
