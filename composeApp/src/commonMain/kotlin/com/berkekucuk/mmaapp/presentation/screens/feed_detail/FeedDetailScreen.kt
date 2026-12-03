package com.berkekucuk.mmaapp.presentation.screens.feed_detail

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.MoreVert
import com.berkekucuk.mmaapp.presentation.components.AppAlertDialog
import com.berkekucuk.mmaapp.presentation.components.AppPullToRefreshBox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import coil3.compose.AsyncImage
import com.berkekucuk.mmaapp.core.presentation.AppTheme
import com.berkekucuk.mmaapp.core.utils.rememberLocalizedDateStrings
import com.berkekucuk.mmaapp.core.utils.toRelativeTime
import com.berkekucuk.mmaapp.core.utils.toUserFriendlyDate
import com.berkekucuk.mmaapp.domain.model.FeedMediaType
import com.berkekucuk.mmaapp.domain.model.FeedPost
import com.berkekucuk.mmaapp.presentation.components.NativeVideoPlayer
import com.berkekucuk.mmaapp.presentation.components.DEFAULT_MEDIA_ASPECT_RATIO
import com.berkekucuk.mmaapp.presentation.components.MediaFrame
import com.berkekucuk.mmaapp.presentation.components.PlayBadge
import com.berkekucuk.mmaapp.presentation.components.localizedSummary
import com.berkekucuk.mmaapp.presentation.components.localizedTitle
import com.berkekucuk.mmaapp.domain.model.FeedComment
import com.berkekucuk.mmaapp.presentation.components.AppSnackbar
import com.berkekucuk.mmaapp.presentation.components.AppSnackbarEffect
import com.berkekucuk.mmaapp.presentation.components.appClickable
import com.berkekucuk.mmaapp.presentation.components.comment.CommentDeleteDialog
import com.berkekucuk.mmaapp.presentation.components.comment.CommentInputBar
import com.berkekucuk.mmaapp.presentation.components.comment.CommentItem
import com.berkekucuk.mmaapp.presentation.components.comment.CommentItemStyle
import com.berkekucuk.mmaapp.presentation.components.comment.CommentReportDialog
import kotlinx.coroutines.delay
import org.koin.compose.viewmodel.koinViewModel
import kotlin.time.Clock
import kotlin.time.Instant
import kotlin.time.Duration.Companion.milliseconds
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.ui.text.style.TextOverflow
import com.berkekucuk.mmaapp.presentation.components.FeedAuthorAvatar

