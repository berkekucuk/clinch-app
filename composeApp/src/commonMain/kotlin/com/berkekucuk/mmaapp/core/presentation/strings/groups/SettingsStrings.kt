package com.berkekucuk.mmaapp.core.presentation.strings.groups

data class SettingsStrings(
    val title: String,
    val sectionLanguage: String,
    val sectionMeasurements: String,
    val sectionOdds: String,
    val sectionTheme: String,
    val themeLight: String,
    val themeDark: String,
    val sectionBlockedUsers: String,
    val sectionBlockedUsersSub: String,
    val version: (name: String) -> String,
)
