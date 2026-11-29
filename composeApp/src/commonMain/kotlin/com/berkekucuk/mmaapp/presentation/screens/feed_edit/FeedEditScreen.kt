package com.berkekucuk.mmaapp.presentation.screens.feed_edit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.ime
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.union
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.berkekucuk.mmaapp.core.presentation.AppTheme
import com.berkekucuk.mmaapp.presentation.components.AppSnackbar
import com.berkekucuk.mmaapp.presentation.components.AppSnackbarEffect
import com.berkekucuk.mmaapp.presentation.screens.profile_edit.SaveButton
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun FeedEditScreenRoot(
    viewModel: FeedEditViewModel = koinViewModel(),
    onNavigateBack: () -> Unit,
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.navigation.collect { event ->
            when (event) {
                is FeedEditNavigationEvent.Back -> onNavigateBack()
            }
        }
    }

    FeedEditScreen(
        state = state,
        onAction = viewModel::onAction
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FeedEditScreen(
    state: FeedEditUiState,
    onAction: (FeedEditUiAction) -> Unit
) {
    // Theme & Resources
    val focusManager = LocalFocusManager.current

    // Compose Core States
    val snackbarHostState = remember { SnackbarHostState() }

    // UI Data & Definitions
    val errorMessage = AppTheme.strings.mapError(state.error)

    AppSnackbarEffect(
        message = errorMessage,
        snackbarHostState = snackbarHostState,
        duration = SnackbarDuration.Short,
        onDismiss = { onAction(FeedEditUiAction.OnMessageShown) },
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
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
                        text = AppTheme.strings.feed.editTitle,
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { onAction(FeedEditUiAction.OnBackClicked) }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = AppTheme.strings.contentDescriptionBack
                        )
                    }
                },
                actions = {
                    SaveButton(
                        text = AppTheme.strings.feed.editSave,
                        onClick = {
                            focusManager.clearFocus()
                            onAction(FeedEditUiAction.OnSaveClicked)
                        },
                        isSaving = state.isSaving,
                        enabled = state.canSave,
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AppTheme.colors.topBarBackground,
                    navigationIconContentColor = AppTheme.colors.textPrimary,
                    titleContentColor = AppTheme.colors.textPrimary,
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .windowInsetsPadding(WindowInsets.navigationBars.union(WindowInsets.ime))
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            FeedEditField(
                value = state.titleTr,
                label = AppTheme.strings.feed.editTitleTr,
                enabled = state.isLoaded && !state.isSaving,
                onValueChange = { onAction(FeedEditUiAction.OnTitleTrChanged(it)) },
            )
            FeedEditField(
                value = state.summaryTr,
                label = AppTheme.strings.feed.editSummaryTr,
                enabled = state.isLoaded && !state.isSaving,
                minLines = 6,
                onValueChange = { onAction(FeedEditUiAction.OnSummaryTrChanged(it)) },
            )
            FeedEditField(
                value = state.titleEn,
                label = AppTheme.strings.feed.editTitleEn,
                enabled = state.isLoaded && !state.isSaving,
                onValueChange = { onAction(FeedEditUiAction.OnTitleEnChanged(it)) },
            )
            FeedEditField(
                value = state.summaryEn,
                label = AppTheme.strings.feed.editSummaryEn,
                enabled = state.isLoaded && !state.isSaving,
                minLines = 6,
                onValueChange = { onAction(FeedEditUiAction.OnSummaryEnChanged(it)) },
            )
        }
    }
}

@Composable
private fun FeedEditField(
    value: String,
    label: String,
    enabled: Boolean,
    onValueChange: (String) -> Unit,
    minLines: Int = 1,
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        enabled = enabled,
        label = { Text(label, style = TextStyle(fontSize = 14.sp)) },
        textStyle = TextStyle(fontSize = 15.sp),
        minLines = minLines,
        shape = RoundedCornerShape(12.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = AppTheme.colors.textPrimary,
            unfocusedTextColor = AppTheme.colors.textPrimary,
            disabledTextColor = AppTheme.colors.textSecondary,
            focusedBorderColor = AppTheme.colors.textSecondary,
            unfocusedBorderColor = AppTheme.colors.cardBorder,
            disabledBorderColor = AppTheme.colors.cardBorder,
            focusedLabelColor = AppTheme.colors.textSecondary,
            unfocusedLabelColor = AppTheme.colors.textSecondary,
            disabledLabelColor = AppTheme.colors.textSecondary,
            cursorColor = AppTheme.colors.textPrimary,
        ),
        modifier = Modifier.fillMaxWidth()
    )
}
