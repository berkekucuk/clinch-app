package com.berkekucuk.mmaapp.presentation.screens.feed_edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.berkekucuk.mmaapp.core.app.Route
import com.berkekucuk.mmaapp.core.utils.AppErrorMapper
import com.berkekucuk.mmaapp.domain.repository.FeedRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FeedEditViewModel(
    private val repository: FeedRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val postId = savedStateHandle.toRoute<Route.FeedEdit>().postId

    private val _state = MutableStateFlow(FeedEditUiState())
    val state: StateFlow<FeedEditUiState> = _state.asStateFlow()
    private val _navigation = MutableSharedFlow<FeedEditNavigationEvent>()
    val navigation = _navigation.asSharedFlow()

    init {
        loadPost()
    }

    private fun loadPost() {
        viewModelScope.launch {
            val post = repository.getPost(postId).filterNotNull().first()
            _state.update {
                it.copy(
                    isLoaded = true,
                    titleTr = post.titleTr,
                    summaryTr = post.summaryTr,
                    titleEn = post.titleEn,
                    summaryEn = post.summaryEn,
                )
            }
        }
    }

    fun onAction(action: FeedEditUiAction) {
        when (action) {
            is FeedEditUiAction.OnBackClicked -> navigateTo(FeedEditNavigationEvent.Back)
            is FeedEditUiAction.OnTitleTrChanged -> _state.update { it.copy(titleTr = action.text) }
            is FeedEditUiAction.OnSummaryTrChanged -> _state.update { it.copy(summaryTr = action.text) }
            is FeedEditUiAction.OnTitleEnChanged -> _state.update { it.copy(titleEn = action.text) }
            is FeedEditUiAction.OnSummaryEnChanged -> _state.update { it.copy(summaryEn = action.text) }
            is FeedEditUiAction.OnSaveClicked -> save()
            is FeedEditUiAction.OnMessageShown -> _state.update { it.copy(error = null) }
        }
    }

    private fun save() {
        val currentState = _state.value
        if (!currentState.canSave) return

        viewModelScope.launch {
            _state.update { it.copy(isSaving = true, error = null) }
            repository.updatePost(
                id = postId,
                titleTr = currentState.titleTr.trim(),
                summaryTr = currentState.summaryTr.trim(),
                titleEn = currentState.titleEn.trim(),
                summaryEn = currentState.summaryEn.trim(),
            )
                .onSuccess {
                    _state.update { it.copy(isSaving = false) }
                    _navigation.emit(FeedEditNavigationEvent.Back)
                }
                .onFailure { e ->
                    _state.update { it.copy(isSaving = false, error = AppErrorMapper.map(e)) }
                }
        }
    }

    private fun navigateTo(event: FeedEditNavigationEvent) {
        viewModelScope.launch {
            _navigation.emit(event)
        }
    }
}
