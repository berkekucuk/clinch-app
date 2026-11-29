package com.berkekucuk.mmaapp.presentation.components

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import android.content.pm.ActivityInfo
import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.viewinterop.AndroidView
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import androidx.media3.common.AudioAttributes
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.common.VideoSize
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.ui.PlayerView
import kotlinx.coroutines.delay

@Composable
internal actual fun PlatformVideoPlayer(
    url: String,
    knownAspectRatio: Float?,
    startPositionMs: Long,
    onAspectRatioChanged: (Float) -> Unit,
    onPositionChanged: (Long) -> Unit,
    modifier: Modifier,
) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    val currentOnAspectRatioChanged by rememberUpdatedState(onAspectRatioChanged)
    val currentOnPositionChanged by rememberUpdatedState(onPositionChanged)
    var isFullscreen by remember(url) { mutableStateOf(false) }
    val player = remember(url) {
        ExoPlayer.Builder(context)
            .setAudioAttributes(AudioAttributes.DEFAULT, true)
            .setHandleAudioBecomingNoisy(true)
            .build()
            .apply {
                setMediaItem(MediaItem.fromUri(url), startPositionMs)
                prepare()
            }
    }

    DisposableEffect(player) {
        val playerListener = object : Player.Listener {
            override fun onVideoSizeChanged(videoSize: VideoSize) {
                videoSize.aspectRatio()?.let(currentOnAspectRatioChanged)
            }
        }
        player.addListener(playerListener)
        onDispose {
            currentOnPositionChanged(player.currentPosition)
            player.removeListener(playerListener)
            player.release()
        }
    }

    DisposableEffect(player, lifecycleOwner) {
        val lifecycleObserver = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_STOP) player.pause()
        }
        lifecycleOwner.lifecycle.addObserver(lifecycleObserver)
        onDispose { lifecycleOwner.lifecycle.removeObserver(lifecycleObserver) }
    }

    LaunchedEffect(player) {
        while (true) {
            currentOnPositionChanged(player.currentPosition)
            delay(POSITION_SAVE_INTERVAL_MS)
        }
    }

    AndroidView(
        modifier = modifier,
        factory = { viewContext ->
            createPlayerView(viewContext, isFullscreen = false) { isFullscreen = true }
        },
        update = { view -> view.player = if (isFullscreen) null else player },
        onRelease = { view -> view.player = null },
    )

    if (isFullscreen) {
        LandscapeWhileWide(isWide = (knownAspectRatio ?: player.videoSize.aspectRatio() ?: 0f) > 1f)
        FullscreenVideoDialog(player = player, onDismiss = { isFullscreen = false })
    }
}

@Composable
private fun LandscapeWhileWide(isWide: Boolean) {
    val context = LocalContext.current
    DisposableEffect(isWide) {
        val activity = context.findActivity()
        if (activity == null || !isWide) return@DisposableEffect onDispose {}
        val previousOrientation = activity.requestedOrientation
        activity.requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_SENSOR_LANDSCAPE
        onDispose { activity.requestedOrientation = previousOrientation }
    }
}

private tailrec fun Context.findActivity(): Activity? = when (this) {
    is Activity -> this
    is ContextWrapper -> baseContext.findActivity()
    else -> null
}

@Composable
private fun FullscreenVideoDialog(player: Player, onDismiss: () -> Unit) {
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            usePlatformDefaultWidth = false,
            decorFitsSystemWindows = false,
        ),
    ) {
        HideSystemBars()
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black),
        ) {
            AndroidView(
                modifier = Modifier.fillMaxSize(),
                factory = { viewContext ->
                    createPlayerView(viewContext, isFullscreen = true) { onDismiss() }
                },
                update = { view -> view.player = player },
                onRelease = { view -> view.player = null },
            )
        }
    }
}

@Composable
private fun HideSystemBars() {
    val view = LocalView.current
    DisposableEffect(view) {
        val window = (view.parent as? DialogWindowProvider)?.window ?: return@DisposableEffect onDispose {}
        WindowCompat.getInsetsController(window, view).apply {
            systemBarsBehavior = WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            hide(WindowInsetsCompat.Type.systemBars())
        }
        onDispose {}
    }
}

private fun createPlayerView(
    context: Context,
    isFullscreen: Boolean,
    onFullscreenToggle: () -> Unit,
): PlayerView = PlayerView(context).apply {
    setShowSubtitleButton(false)
    findViewById<View>(androidx.media3.ui.R.id.exo_settings)?.visibility = View.GONE
    setFullscreenButtonState(isFullscreen)
    setFullscreenButtonClickListener { onFullscreenToggle() }
}

private fun VideoSize.aspectRatio(): Float? {
    if (width <= 0 || height <= 0) return null
    val ratio = width * pixelWidthHeightRatio / height
    @Suppress("DEPRECATION")
    val rotated = unappliedRotationDegrees == 90 || unappliedRotationDegrees == 270
    return if (rotated) 1f / ratio else ratio
}
