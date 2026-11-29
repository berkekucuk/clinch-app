package com.berkekucuk.mmaapp.core.presentation.preferences

import androidx.compose.runtime.staticCompositionLocalOf

enum class MeasurementUnit { METRIC, IMPERIAL }

val LocalMeasurementUnit = staticCompositionLocalOf { MeasurementUnit.METRIC }
