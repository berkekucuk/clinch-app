package com.berkekucuk.mmaapp.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.ReadOnlyComposable
import com.berkekucuk.mmaapp.core.presentation.preferences.AppLanguage
import com.berkekucuk.mmaapp.core.presentation.AppTheme
import com.berkekucuk.mmaapp.domain.model.FeedPost

val FeedPost.localizedTitle: String
    @Composable @ReadOnlyComposable
    get() = if (AppTheme.strings.language == AppLanguage.TR) titleTr else titleEn

val FeedPost.localizedSummary: String
    @Composable @ReadOnlyComposable
    get() = if (AppTheme.strings.language == AppLanguage.TR) summaryTr else summaryEn
