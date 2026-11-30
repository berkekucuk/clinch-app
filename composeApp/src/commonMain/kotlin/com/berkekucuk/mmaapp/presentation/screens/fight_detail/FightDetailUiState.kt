package com.berkekucuk.mmaapp.presentation.screens.fight_detail

import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.model.Fight
import com.berkekucuk.mmaapp.domain.model.OddsMethod

data class FightDetailUiState(
    val isRefreshing: Boolean = false,
    val fight: Fight? = null,
    val fighterRanks: Map<String, Int> = emptyMap(),
    val error: AppError? = null,
    val showSignInSheet: Boolean = false,
    val showSignInSuccess: Boolean = false,

    // Notifications
    val isNotificationEnabled: Boolean = false,
    val showNotificationDialog: Boolean = false,
    val showNotificationSettingsDialog: Boolean = false,
    val showFullScreenIntentSettingsDialog: Boolean = false,
    val isSubmittingNotification: Boolean = false,

    // Predictions
    val showPredictionBoard: Boolean = false,
    val predictedWinnerId: String? = null,
    val showPredictionDialog: Boolean = false,
    val pendingPredictionFighterId: String? = null,
    val pendingPredictionMethod: OddsMethod? = null,
    val pendingPredictionRound: Int? = null,
    val isSubmittingPrediction: Boolean = false,
)