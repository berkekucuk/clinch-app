package com.berkekucuk.mmaapp.presentation.components

import androidx.compose.foundation.layout.BoxScope
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

private const val MIN_REFRESH_INDICATOR_MS = 600L

@Composable
fun AppPullToRefreshBox(
    isRefreshing: Boolean,
    onRefresh: () -> Unit,
    modifier: Modifier = Modifier,
    content: @Composable BoxScope.() -> Unit
) {
    var isHoldingIndicator by remember { mutableStateOf(false) }

    LaunchedEffect(isHoldingIndicator) {
        if (isHoldingIndicator) {
            delay(MIN_REFRESH_INDICATOR_MS.milliseconds)
            isHoldingIndicator = false
        }
    }

    PullToRefreshBox(
        isRefreshing = isRefreshing || isHoldingIndicator,
        onRefresh = {
            isHoldingIndicator = true
            onRefresh()
        },
        modifier = modifier,
        content = content
    )
}
