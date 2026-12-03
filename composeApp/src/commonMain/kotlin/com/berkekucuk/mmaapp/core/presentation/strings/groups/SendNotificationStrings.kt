package com.berkekucuk.mmaapp.core.presentation.strings.groups

import com.berkekucuk.mmaapp.domain.enums.NotificationTarget

data class SendNotificationStrings(
    val title: String,
    val send: String,
    val section: String,
    val fieldTitle: String,
    val fieldBody: String,
    val fieldEventId: String,
    val fieldTarget: String,
    val fieldUsernames: String,
    val confirmTitle: String,
    val confirmMessage: (title: String, body: String, target: String) -> String,
    val targetLabel: (NotificationTarget) -> String,
    val userCount: (Int) -> String,
)
