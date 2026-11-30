package com.berkekucuk.mmaapp.presentation.screens.profile

import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.enums.BanAction
import com.berkekucuk.mmaapp.domain.enums.ProfileSuccessMessage
import com.berkekucuk.mmaapp.domain.enums.ReportReason
import com.berkekucuk.mmaapp.domain.model.UserProfile
import com.berkekucuk.mmaapp.domain.model.Prediction

data class ProfileUiState(
    val isRefreshing: Boolean = false,
    val profile: UserProfile? = null,
    val isProfileUnavailable: Boolean = false,
    val isBlockedByMe: Boolean = false,
    val predictions: List<Prediction> = emptyList(),
    val isOwner: Boolean = false,
    val canModerate: Boolean = false,
    val showReportDialog: Boolean = false,
    val showBlockDialog: Boolean = false,
    val reportReason: ReportReason? = null,
    val isReporting: Boolean = false,
    val pendingBanAction: BanAction? = null,
    val isSubmittingBan: Boolean = false,
    val successMessage: ProfileSuccessMessage? = null,
    val error: AppError? = null,
    val currentPage: Int = 0,
    val canGoNext: Boolean = true,
)