@Composable
fun FeedDetailScreenRoot(
    viewModel: FeedDetailViewModel = koinViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToProfile: (userId: String) -> Unit,
    onNavigateToEditPost: (postId: String) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navigation.collect { event ->
            when (event) {
                is FeedDetailNavigationEvent.Back -> onNavigateBack()
                is FeedDetailNavigationEvent.ToUserProfile -> onNavigateToProfile(event.userId)
                is FeedDetailNavigationEvent.ToEditPost -> onNavigateToEditPost(event.postId)
            }
        }
    }

    FeedDetailScreen(
        state = state,
        onAction = viewModel::onAction
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedDetailScreen(
    state: FeedDetailUiState,
    onAction: (FeedDetailUiAction) -> Unit
) {
    // Theme & Resources
    val dateStrings = rememberLocalizedDateStrings()

    // Compose Core States
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    val snackbarHostState = remember { SnackbarHostState() }
    val listState = rememberLazyListState()
    var now by remember { mutableStateOf(Clock.System.now()) }
    val inputFocusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    // UI Data & Definitions
    val message = AppTheme.strings.mapError(state.error) ?: AppTheme.strings.comment.reported.takeIf { state.isReportSent }
    val shouldLoadMore by remember {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val lastVisibleIndex = layoutInfo.visibleItemsInfo.lastOrNull()?.index ?: return@derivedStateOf false
            layoutInfo.totalItemsCount > LOAD_MORE_THRESHOLD && lastVisibleIndex >= layoutInfo.totalItemsCount - LOAD_MORE_THRESHOLD
        }
    }

    AppSnackbarEffect(
        message = message,
        snackbarHostState = snackbarHostState,
        duration = SnackbarDuration.Short,
        onDismiss = { onAction(FeedDetailUiAction.OnMessageShown) },
    )

    LaunchedEffect(Unit) {
        while (true) {
            delay(60_000.milliseconds)
            now = Clock.System.now()
        }
    }

    LaunchedEffect(shouldLoadMore, state.comments.size) {
        if (shouldLoadMore && state.comments.isNotEmpty()) onAction(FeedDetailUiAction.OnLoadOlderComments)
    }

    LaunchedEffect(state.focusInputTrigger) {
        if (state.focusInputTrigger > 0) {
            runCatching { inputFocusRequester.requestFocus() }
            keyboardController?.show()
        }
    }

    LaunchedEffect(state.scrollToCommentsTrigger) {
        if (state.scrollToCommentsTrigger > 0) listState.animateScrollToItem(COMMENTS_HEADER_INDEX)
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = AppTheme.colors.pagerBackground,
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                snackbar = { snackbarData ->
                    AppSnackbar(
                        snackbarData = snackbarData,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
            )
        },
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = AppTheme.strings.feed.detailTitle,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { onAction(FeedDetailUiAction.OnBackClicked) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = AppTheme.strings.contentDescriptionBack
                        )
                    }
                },
                actions = {
                    if (state.canModerate && state.post != null) {
                        PostModerationMenu(
                            onEditClick = { onAction(FeedDetailUiAction.OnEditPostClicked) },
                            onDeleteClick = { onAction(FeedDetailUiAction.OnDeletePostClicked) },
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppTheme.colors.topBarBackground,
                    scrolledContainerColor = AppTheme.colors.topBarBackground,
                    navigationIconContentColor = AppTheme.colors.textPrimary,
                    titleContentColor = AppTheme.colors.textPrimary,
                    actionIconContentColor = AppTheme.colors.textPrimary,
                ),
                scrollBehavior = scrollBehavior
            )
        },
        bottomBar = {
            CommentInputBar(
                isAuthenticated = state.currentUserId != null,
                input = state.commentInput,
                isSending = state.isSending,
                maxLength = FeedDetailViewModel.MAX_COMMENT_LENGTH,
                onInputChanged = { onAction(FeedDetailUiAction.OnCommentInputChanged(it)) },
                onSendClick = { onAction(FeedDetailUiAction.OnSendClicked) },
                replyingToUsername = state.replyingTo?.username,
                onCancelReply = { onAction(FeedDetailUiAction.OnCancelReply) },
                focusRequester = inputFocusRequester,
            )
        }
    ) { innerPadding ->
        AppPullToRefreshBox(
            isRefreshing = state.isRefreshing,
            onRefresh = { onAction(FeedDetailUiAction.OnRefresh) },
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            val post = state.post ?: return@AppPullToRefreshBox

            LazyColumn(
                state = listState,
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 16.dp),
            ) {
                item(key = "post", contentType = "Post") {
                    FeedPostContent(post = post)
                }

                item(key = "comments_header", contentType = "CommentsHeader") {
                    CommentsHeader()
                }

                if (state.comments.isEmpty() && state.isLoadingComments) {
                    item(contentType = "CommentsLoading") {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 24.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            CircularProgressIndicator(
                                color = AppTheme.colors.ufcRed,
                                strokeWidth = 2.dp,
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    }
                } else if (state.comments.isEmpty() && !state.commentsLoadFailed) {
                    item(contentType = "CommentsEmpty") {
                        Text(
                            text = AppTheme.strings.comment.commentsEmpty,
                            color = AppTheme.colors.textSecondary,
                            fontSize = 14.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 24.dp, vertical = 24.dp)
                        )
                    }
                } else {
                    items(
                        items = state.comments,
                        key = { it.id },
                        contentType = { "CommentThread" }
                    ) { comment ->
                        FeedCommentThread(
                            comment = comment,
                            replies = state.replies[comment.id].orEmpty(),
                            isExpanded = comment.id in state.expandedReplyParentIds,
                            state = state,
                            now = now,
                            months = dateStrings.months,
                            onAction = onAction,
                            modifier = Modifier.animateItem(fadeInSpec = null, fadeOutSpec = null),
                        )
                    }

                    if (state.isLoadingOlderComments) {
                        item(contentType = "CommentsLoadingMore") {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 12.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                CircularProgressIndicator(
                                    color = AppTheme.colors.ufcRed,
                                    strokeWidth = 2.dp,
                                    modifier = Modifier.size(24.dp)
                                )
                            }
                        }
                    }
                }
            }
        }
    }

    if (state.showDeletePostDialog) {
        AppAlertDialog(
            onDismissRequest = { onAction(FeedDetailUiAction.OnDismissDeletePostDialog) },
            onConfirmClick = { onAction(FeedDetailUiAction.OnConfirmDeletePost) },
            title = AppTheme.strings.feed.deleteTitle,
            text = AppTheme.strings.feed.deleteConfirm,
            confirmText = AppTheme.strings.commonDelete,
            dismissText = AppTheme.strings.commonCancel,
            isConfirmLoading = state.isDeletingPost,
            isDestructive = true
        )
    }

    if (state.pendingDeleteComment != null) {
        CommentDeleteDialog(
            onDismiss = { onAction(FeedDetailUiAction.OnDismissDeleteDialog) },
            onConfirm = { onAction(FeedDetailUiAction.OnConfirmDelete) },
        )
    }

    if (state.pendingReportCommentId != null) {
        CommentReportDialog(
            selectedReason = state.selectedReportReason,
            isReporting = state.isReporting,
            onReasonSelected = { onAction(FeedDetailUiAction.OnReportReasonChanged(it)) },
            onDismiss = { onAction(FeedDetailUiAction.OnDismissReportDialog) },
            onSubmit = { onAction(FeedDetailUiAction.OnSubmitReport) },
        )
    }
}

