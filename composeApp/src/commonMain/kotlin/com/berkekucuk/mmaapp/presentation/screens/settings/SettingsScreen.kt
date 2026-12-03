package com.berkekucuk.mmaapp.presentation.screens.settings

import com.berkekucuk.mmaapp.core.presentation.AppTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import kotlinx.coroutines.launch
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.berkekucuk.mmaapp.core.presentation.preferences.AppLanguage
import com.berkekucuk.mmaapp.core.presentation.preferences.LocalMeasurementUnit
import com.berkekucuk.mmaapp.core.presentation.preferences.LocalOddsFormat
import com.berkekucuk.mmaapp.core.presentation.preferences.LocalThemeMode
import com.berkekucuk.mmaapp.core.presentation.preferences.MeasurementUnit
import com.berkekucuk.mmaapp.core.presentation.preferences.OddsFormat
import com.berkekucuk.mmaapp.core.presentation.preferences.ThemeMode
import com.berkekucuk.mmaapp.core.storage.NotificationStorage
import com.berkekucuk.mmaapp.core.utils.OnResumeEffect
import com.berkekucuk.mmaapp.core.utils.getAppVersionName
import org.koin.compose.koinInject
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.berkekucuk.mmaapp.domain.enums.SettingsDialogType
import com.berkekucuk.mmaapp.domain.model.AuthState
import org.koin.compose.viewmodel.koinViewModel

