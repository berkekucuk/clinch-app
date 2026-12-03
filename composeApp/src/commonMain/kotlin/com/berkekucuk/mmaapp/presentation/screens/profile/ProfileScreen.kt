package com.berkekucuk.mmaapp.presentation.screens.profile

import com.berkekucuk.mmaapp.core.presentation.AppTheme
import com.berkekucuk.mmaapp.core.utils.AppError
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Report
import androidx.compose.material.icons.filled.Block
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material.icons.filled.SpeakerNotesOff
import androidx.compose.material.icons.filled.EmojiEvents
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.RadioButtonDefaults
import androidx.compose.material3.MediumTopAppBar
import androidx.compose.material3.Scaffold
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberTopAppBarState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.nestedscroll.nestedScroll
import androidx.compose.ui.semantics.Role
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.unit.dp
import com.berkekucuk.mmaapp.presentation.components.AppTabRow
import com.berkekucuk.mmaapp.presentation.components.AppAlertDialog
import com.berkekucuk.mmaapp.domain.enums.BanAction
import com.berkekucuk.mmaapp.domain.enums.ProfileSuccessMessage
import com.berkekucuk.mmaapp.domain.enums.ReportReason
import com.berkekucuk.mmaapp.presentation.screens.fighter_detail.FighterTopBarTitle
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import com.berkekucuk.mmaapp.presentation.components.AppSnackbar
import com.berkekucuk.mmaapp.presentation.components.AppSnackbarEffect
import org.koin.compose.viewmodel.koinViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import kotlinx.coroutines.launch

