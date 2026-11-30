package com.berkekucuk.mmaapp.presentation.screens.fight_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.berkekucuk.mmaapp.core.app.Route
import com.berkekucuk.mmaapp.core.utils.AppErrorMapper
import com.berkekucuk.mmaapp.core.utils.AppError
import com.berkekucuk.mmaapp.domain.repository.AuthRepository
import com.berkekucuk.mmaapp.domain.repository.NotificationRepository
import com.berkekucuk.mmaapp.domain.repository.PredictionRepository
import com.berkekucuk.mmaapp.core.storage.NotificationStorage
import com.berkekucuk.mmaapp.domain.model.Fight
import com.berkekucuk.mmaapp.domain.repository.FightRepository
import com.berkekucuk.mmaapp.domain.repository.WeightClassRepository
import com.berkekucuk.mmaapp.domain.usecase.SyncUserDataUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FightDetailViewModel(
    private val fightRepository: FightRepository,
    private val weightClassRepository: WeightClassRepository,
    private val authRepository: AuthRepository,
    private val notificationRepository: NotificationRepository,
    private val predictionRepository: PredictionRepository,
    private val notificationStorage: NotificationStorage,
    private val syncUserData: SyncUserDataUseCase,
    private val savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val route = savedStateHandle.toRoute<Route.FightDetail>()
    private val fightId: String = route.fightId
    private val fighterId: String? = route.fighterId
    val fromEventDetail: Boolean = route.fromEventDetail
    private val _state = MutableStateFlow(FightDetailUiState())
    val state = _state.asStateFlow()
    private val _navigation = MutableSharedFlow<FightDetailNavigationEvent>()
    val navigation = _navigation.asSharedFlow()
    private var refreshJob: Job? = null
    private var currentUserId: String? = null

    init {
        observeAuthState()
        observeFight()
        observeFighterRanks()
        syncFight()
    }

    private fun observeAuthState() {
        viewModelScope.launch {
            authRepository.currentUserId
                .collectLatest { userId ->
                    currentUserId = userId

                    if (userId != null) {
                        coroutineScope {
                            launch {
                                notificationRepository.getFightNotificationStatus(fightId, userId)
                                    .collect { isEnabled ->
                                        _state.update { it.copy(isNotificationEnabled = isEnabled) }
                                    }
                            }
                            launch {
                                predictionRepository.getPredictedWinnerId(fightId, userId)
                                    .collect { predictedId ->
                                        _state.update { it.copy(predictedWinnerId = predictedId) }
                                    }
                            }
                        }
                    } else {
                        _state.update {
                            it.copy(
                                isNotificationEnabled = false,
                                predictedWinnerId = null
                            )
                        }
                    }
                }
        }
    }

    private fun observeFight() {
        viewModelScope.launch {
            fightRepository.getFight(fightId)
                .collect { fight ->
                    _state.update {
                        it.copy(
                            fight = fight,
                            showPredictionBoard = !fight.isCompleted
                        )
                    }
                }
        }
    }

    private fun observeFighterRanks() {
        viewModelScope.launch {
            _state
                .mapNotNull { it.fight?.weightClassId }
                .distinctUntilChanged()
                .collectLatest { weightClassId ->
                    weightClassRepository.getWeightClassById(weightClassId)
                        .collect { weightClass ->
                            val ranks = weightClass?.rankings.orEmpty()
                                .mapNotNull { ranked -> ranked.fighter?.fighterId?.let { it to ranked.rankNumber } }
                                .toMap()
                            _state.update { it.copy(fighterRanks = ranks) }
                        }
                }
        }
    }

    private fun syncFight(isRefreshing: Boolean = false) {
        if (refreshJob?.isActive == true) return

        refreshJob = viewModelScope.launch {
            _state.update { it.copy(isRefreshing = isRefreshing, error = null) }

            fightRepository.syncFight(fightId)
                .onSuccess {
                    _state.update { it.copy(isRefreshing = false) }
                }
                .onFailure { e ->
                    _state.update { it.copy(isRefreshing = false, error = AppErrorMapper.map(e)) }
                }
        }
    }

    fun onAction(action: FightDetailUiAction) {
        when (action) {
            is FightDetailUiAction.OnFighterClicked -> {
                if (action.fighterId == fighterId) {
                    navigateTo(FightDetailNavigationEvent.Back)
                } else {
                    navigateTo(FightDetailNavigationEvent.ToFighterDetail(action.fighterId))
                }
            }
            is FightDetailUiAction.OnBackClicked -> navigateTo(FightDetailNavigationEvent.Back)
            is FightDetailUiAction.OnRefresh -> syncFight(isRefreshing = true)
            is FightDetailUiAction.OnEventClicked -> navigateTo(FightDetailNavigationEvent.ToEventDetail(action.eventId))
            is FightDetailUiAction.OnLeaderboardClicked -> navigateTo(FightDetailNavigationEvent.ToLeaderboard)
            is FightDetailUiAction.OnRankingClicked -> _state.value.fight?.weightClassId?.let { navigateTo(FightDetailNavigationEvent.ToRankingDetail(it)) }
            is FightDetailUiAction.OnSnackbarDismissed -> {
                _state.update { it.copy(error = null, showSignInSuccess = false) }
            }

            // Notifications
            is FightDetailUiAction.OnNotificationIconClicked -> {
                if (currentUserId == null) {
                    _state.update { it.copy(showSignInSheet = true) }
                } else {
                    _state.update { it.copy(showNotificationDialog = true) }
                }
            }
            is FightDetailUiAction.OnSubmitNotificationClicked -> submitNotification(action.isAlarm)
            is FightDetailUiAction.OnDismissNotificationDialog -> {
                _state.update { it.copy(showNotificationDialog = false) }
            }
            is FightDetailUiAction.OnOpenNotificationSettingsClicked -> {
                _state.update { it.copy(showNotificationSettingsDialog = false) }
                notificationStorage.openNotificationSettings()
            }
            is FightDetailUiAction.OnDismissNotificationSettingsDialog -> {
                _state.update { it.copy(showNotificationSettingsDialog = false) }
            }
            is FightDetailUiAction.OnOpenFullScreenIntentSettingsClicked -> {
                _state.update { it.copy(showFullScreenIntentSettingsDialog = false) }
                notificationStorage.openFullScreenIntentSettings()
            }
            is FightDetailUiAction.OnDismissFullScreenIntentSettingsDialog -> {
                _state.update { it.copy(showFullScreenIntentSettingsDialog = false) }
            }

            // Predictions
            is FightDetailUiAction.OnPredictClicked -> {
                if (currentUserId == null) {
                    _state.update { it.copy(showSignInSheet = true) }
                } else {
                    _state.update {
                        it.copy(
                            showPredictionDialog = true,
                            pendingPredictionFighterId = action.predictedWinnerId,
                            pendingPredictionMethod = null,
                            pendingPredictionRound = null,
                        )
                    }
                }
            }
            is FightDetailUiAction.OnSubmitPredictionClicked -> submitPrediction(action.predictedWinnerId)
            is FightDetailUiAction.OnDismissPredictionDialog -> {
                _state.update { it.copy(showPredictionDialog = false, pendingPredictionFighterId = null) }
            }
            is FightDetailUiAction.OnPredictionMethodSelected -> {
                _state.update { it.copy(pendingPredictionMethod = action.method, pendingPredictionRound = null) }
            }
            is FightDetailUiAction.OnPredictionRoundSelected -> {
                _state.update { it.copy(pendingPredictionRound = action.round) }
            }

            // Auth
            is FightDetailUiAction.OnDismissSignInSheet -> {
                _state.update { it.copy(showSignInSheet = false) }
            }
            is FightDetailUiAction.OnSignInSuccess -> {
                _state.update { it.copy(showSignInSuccess = true) }
                viewModelScope.launch {
                    authRepository.getAuthenticatedUserId()?.let { syncUserData(it) }
                }
            }
        }
    }

    private fun submitNotification(isAlarm: Boolean) {
        val userId = currentUserId ?: return

        val fight = _state.value.fight ?: return
        val isNotificationEnabled = _state.value.isNotificationEnabled
        if (!canToggleNotification(fight, isNotificationEnabled)) return

        viewModelScope.launch {
            if (isNotificationEnabled) {
                removeNotification(fight.fightId, userId)
            } else {
                submitNotificationWithPermissionCheck(fight.fightId, userId, isAlarm)
            }
        }
    }

    private fun canToggleNotification(fight: Fight, isNotificationEnabled: Boolean): Boolean {
        if (fight.isCompleted && !isNotificationEnabled) {
            _state.update { it.copy(error = AppError.FIGHT_OVER, showNotificationDialog = false) }
            return false
        }
        return true
    }

    private suspend fun removeNotification(fightId: String, userId: String) {
        _state.update { it.copy(isSubmittingNotification = true, error = null) }

        notificationRepository.removeFightNotification(fightId, userId)
            .onSuccess {
                _state.update { it.copy(showNotificationDialog = false) }
            }
            .onFailure { e ->
                _state.update { it.copy(showNotificationDialog = false, error = AppErrorMapper.map(e)) }
            }
        _state.update { it.copy(isSubmittingNotification = false) }
    }

    private suspend fun submitNotificationWithPermissionCheck(fightId: String, userId: String, isAlarm: Boolean) {
        if (!notificationStorage.load()) {
            handleMissingPermission()
            return
        }

        if (isAlarm && !notificationStorage.hasFullScreenIntentPermission()) {
            _state.update { it.copy(showFullScreenIntentSettingsDialog = true) }
            return
        }

        _state.update { it.copy(isSubmittingNotification = true, error = null) }

        notificationRepository.addFightNotification(fightId, userId, isAlarm)
            .onSuccess {
                _state.update { it.copy(showNotificationDialog = false) }
            }
            .onFailure { e ->
                _state.update { it.copy(showNotificationDialog = false, error = AppErrorMapper.map(e)) }
            }
        _state.update { it.copy(isSubmittingNotification = false) }
    }

    private fun handleMissingPermission() {
        if (notificationStorage.hasRequestedPermission()) {
            _state.update { it.copy(showNotificationSettingsDialog = true) }
        } else {
            notificationStorage.setRequestedPermission(true)
            navigateTo(FightDetailNavigationEvent.RequestNotificationPermission)
        }
    }

    private fun submitPrediction(predictedWinnerId: String) {
        if (currentUserId == null) return
        val fight = _state.value.fight ?: return

        if (fight.isCompleted) {
            _state.update { 
                it.copy(
                    error = AppError.FIGHT_OVER,
                    showPredictionDialog = false,
                    pendingPredictionFighterId = null
                ) 
            }
            return
        }

        if (!areOddsPublished(fight)) {
            _state.update { 
                it.copy(
                    error = AppError.ODDS_NOT_PUBLISHED,
                    showPredictionDialog = false,
                    pendingPredictionFighterId = null
                ) 
            }
            return
        }

        viewModelScope.launch {
            _state.update { it.copy(isSubmittingPrediction = true, error = null) }
            
            val currentState = _state.value
            predictionRepository.addPrediction(
                fightId = fight.fightId,
                predictedWinnerId = predictedWinnerId,
                method = currentState.pendingPredictionMethod,
                round = currentState.pendingPredictionRound,
            )
                .onSuccess {
                    _state.update { 
                        it.copy(
                            isSubmittingPrediction = false,
                            showPredictionDialog = false,
                            pendingPredictionFighterId = null
                        ) 
                    }
                }
                .onFailure { e ->
                    _state.update { 
                        it.copy(
                            isSubmittingPrediction = false,
                            showPredictionDialog = false,
                            pendingPredictionFighterId = null,
                            error = AppErrorMapper.map(e)
                        ) 
                    }
                }
        }
    }

    private fun areOddsPublished(fight: Fight): Boolean {
        return fight.participants.all { fight.moneyline(it.fighter.fighterId).let { odds -> odds != null && odds != 0 } }
    }

    private fun navigateTo(event: FightDetailNavigationEvent) {
        viewModelScope.launch {
            _navigation.emit(event)
        }
    }
}