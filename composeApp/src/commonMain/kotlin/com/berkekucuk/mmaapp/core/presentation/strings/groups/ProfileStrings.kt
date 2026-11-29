package com.berkekucuk.mmaapp.core.presentation.strings.groups

data class ProfileStrings(
    val signOut: String,
    val signOutConfirm: String,
    val tabOverview: String,
    val tabPredictions: String,
    val correctPredictions: String,
    val accuracy: String,
    val favoriteFighters: String,
    val goatFighters: String,
    val hatedFighters: String,
    val joinedDate: (String) -> String,
    val editTitle: String,
    val editPersonalInfo: String,
    val editEmail: String,
    val editFullName: String,
    val editUsernameLabel: String,
    val editSaveChanges: String,
    val editDeleteAccount: String,
    val editDeleteAccountTitle: String,
    val editDeleteAccountConfirm: String,
    val removeFighterConfirm: (String) -> String,
)