@Composable
fun ProfileScreenRoot(
    viewModel: ProfileViewModel = koinViewModel(),
    onNavigateBack: () -> Unit,
    onNavigateToInteractionList: (String, String) -> Unit,
    onNavigateToFightDetail: (String) -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navigation.collect { event ->
            when (event) {
                is ProfileNavigationEvent.Back -> onNavigateBack()
                is ProfileNavigationEvent.ToInteractionList -> onNavigateToInteractionList(event.userId, event.type)
                is ProfileNavigationEvent.ToFightDetail -> onNavigateToFightDetail(event.fightId)
            }
        }
    }

    ProfileScreen(
        state = state,
        onAction = viewModel::onAction,
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(
    state: ProfileUiState,
    onAction: (ProfileUiAction) -> Unit,
) {
    // Compose Core States
    var showOverflowMenu by remember { mutableStateOf(false) }
    val coroutineScope = rememberCoroutineScope()
    val scrollBehavior = TopAppBarDefaults.enterAlwaysScrollBehavior(rememberTopAppBarState())
    val snackbarHostState = remember { SnackbarHostState() }
    val navBarBottomPadding = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    // UI Data & Definitions
    val tabs = listOf(AppTheme.strings.profile.tabOverview, AppTheme.strings.profile.tabPredictions)
    val pagerState = rememberPagerState(pageCount = { tabs.size })
    val visibleProfile = state.profile.takeUnless { state.isProfileUnavailable }
    val message = AppTheme.strings.mapError(state.error) ?: when (state.successMessage) {
        ProfileSuccessMessage.USER_BANNED -> AppTheme.strings.comment.userBanned
        ProfileSuccessMessage.USER_UNBANNED -> AppTheme.strings.comment.userUnbanned
        null -> null
    }

    AppSnackbarEffect(
        message = message,
        snackbarHostState = snackbarHostState,
        duration = SnackbarDuration.Short,
        onDismiss = { onAction(ProfileUiAction.OnMessageShown) }
    )

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .nestedScroll(scrollBehavior.nestedScrollConnection),
        containerColor = AppTheme.colors.pagerBackground,
        contentWindowInsets = WindowInsets(0),
        snackbarHost = {
            SnackbarHost(
                hostState = snackbarHostState,
                modifier = Modifier.padding(bottom = navBarBottomPadding),
                snackbar = { snackbarData ->
                    AppSnackbar(
                        snackbarData = snackbarData,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
            )
        },
        topBar = {
            Column(
                modifier = Modifier.background(AppTheme.colors.fighterDetailTopBar)
            ) {
                MediumTopAppBar(
                    navigationIcon = {
                        IconButton(onClick = { onAction(ProfileUiAction.OnBackClicked) }) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = AppTheme.strings.contentDescriptionBack
                            )
                        }
                    },
                    title = {
                        visibleProfile?.user.let {
                            FighterTopBarTitle(
                                imageUrl = it?.avatarUrl ?: "",
                                name = it?.fullName ?: it?.username ?: "",
                                countryCode = "",
                                nickname = it?.username?.let { username -> "@$username" },
                                showQuotes = false,
                            )
                        }
                    },
                    actions = {
                        visibleProfile?.user?.let { user ->
                            Row(
                                modifier = Modifier
                                    .padding(end = if (state.isOwner) 8.dp else 0.dp)
                                    .background(
                                        color = AppTheme.colors.winnerFrame.copy(alpha = 0.15f),
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = AppTheme.colors.winnerFrame,
                                        shape = RoundedCornerShape(12.dp)
                                    )
                                    .padding(horizontal = 8.dp, vertical = 4.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = user.points.toString(),
                                    color = AppTheme.colors.winnerFrame,
                                    style = MaterialTheme.typography.labelLarge,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.width(4.dp))
                                Icon(
                                    imageVector = Icons.Default.EmojiEvents,
                                    contentDescription = null,
                                    tint = AppTheme.colors.winnerFrame,
                                    modifier = Modifier.size(16.dp)
                                )
                            }
                        }

                        if (!state.isOwner && !state.isProfileUnavailable) {
                            Box {
                                IconButton(onClick = { showOverflowMenu = true }) {
                                    Icon(
                                        imageVector = Icons.Default.MoreVert,
                                        contentDescription = AppTheme.strings.contentDescriptionMoreOptions
                                    )
                                }
                                DropdownMenu(
                                    expanded = showOverflowMenu,
                                    onDismissRequest = { showOverflowMenu = false },
                                    containerColor = AppTheme.colors.dropdownMenuBackground
                                ) {
                                    DropdownMenuItem(
                                        text = { Text(AppTheme.strings.reportUserTitle, color = AppTheme.colors.textPrimary) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.Report,
                                                contentDescription = AppTheme.strings.reportUserTitle,
                                                tint = AppTheme.colors.textPrimary
                                            )
                                        },
                                        onClick = {
                                            showOverflowMenu = false
                                            onAction(ProfileUiAction.OnReportClicked)
                                        }
                                    )

                                    DropdownMenuItem(
                                        text = { Text(AppTheme.strings.blockUserTitle, color = AppTheme.colors.textPrimary) },
                                        leadingIcon = {
                                            Icon(
                                                imageVector = Icons.Default.Block,
                                                contentDescription = AppTheme.strings.blockUserTitle,
                                                tint = AppTheme.colors.textPrimary
                                            )
                                        },
                                        onClick = {
                                            showOverflowMenu = false
                                            onAction(ProfileUiAction.OnBlockClicked)
                                        }
                                    )

                                    if (state.canModerate) {
                                        DropdownMenuItem(
                                            text = { Text(AppTheme.strings.comment.ban, color = AppTheme.colors.textPrimary) },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.Default.SpeakerNotesOff,
                                                    contentDescription = AppTheme.strings.comment.ban,
                                                    tint = AppTheme.colors.textPrimary
                                                )
                                            },
                                            onClick = {
                                                showOverflowMenu = false
                                                onAction(ProfileUiAction.OnBanClicked)
                                            }
                                        )

                                        DropdownMenuItem(
                                            text = { Text(AppTheme.strings.comment.unban, color = AppTheme.colors.textPrimary) },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.Default.LockOpen,
                                                    contentDescription = AppTheme.strings.comment.unban,
                                                    tint = AppTheme.colors.textPrimary
                                                )
                                            },
                                            onClick = {
                                                showOverflowMenu = false
                                                onAction(ProfileUiAction.OnUnbanClicked)
                                            }
                                        )
                                    }
                                }
                            }
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        scrolledContainerColor = Color.Transparent,
                        navigationIconContentColor = AppTheme.colors.textPrimary,
                        titleContentColor = AppTheme.colors.textPrimary,
                        actionIconContentColor = AppTheme.colors.textPrimary
                    ),
                    scrollBehavior = scrollBehavior,
                )
                if (!state.isProfileUnavailable) {
                    AppTabRow(
                        tabs = tabs,
                        selectedTabIndex = pagerState.currentPage,
                        onTabSelected = { index -> coroutineScope.launch { pagerState.animateScrollToPage(index) } },
                        containerColor = Color.Transparent
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (state.isProfileUnavailable) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 32.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center,
                ) {
                    Icon(
                        imageVector = Icons.Default.Block,
                        contentDescription = null,
                        tint = AppTheme.colors.textSecondary,
                        modifier = Modifier.size(40.dp),
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = if (state.isBlockedByMe) {
                            AppTheme.strings.profile.blockedByYou
                        } else {
                            AppTheme.strings.mapError(AppError.PROFILE_UNAVAILABLE).orEmpty()
                        },
                        color = AppTheme.colors.textSecondary,
                        textAlign = TextAlign.Center,
                    )
                }
            } else {
                HorizontalPager(
                    state = pagerState,
                    modifier = Modifier
                        .fillMaxSize()
                        .background(AppTheme.colors.pagerBackground),
                    beyondViewportPageCount = 1
                ) { page ->
                    when (page) {
                        0 -> {
                            ProfileOverviewTab(
                                state = state,
                                onRefresh = { onAction(ProfileUiAction.OnRefresh) },
                                onInteractionListClicked = { type -> onAction(ProfileUiAction.OnInteractionListClicked(type)) },
                                navBarBottomPadding = navBarBottomPadding
                            )
                        }
                        1 -> {
                            ProfilePredictionsTab(
                                state = state,
                                onRefresh = { onAction(ProfileUiAction.OnRefresh) },
                                onPredictionClicked = { fightId -> onAction(ProfileUiAction.OnPredictionClicked(fightId)) },
                                onNextPage = { onAction(ProfileUiAction.OnNextPage) },
                                onPreviousPage = { onAction(ProfileUiAction.OnPreviousPage) },
                                navBarBottomPadding = navBarBottomPadding
                            )
                        }
                    }
                }
            }
        }
    }

    if (state.showBlockDialog) {
        AppAlertDialog(
            onDismissRequest = { onAction(ProfileUiAction.OnDismissBlockDialog) },
            onConfirmClick = { onAction(ProfileUiAction.OnConfirmBlock) },
            title = AppTheme.strings.blockUserTitle,
            text = AppTheme.strings.blockUserConfirm,
            confirmText = AppTheme.strings.dialogAccept,
            dismissText = AppTheme.strings.commonCancel,
            isDestructive = true
        )
    }

    if (state.pendingBanAction != null) {
        val isBan = state.pendingBanAction == BanAction.BAN
        AppAlertDialog(
            onDismissRequest = { onAction(ProfileUiAction.OnDismissBanDialog) },
            onConfirmClick = { onAction(ProfileUiAction.OnConfirmBan) },
            title = if (isBan) AppTheme.strings.comment.banTitle else AppTheme.strings.comment.unbanTitle,
            text = if (isBan) AppTheme.strings.comment.banConfirm else AppTheme.strings.comment.unbanConfirm,
            confirmText = if (isBan) AppTheme.strings.comment.ban else AppTheme.strings.commonRemove,
            dismissText = AppTheme.strings.commonCancel,
            isConfirmLoading = state.isSubmittingBan,
            isDestructive = isBan
        )
    }

    if (state.showReportDialog) {
        AppAlertDialog(
            onDismissRequest = { onAction(ProfileUiAction.OnDismissReportDialog) },
            onConfirmClick = { onAction(ProfileUiAction.OnSubmitReport) },
            title = AppTheme.strings.reportUserTitle,
            confirmText = AppTheme.strings.reportUserSubmit,
            dismissText = AppTheme.strings.commonCancel,
            confirmEnabled = state.reportReason != null,
            isConfirmLoading = state.isReporting,
            isDestructive = true,
            content = {
                Column(modifier = Modifier.selectableGroup()) {
                    ReportReason.profileReasons.forEach { reason ->
                        val displayName = AppTheme.strings.reportReasonDisplayName(reason)
                        Row(
                            Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .selectable(
                                    selected = (reason == state.reportReason),
                                    onClick = { onAction(ProfileUiAction.OnReportReasonChanged(reason)) },
                                    role = Role.RadioButton
                                )
                                .padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = (reason == state.reportReason),
                                onClick = null,
                                colors = RadioButtonDefaults.colors(
                                    selectedColor = AppTheme.colors.textPrimary,
                                    unselectedColor = AppTheme.colors.textSecondary
                                )
                            )
                            Text(
                                text = displayName,
                                color = AppTheme.colors.textPrimary,
                                modifier = Modifier.padding(start = 16.dp)
                            )
                        }
                    }
                }
            }
        )
    }
}