@Composable
private fun PostModerationMenu(
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        IconButton(onClick = { expanded = true }) {
            Icon(
                imageVector = Icons.Default.MoreVert,
                contentDescription = AppTheme.strings.contentDescriptionMoreOptions,
            )
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            containerColor = AppTheme.colors.dropdownMenuBackground
        ) {
            DropdownMenuItem(
                text = { Text(AppTheme.strings.feed.edit, color = AppTheme.colors.textPrimary) },
                leadingIcon = {
                    Icon(Icons.Default.Edit, contentDescription = null, tint = AppTheme.colors.textPrimary)
                },
                onClick = {
                    expanded = false
                    onEditClick()
                }
            )
            DropdownMenuItem(
                text = { Text(AppTheme.strings.commonDelete, color = AppTheme.colors.textPrimary) },
                leadingIcon = {
                    Icon(Icons.Default.Delete, contentDescription = null, tint = AppTheme.colors.textPrimary)
                },
                onClick = {
                    expanded = false
                    onDeleteClick()
                }
            )
        }
    }
}

@Composable
private fun FeedCommentThread(
    comment: FeedComment,
    replies: List<FeedComment>,
    isExpanded: Boolean,
    state: FeedDetailUiState,
    now: Instant,
    months: List<String>,
    onAction: (FeedDetailUiAction) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier.fillMaxWidth()) {
        FeedCommentItem(
            comment = comment,
            state = state,
            now = now,
            months = months,
            onAction = onAction,
            avatarSize = 44.dp,
        )

        AnimatedVisibility(
            visible = isExpanded && replies.isNotEmpty(),
            enter = expandVertically(expandFrom = Alignment.Top) + fadeIn(),
            exit = shrinkVertically(shrinkTowards = Alignment.Top) + fadeOut(),
        ) {
            Column {
                replies.forEach { reply ->
                    key(reply.id) {
                        FeedCommentItem(
                            comment = reply,
                            state = state,
                            now = now,
                            months = months,
                            onAction = onAction,
                            avatarSize = 32.dp,
                            modifier = Modifier.padding(start = REPLY_INDENT),
                        )
                    }
                }
            }
        }

        if (replies.isNotEmpty()) {
            RepliesToggle(
                replyCount = replies.size,
                isExpanded = isExpanded,
                onToggle = { onAction(FeedDetailUiAction.OnToggleReplies(comment.id)) },
            )
        }

        HorizontalDivider(
            color = AppTheme.colors.dividerColor,
            thickness = 0.8.dp,
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
private fun FeedCommentItem(
    comment: FeedComment,
    state: FeedDetailUiState,
    now: Instant,
    months: List<String>,
    onAction: (FeedDetailUiAction) -> Unit,
    modifier: Modifier = Modifier,
    avatarSize: Dp = 40.dp,
) {
    CommentItem(
        username = comment.username,
        avatarUrl = comment.avatarUrl,
        content = comment.content,
        replyToUsername = comment.replyToUsername,
        onReplyToUserClick = comment.replyToUserId?.let { userId ->
            { onAction(FeedDetailUiAction.OnUserClicked(userId)) }
        },
        timeText = comment.createdAt.toRelativeTime(
            now = now,
            justNow = AppTheme.strings.comment.justNow,
            minutesAgo = AppTheme.strings.comment.minutesAgo,
            hoursAgo = AppTheme.strings.comment.hoursAgo,
            daysAgo = AppTheme.strings.comment.daysAgo,
            months = months,
        ),
        canReport = state.currentUserId != null && comment.userId != state.currentUserId,
        canDelete = state.currentUserId != null && (comment.userId == state.currentUserId || state.canModerate),
        onUserClick = { onAction(FeedDetailUiAction.OnUserClicked(comment.userId)) },
        onDeleteClick = { onAction(FeedDetailUiAction.OnDeleteClicked(comment)) },
        onReportClick = { onAction(FeedDetailUiAction.OnReportClicked(comment.id)) },
        onReplyClick = if (state.currentUserId != null) {
            { onAction(FeedDetailUiAction.OnReplyClicked(comment)) }
        } else null,
        avatarSize = avatarSize,
        style = CommentItemStyle.Flat,
        modifier = modifier,
    )
}

@Composable
private fun RepliesToggle(
    replyCount: Int,
    isExpanded: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = THREAD_TEXT_START, top = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        HorizontalDivider(
            color = AppTheme.colors.textSecondary.copy(alpha = 0.5f),
            thickness = 1.dp,
            modifier = Modifier.width(24.dp)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Text(
            text = if (isExpanded) AppTheme.strings.comment.hideReplies else AppTheme.strings.comment.viewReplies(replyCount),
            color = AppTheme.colors.textSecondary,
            fontSize = 13.sp,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier
                .appClickable(onClick = onToggle)
                .padding(vertical = 6.dp)
        )
    }
}

@Composable
private fun CommentsHeader() {
    Column(modifier = Modifier.fillMaxWidth()) {
        HorizontalDivider(color = AppTheme.colors.dividerColor, thickness = 0.8.dp)
        Text(
            text = AppTheme.strings.comment.commentsTitle,
            color = AppTheme.colors.textPrimary,
            fontSize = 17.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 12.dp)
        )
        HorizontalDivider(color = AppTheme.colors.dividerColor, thickness = 0.8.dp)
    }
}

@Composable
private fun FeedPostContent(
    post: FeedPost,
) {
    val uriHandler = LocalUriHandler.current
    val openTweet = {
        try {
            uriHandler.openUri(post.tweetUrl)
        } catch (e: Exception) {
            // ignore
        }
    }
    val dateStrings = rememberLocalizedDateStrings()
    val title = post.localizedTitle
    val summary = post.localizedSummary
    val publishedDate = remember(post.publishedAt, dateStrings) {
        post.publishedAt.toUserFriendlyDate(dateStrings.months, dateStrings.daysOfWeek)
    }

    Column(modifier = Modifier.fillMaxWidth()) {
        when (post.mediaType) {
            FeedMediaType.VIDEO -> {
                val videoUrl = post.videoUrl
                if (videoUrl != null) {
                    NativeVideoPlayer(url = videoUrl, aspectRatio = post.mediaAspectRatio)
                } else {
                    VideoLinkPreview(
                        thumbnailUrl = post.mediaUrl,
                        aspectRatio = post.mediaAspectRatio,
                        onClick = openTweet,
                    )
                }
            }
            FeedMediaType.PHOTO -> MediaFrame(
                aspectRatio = post.mediaAspectRatio ?: DEFAULT_MEDIA_ASPECT_RATIO,
                backgroundColor = AppTheme.colors.cardHeaderBackground,
            ) {
                AsyncImage(
                    model = post.mediaUrl,
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            FeedMediaType.NONE -> Unit
        }

        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = title,
                color = AppTheme.colors.textPrimary,
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                lineHeight = 26.sp
            )

            Text(
                text = publishedDate,
                color = AppTheme.colors.textSecondary,
                fontSize = 13.sp
            )

            if (post.fighterNames.isNotEmpty()) {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    post.fighterNames.forEach { name ->
                        Text(
                            text = name,
                            color = AppTheme.colors.textPrimary,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Medium,
                            modifier = Modifier
                                .clip(RoundedCornerShape(8.dp))
                                .background(AppTheme.colors.fightItemBackground)
                                .padding(horizontal = 10.dp, vertical = 4.dp)
                        )
                    }
                }
            }

            Text(
                text = summary,
                color = AppTheme.colors.textPrimary,
                fontSize = 15.sp,
                lineHeight = 23.sp
            )

            PostSource(post = post, onClick = openTweet)
        }
    }
}

