package com.berkekucuk.mmaapp.presentation.screens.blocked_users

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.berkekucuk.mmaapp.core.utils.AppErrorMapper
import com.berkekucuk.mmaapp.domain.repository.UserRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class BlockedUsersViewModel(
    private val userRepository: UserRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(BlockedUsersUiState())
    val state = _state.asStateFlow()
    private val _navigation = MutableSharedFlow<BlockedUsersNavigationEvent>()
    val navigation = _navigation.asSharedFlow()

    init {
        loadBlockedUsers()
    }

    private fun loadBlockedUsers(isRefreshing: Boolean = false) {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = isRefreshing, error = null) }
            userRepository.getBlockedUsers()
                .onSuccess { users ->
                    _state.update { it.copy(blockedUsers = users, isLoading = false, isRefreshing = false, loadError = null) }
                }
                .onFailure { e ->
                    val error = AppErrorMapper.map(e)
                    _state.update {
                        if (it.blockedUsers.isEmpty()) {
                            it.copy(isLoading = false, isRefreshing = false, loadError = error)
                        } else {
                            it.copy(isLoading = false, isRefreshing = false, error = error)
                        }
                    }
                }
        }
    }

    private fun unblockUser(userId: String) {
        viewModelScope.launch {
            userRepository.unblockUser(userId)
                .onSuccess {
                    _state.update { state -> state.copy(blockedUsers = state.blockedUsers.filterNot { it.id == userId }) }
                }
                .onFailure { e ->
                    _state.update { it.copy(error = AppErrorMapper.map(e)) }
                }
        }
    }

    fun onAction(action: BlockedUsersUiAction) {
        when (action) {
            BlockedUsersUiAction.OnBackClicked -> navigateTo(BlockedUsersNavigationEvent.Back)
            BlockedUsersUiAction.OnRefresh -> loadBlockedUsers(isRefreshing = true)
            is BlockedUsersUiAction.OnUnblockClicked -> unblockUser(action.userId)
            BlockedUsersUiAction.OnErrorShown -> _state.update { it.copy(error = null) }
        }
    }

    private fun navigateTo(event: BlockedUsersNavigationEvent) {
        viewModelScope.launch { _navigation.emit(event) }
    }
}
