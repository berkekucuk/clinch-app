package com.berkekucuk.mmaapp.presentation.screens.fight_detail

import com.berkekucuk.mmaapp.domain.model.OddsMethod

sealed interface FightDetailUiAction {
    data class OnFighterClicked(val fighterId: String): FightDetailUiAction
    data object OnBackClicked: FightDetailUiAction
    data object OnRefresh: FightDetailUiAction
    data class OnEventClicked(val eventId: String): FightDetailUiAction
    data object OnSnackbarDismissed: FightDetailUiAction
    data object OnLeaderboardClicked: FightDetailUiAction
    data object OnRankingClicked: FightDetailUiAction

    // Notifications
    data object OnNotificationIconClicked: FightDetailUiAction
    data class OnSubmitNotificationClicked(val isAlarm: Boolean = false): FightDetailUiAction
    data object OnDismissNotificationDialog: FightDetailUiAction
    data object OnOpenNotificationSettingsClicked: FightDetailUiAction
    data object OnDismissNotificationSettingsDialog: FightDetailUiAction
    data object OnOpenFullScreenIntentSettingsClicked: FightDetailUiAction
    data object OnDismissFullScreenIntentSettingsDialog: FightDetailUiAction

    // Predictions
    data class OnPredictClicked(val predictedWinnerId: String): FightDetailUiAction
    data class OnPredictionMethodSelected(val method: OddsMethod?): FightDetailUiAction
    data class OnPredictionRoundSelected(val round: Int?): FightDetailUiAction
    data class OnSubmitPredictionClicked(val predictedWinnerId: String): FightDetailUiAction
    data object OnDismissPredictionDialog: FightDetailUiAction

    // Auth
    data object OnDismissSignInSheet: FightDetailUiAction
    data object OnSignInSuccess: FightDetailUiAction
    data class OnSignInFailed(val error: Throwable): FightDetailUiAction
}