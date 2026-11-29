package com.berkekucuk.mmaapp.presentation.components

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color

@Composable
fun NativeVideoPlayer(
    url: String,
    aspectRatio: Float?,
    modifier: Modifier = Modifier,
) {
    var currentAspectRatio by remember(url, aspectRatio) {
        mutableFloatStateOf(aspectRatio ?: DEFAULT_MEDIA_ASPECT_RATIO)
    }
    var positionMs by rememberSaveable(url) { mutableLongStateOf(0L) }

    MediaFrame(
        aspectRatio = currentAspectRatio,
        backgroundColor = Color.Black,
        modifier = modifier,
    ) {
        PlatformVideoPlayer(
            url = url,
            knownAspectRatio = aspectRatio,
            startPositionMs = positionMs,
            onAspectRatioChanged = { if (aspectRatio == null) currentAspectRatio = it },
            onPositionChanged = { positionMs = it },
            modifier = Modifier.fillMaxSize(),
        )
    }
}

@Composable
internal expect fun PlatformVideoPlayer(
    url: String,
    knownAspectRatio: Float?,
    startPositionMs: Long,
    onAspectRatioChanged: (Float) -> Unit,
    onPositionChanged: (Long) -> Unit,
    modifier: Modifier,
)

internal const val POSITION_SAVE_INTERVAL_MS = 500L
