package com.berkekucuk.mmaapp.presentation.screens.feed_detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.berkekucuk.mmaapp.core.app.Route
import com.berkekucuk.mmaapp.core.utils.AppErrorMapper
import com.berkekucuk.mmaapp.domain.model.AuthState
import com.berkekucuk.mmaapp.domain.model.FeedComment
import com.berkekucuk.mmaapp.domain.repository.AuthRepository
import com.berkekucuk.mmaapp.domain.repository.FeedCommentRepository
import com.berkekucuk.mmaapp.domain.repository.FeedRepository
import com.berkekucuk.mmaapp.domain.repository.UserRepository
import com.berkekucuk.mmaapp.domain.usecase.ObserveBlockedUserIdsUseCase
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FeedDetailViewModel(
    private val repository: FeedRepository,
    private val commentRepository: FeedCommentRepository,
    private val userRepository: UserRepository,
    private val authRepository: AuthRepository,
    private val observeBlockedUserIds: ObserveBlockedUserIdsUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val postId = savedStateHandle.toRoute<Route.FeedDetail>().postId

    private val _state = MutableStateFlow(FeedDetailUiState())
    val state: StateFlow<FeedDetailUiState> = _state.asStateFlow()
    private val _navigation = MutableSharedFlow<FeedDetailNavigationEvent>()
    val navigation = _navigation.asSharedFlow()

    init {
        observePost()
        observeModerationRole()
        observeComments()
        refreshComments()
    }

    private fun observePost() {
        viewModelScope.launch {
            repository.getPost(postId)
                .collect { post ->
                    _state.update { it.copy(post = post) }
                }
        }
    }

    private fun observeModerationRole() {
        viewModelScope.launch {
            authRepository.authState
                .map { (it as? AuthState.Authenticated)?.role?.canModerate == true }
                .distinctUntilChanged()
                .collect { canModerate ->
                    _state.update { it.copy(canModerate = canModerate) }
                }
        }
    }

    private fun observeComments() {
        viewModelScope.launch {
            combine(
                commentRepository.getComments(postId),
                authRepository.currentUserId,
                observeBlockedUserIds()
            ) { allComments, userId, blockedUserIds ->
                val visible = allComments.filterNot { it.userId in blockedUserIds }
                val replies = visible
                    .filter { it.parentId != null }
                    .groupBy { it.parentId!! }
                val comments = visible
                    .filter { it.parentId == null }
                    .reversed()
                CommentsSnapshot(userId, comments, replies)
            }.collect { snapshot ->
                _state.update {
                    it.copy(
                        currentUserId = snapshot.userId,
                        comments = snapshot.comments,
                        replies = snapshot.replies,
                    )
                }
            }
        }
    }

    private fun refreshComments(force: Boolean = false) {
        viewModelScope.launch {
            commentRepository.refreshComments(postId, force)
                .onSuccess { hasMore ->
                    _state.update { it.copy(hasOlderComments = hasMore, commentsLoadFailed = false) }
                }
                .onFailure { e ->
                    val isEmpty = _state.value.comments.isEmpty()
                    val error = if (isEmpty) AppErrorMapper.map(e) else null
                    _state.update { it.copy(error = error, commentsLoadFailed = isEmpty) }
                }
            _state.update { it.copy(isLoadingComments = false) }
        }
    }

    fun onAction(action: FeedDetailUiAction) {
        when (action) {
            is FeedDetailUiAction.OnBackClicked -> navigateTo(FeedDetailNavigationEvent.Back)
            is FeedDetailUiAction.OnRefresh -> refresh()
            is FeedDetailUiAction.OnEditPostClicked -> navigateTo(FeedDetailNavigationEvent.ToEditPost(postId))
            is FeedDetailUiAction.OnDeletePostClicked -> _state.update { it.copy(showDeletePostDialog = true) }
            is FeedDetailUiAction.OnDismissDeletePostDialog -> _state.update { it.copy(showDeletePostDialog = false) }
            is FeedDetailUiAction.OnConfirmDeletePost -> deletePost()
            is FeedDetailUiAction.OnLoadOlderComments -> loadOlderComments()
            is FeedDetailUiAction.OnCommentInputChanged -> _state.update { it.copy(commentInput = action.text.take(MAX_COMMENT_LENGTH)) }
            is FeedDetailUiAction.OnSendClicked -> sendComment()
            is FeedDetailUiAction.OnUserClicked -> navigateTo(FeedDetailNavigationEvent.ToUserProfile(action.userId))
            is FeedDetailUiAction.OnDeleteClicked -> _state.update { it.copy(pendingDeleteComment = action.comment) }
            is FeedDetailUiAction.OnReplyClicked -> _state.update {
                it.copy(replyingTo = action.comment, focusInputTrigger = it.focusInputTrigger + 1)
            }
            is FeedDetailUiAction.OnCancelReply -> _state.update { it.copy(replyingTo = null) }
            is FeedDetailUiAction.OnToggleReplies -> toggleReplies(action.parentId)
            is FeedDetailUiAction.OnConfirmDelete -> deleteComment()
            is FeedDetailUiAction.OnDismissDeleteDialog -> _state.update { it.copy(pendingDeleteComment = null) }
            is FeedDetailUiAction.OnReportClicked -> _state.update { it.copy(pendingReportCommentId = action.commentId, selectedReportReason = null) }
            is FeedDetailUiAction.OnReportReasonChanged -> _state.update { it.copy(selectedReportReason = action.reason) }
            is FeedDetailUiAction.OnSubmitReport -> reportComment()
            is FeedDetailUiAction.OnDismissReportDialog -> _state.update { it.copy(pendingReportCommentId = null, selectedReportReason = null) }
            is FeedDetailUiAction.OnMessageShown -> _state.update { it.copy(error = null, isReportSent = false) }
        }
    }

    private fun refresh() {
        if (_state.value.isRefreshing) return

        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true) }

            val postSync = async { repository.syncPost(postId) }
            val commentsSync = async { commentRepository.refreshComments(postId) }

            postSync.await()
            commentsSync.await()
                .onSuccess { hasMore ->
                    _state.update { it.copy(hasOlderComments = hasMore, commentsLoadFailed = false) }
                }
                .onFailure {
                    _state.update { it.copy(commentsLoadFailed = it.comments.isEmpty()) }
                }

            _state.update { it.copy(isRefreshing = false) }
        }
    }

    private fun deletePost() {
        if (_state.value.isDeletingPost) return

        viewModelScope.launch {
            _state.update { it.copy(isDeletingPost = true, error = null) }
            repository.deletePost(postId)
                .onSuccess {
                    _state.update { it.copy(isDeletingPost = false, showDeletePostDialog = false) }
                    _navigation.emit(FeedDetailNavigationEvent.Back)
                }
                .onFailure { e ->
                    _state.update { it.copy(isDeletingPost = false, showDeletePostDialog = false, error = AppErrorMapper.map(e)) }
                }
        }
    }

    private fun loadOlderComments() {
        val currentState = _state.value
        if (currentState.isLoadingComments || currentState.isLoadingOlderComments || !currentState.hasOlderComments) return

        viewModelScope.launch {
            _state.update { it.copy(isLoadingOlderComments = true) }
            commentRepository.loadOlderComments(postId)
                .onSuccess { hasMore ->
                    _state.update { it.copy(isLoadingOlderComments = false, hasOlderComments = hasMore) }
                }
                .onFailure { e ->
                    _state.update { it.copy(isLoadingOlderComments = false, error = AppErrorMapper.map(e)) }
                }
        }
    }

    private fun toggleReplies(parentId: String) {
        _state.update {
            val expanded = it.expandedReplyParentIds
            it.copy(expandedReplyParentIds = if (parentId in expanded) expanded - parentId else expanded + parentId)
        }
    }

    private fun sendComment() {
        val currentState = _state.value
        val content = currentState.commentInput.trim()
        if (content.isEmpty() || currentState.isSending) return
        val replyingTo = currentState.replyingTo

        viewModelScope.launch {
            _state.update { it.copy(isSending = true, error = null) }
            commentRepository.addComment(postId, content, replyToCommentId = replyingTo?.id)
                .onSuccess {
                    repository.adjustCommentCount(postId, delta = 1)
                    val rootId = replyingTo?.let { it.parentId ?: it.id }
                    _state.update {
                        it.copy(
                            commentInput = "",
                            isSending = false,
                            replyingTo = null,
                            expandedReplyParentIds = if (rootId != null) it.expandedReplyParentIds + rootId else it.expandedReplyParentIds,
                            scrollToCommentsTrigger = if (rootId == null) it.scrollToCommentsTrigger + 1 else it.scrollToCommentsTrigger,
                        )
                    }
                }
                .onFailure { e ->
                    _state.update { it.copy(isSending = false, error = AppErrorMapper.map(e)) }
                }
        }
    }

    private fun deleteComment() {
        val comment = _state.value.pendingDeleteComment ?: return
        _state.update { it.copy(pendingDeleteComment = null, error = null) }

        viewModelScope.launch {
            commentRepository.deleteComment(postId, comment)
                .onSuccess { removedCount -> repository.adjustCommentCount(postId, delta = -removedCount) }
                .onFailure { e ->
                    _state.update { it.copy(error = AppErrorMapper.map(e)) }
                }
        }
    }

    private fun reportComment() {
        val currentState = _state.value
        val commentId = currentState.pendingReportCommentId ?: return
        val reason = currentState.selectedReportReason ?: return

        viewModelScope.launch {
            _state.update { it.copy(isReporting = true, error = null) }
            userRepository.reportXFeedComment(commentId, reason.dbValue)
                .onSuccess {
                    _state.update {
                        it.copy(isReporting = false, pendingReportCommentId = null, selectedReportReason = null, isReportSent = true)
                    }
                }
                .onFailure { e ->
                    _state.update {
                        it.copy(isReporting = false, pendingReportCommentId = null, selectedReportReason = null, error = AppErrorMapper.map(e))
                    }
                }
        }
    }

    private fun navigateTo(event: FeedDetailNavigationEvent) {
        viewModelScope.launch {
            _navigation.emit(event)
        }
    }

    private data class CommentsSnapshot(
        val userId: String?,
        val comments: List<FeedComment>,
        val replies: Map<String, List<FeedComment>>,
    )

    companion object {
        const val MAX_COMMENT_LENGTH = 500
    }
}