@Composable
private fun PostSource(post: FeedPost, onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .appClickable(onClick = onClick)
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FeedAuthorAvatar(
            avatarUrl = post.authorAvatarUrl,
            authorName = post.authorName,
            size = 36.dp,
        )
        Spacer(modifier = Modifier.width(10.dp))
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = post.authorName,
                    color = AppTheme.colors.textPrimary,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.weight(1f, fill = false)
                )
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                    contentDescription = AppTheme.strings.feed.viewOnX,
                    tint = AppTheme.colors.textSecondary,
                    modifier = Modifier.size(16.dp)
                )
            }
            Text(
                text = "@${post.authorUsername}",
                color = AppTheme.colors.textSecondary,
                fontSize = 13.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
private fun VideoLinkPreview(thumbnailUrl: String?, aspectRatio: Float?, onClick: () -> Unit) {
    MediaFrame(
        aspectRatio = aspectRatio ?: DEFAULT_MEDIA_ASPECT_RATIO,
        backgroundColor = Color.Black,
        modifier = Modifier.appClickable(onClick = onClick),
    ) {
        if (thumbnailUrl != null) {
            AsyncImage(
                model = thumbnailUrl,
                contentDescription = null,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }
        PlayBadge(contentDescription = AppTheme.strings.feed.playVideo)
    }
}

private const val COMMENTS_HEADER_INDEX = 1
private const val LOAD_MORE_THRESHOLD = 3
private val REPLY_INDENT = 56.dp
private val THREAD_TEXT_START = 72.dp
