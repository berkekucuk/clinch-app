package com.berkekucuk.mmaapp.presentation.screens.feed

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.berkekucuk.mmaapp.core.utils.AppErrorMapper
import com.berkekucuk.mmaapp.domain.repository.FeedRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FeedViewModel(
    private val repository: FeedRepository,
) : ViewModel() {

    companion object {
        const val PAGE_SIZE = 20
    }

    private val _state = MutableStateFlow(FeedUiState())
    val state: StateFlow<FeedUiState> = _state.asStateFlow()
    private val _navigation = MutableSharedFlow<FeedNavigationEvent>()
    val navigation = _navigation.asSharedFlow()

    private val currentPageFlow = MutableStateFlow(0)

    private var syncJob: Job? = null

    init {
        observePosts()
        syncPosts()
    }

    @OptIn(ExperimentalCoroutinesApi::class)
    private fun observePosts() {
        viewModelScope.launch {
            currentPageFlow
                .flatMapLatest { page ->
                    repository.getPosts(limit = PAGE_SIZE, offset = page * PAGE_SIZE)
                }
                .collect { posts ->
                    _state.update {
                        it.copy(
                            posts = posts,
                            canGoNext = posts.size == PAGE_SIZE
                        )
                    }
                }
        }
    }

    private fun syncPosts(isRefreshing: Boolean = false) {
        if (syncJob?.isActive == true) return

        syncJob = viewModelScope.launch {
            _state.update { it.copy(isRefreshing = isRefreshing, error = null) }

            val offset = currentPageFlow.value * PAGE_SIZE

            repository.syncPosts(limit = PAGE_SIZE, offset = offset)
                .onSuccess {
                    _state.update { it.copy(isRefreshing = false) }
                }
                .onFailure { e ->
                    val error = if (!repository.hasData(offset)) {
                        AppErrorMapper.map(e)
                    } else null
                    _state.update { it.copy(isRefreshing = false, error = error) }
                }
        }
    }

    fun onAction(action: FeedUiAction) {
        when (action) {
            is FeedUiAction.OnRefresh -> syncPosts(isRefreshing = true)
            is FeedUiAction.OnNextPage -> nextPage()
            is FeedUiAction.OnPreviousPage -> previousPage()
            is FeedUiAction.OnPostClicked -> navigateTo(FeedNavigationEvent.ToFeedDetail(action.postId))
        }
    }

    private fun nextPage() {
        val currentState = _state.value
        if (!currentState.canGoNext || currentState.isRefreshing || syncJob?.isActive == true) return

        val nextPage = currentPageFlow.value + 1

        _state.update {
            it.copy(
                currentPage = nextPage,
                canGoNext = false
            )
        }

        currentPageFlow.value = nextPage
        syncPosts(isRefreshing = true)
    }

    private fun previousPage() {
        val currentState = _state.value
        if (currentPageFlow.value <= 0 || currentState.isRefreshing || syncJob?.isActive == true) return

        val prevPage = currentPageFlow.value - 1

        _state.update {
            it.copy(
                currentPage = prevPage,
                canGoNext = false
            )
        }

        currentPageFlow.value = prevPage
    }

    private fun navigateTo(event: FeedNavigationEvent) {
        viewModelScope.launch {
            _navigation.emit(event)
        }
    }
}
