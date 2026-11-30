package com.berkekucuk.mmaapp.presentation.screens.menu

sealed interface MenuUiAction {
    data object OnProfileClicked : MenuUiAction
    data object OnProfileEditClicked : MenuUiAction
    data object OnSettingsClicked : MenuUiAction
    data object OnSignOutClicked : MenuUiAction
    data object OnDismissSignOutDialog : MenuUiAction
    data object OnConfirmSignOut : MenuUiAction
    data object OnSendNotificationClicked : MenuUiAction
    data object OnSnackbarDismissed : MenuUiAction
    data object OnSignInSuccess : MenuUiAction
    data class OnSignInFailed(val error: Throwable) : MenuUiAction
}