@Composable
fun SettingsScreenRoot(
    onBackClick: () -> Unit,
    onLanguageChange: (AppLanguage) -> Unit,
    onMeasurementUnitChange: (MeasurementUnit) -> Unit,
    onOddsFormatChange: (OddsFormat) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onBlockedUsersClick: () -> Unit,
    notificationStorage: NotificationStorage = koinInject(),
    viewModel: SettingsViewModel = koinViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    SettingsScreen(
        state = state,
        onBackClick = onBackClick,
        onLanguageChange = onLanguageChange,
        onMeasurementUnitChange = onMeasurementUnitChange,
        onOddsFormatChange = onOddsFormatChange,
        onThemeModeChange = onThemeModeChange,
        onBlockedUsersClick = onBlockedUsersClick,
        notificationStorage = notificationStorage
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    state: SettingsUiState,
    onBackClick: () -> Unit,
    onLanguageChange: (AppLanguage) -> Unit,
    onMeasurementUnitChange: (MeasurementUnit) -> Unit,
    onOddsFormatChange: (OddsFormat) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onBlockedUsersClick: () -> Unit,
    notificationStorage: NotificationStorage
) {
    // Theme & Resources
    val currentLanguage = AppTheme.strings.language
    val currentMeasurementUnit = LocalMeasurementUnit.current
    val currentOddsFormat = LocalOddsFormat.current
    val currentThemeMode = LocalThemeMode.current

    // Compose Core States
    val scope = rememberCoroutineScope()
    var notificationsEnabled by remember { mutableStateOf(false) }
    var activeDialog by remember { mutableStateOf<SettingsDialogType?>(null) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    val versionName = remember { getAppVersionName() }

    LaunchedEffect(Unit) {
        notificationsEnabled = notificationStorage.load()
    }
    
    OnResumeEffect {
        scope.launch {
            notificationsEnabled = notificationStorage.load()
        }
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        containerColor = AppTheme.colors.pagerBackground,
        topBar = {
            Column(
                modifier = Modifier.background(AppTheme.colors.topBarBackground)
            ) {
                TopAppBar(
                    title = {
                        Text(
                            text = AppTheme.strings.settings.title,
                            fontWeight = FontWeight.Bold,
                            style = MaterialTheme.typography.titleLarge
                        )
                    },
                    navigationIcon = {
                        IconButton(onClick = onBackClick) {
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                contentDescription = AppTheme.strings.contentDescriptionBack,
                            )
                        }
                    },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color.Transparent,
                        scrolledContainerColor = Color.Transparent,
                        navigationIconContentColor = AppTheme.colors.textPrimary,
                        titleContentColor = AppTheme.colors.textPrimary,
                    ),
                )
            }
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 8.dp, vertical = 16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                SettingsCard(
                    icon = Icons.Default.DarkMode,
                    title = AppTheme.strings.settings.sectionTheme,
                    subtitle = when (currentThemeMode) {
                        ThemeMode.LIGHT -> AppTheme.strings.settings.themeLight
                        ThemeMode.DARK -> AppTheme.strings.settings.themeDark
                    },
                    onClick = { activeDialog = SettingsDialogType.THEME }
                )

                SettingsCard(
                    icon = Icons.Default.Language,
                    title = AppTheme.strings.settings.sectionLanguage,
                    subtitle = when (currentLanguage) {
                        AppLanguage.EN -> "English"
                        AppLanguage.TR -> "Türkçe"
                    },
                    onClick = { activeDialog = SettingsDialogType.LANGUAGE }
                )

                SettingsCard(
                    icon = Icons.Default.AttachMoney,
                    title = AppTheme.strings.settings.sectionOdds,
                    subtitle = when (currentOddsFormat) {
                        OddsFormat.DECIMAL -> AppTheme.strings.settings.oddsDecimal
                        OddsFormat.AMERICAN -> AppTheme.strings.settings.oddsAmerican
                    },
                    onClick = { activeDialog = SettingsDialogType.ODDS }
                )

                SettingsCard(
                    icon = Icons.Default.Straighten,
                    title = AppTheme.strings.settings.sectionMeasurements,
                    subtitle = when (currentMeasurementUnit) {
                        MeasurementUnit.METRIC -> AppTheme.strings.settings.measurementMetric
                        MeasurementUnit.IMPERIAL -> AppTheme.strings.settings.measurementImperial
                    },
                    onClick = { activeDialog = SettingsDialogType.MEASUREMENT }
                )

                SettingsCard(
                    icon = if (notificationsEnabled) Icons.Default.Notifications else Icons.Default.NotificationsOff,
                    title = AppTheme.strings.menu.itemNotifications,
                    subtitle = if (notificationsEnabled) AppTheme.strings.menu.notificationsEnabled else AppTheme.strings.menu.notificationsDisabled,
                    onClick = { notificationStorage.openNotificationSettings() }
                )

                if (state.authState is AuthState.Authenticated) {
                    SettingsCard(
                        icon = Icons.Default.Block,
                        title = AppTheme.strings.settings.sectionBlockedUsers,
                        subtitle = AppTheme.strings.settings.sectionBlockedUsersSub,
                        onClick = onBlockedUsersClick
                    )
                }
            }

            Text(
                text = AppTheme.strings.settings.version(versionName),
                fontSize = 12.sp,
                color = AppTheme.colors.textSecondary,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 12.dp)
            )
        }
    }

    if (activeDialog != null) {
        ModalBottomSheet(
            onDismissRequest = { activeDialog = null },
            sheetState = sheetState,
            containerColor = AppTheme.colors.dropdownMenuBackground
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 8.dp)
                    .padding(bottom = 32.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = when (activeDialog) {
                        SettingsDialogType.THEME -> AppTheme.strings.settings.sectionTheme
                        SettingsDialogType.LANGUAGE -> AppTheme.strings.settings.sectionLanguage
                        SettingsDialogType.ODDS -> AppTheme.strings.settings.sectionOdds
                        SettingsDialogType.MEASUREMENT -> AppTheme.strings.settings.sectionMeasurements
                        else -> ""
                    },
                    color = AppTheme.colors.textPrimary,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                when (activeDialog) {
                    SettingsDialogType.THEME -> {
                        SettingsBottomSheetOption(
                            text = AppTheme.strings.settings.themeLight,
                            isSelected = currentThemeMode == ThemeMode.LIGHT,
                            onClick = {
                                onThemeModeChange(ThemeMode.LIGHT)
                                activeDialog = null
                            }
                        )
                        SettingsBottomSheetOption(
                            text = AppTheme.strings.settings.themeDark,
                            isSelected = currentThemeMode == ThemeMode.DARK,
                            onClick = {
                                onThemeModeChange(ThemeMode.DARK)
                                activeDialog = null
                            }
                        )
                    }
                    SettingsDialogType.LANGUAGE -> {
                        SettingsBottomSheetOption(
                            text = "English",
                            isSelected = currentLanguage == AppLanguage.EN,
                            onClick = {
                                onLanguageChange(AppLanguage.EN)
                                activeDialog = null
                            }
                        )
                        SettingsBottomSheetOption(
                            text = "Türkçe",
                            isSelected = currentLanguage == AppLanguage.TR,
                            onClick = {
                                onLanguageChange(AppLanguage.TR)
                                activeDialog = null
                            }
                        )
                    }
                    SettingsDialogType.ODDS -> {
                        SettingsBottomSheetOption(
                            text = AppTheme.strings.settings.oddsDecimal,
                            isSelected = currentOddsFormat == OddsFormat.DECIMAL,
                            onClick = {
                                onOddsFormatChange(OddsFormat.DECIMAL)
                                activeDialog = null
                            }
                        )
                        SettingsBottomSheetOption(
                            text = AppTheme.strings.settings.oddsAmerican,
                            isSelected = currentOddsFormat == OddsFormat.AMERICAN,
                            onClick = {
                                onOddsFormatChange(OddsFormat.AMERICAN)
                                activeDialog = null
                            }
                        )
                    }
                    SettingsDialogType.MEASUREMENT -> {
                        SettingsBottomSheetOption(
                            text = AppTheme.strings.settings.measurementMetric,
                            isSelected = currentMeasurementUnit == MeasurementUnit.METRIC,
                            onClick = {
                                onMeasurementUnitChange(MeasurementUnit.METRIC)
                                activeDialog = null
                            }
                        )
                        SettingsBottomSheetOption(
                            text = AppTheme.strings.settings.measurementImperial,
                            isSelected = currentMeasurementUnit == MeasurementUnit.IMPERIAL,
                            onClick = {
                                onMeasurementUnitChange(MeasurementUnit.IMPERIAL)
                                activeDialog = null
                            }
                        )
                    }
                    else -> {}
                }
            }
        }
    }
}