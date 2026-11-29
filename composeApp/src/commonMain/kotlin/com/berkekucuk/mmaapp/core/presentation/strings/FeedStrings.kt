package com.berkekucuk.mmaapp.core.presentation.strings

data class FeedStrings(
    val title: String,
    val detailTitle: String,
    val edit: String,
    val editTitle: String,
    val editSave: String,
    val editTitleTr: String,
    val editSummaryTr: String,
    val editTitleEn: String,
    val editSummaryEn: String,
    val deleteTitle: String,
    val deleteConfirm: String,
    val viewOnXWithUsername: (String) -> String,
    val playVideo: String,
)
