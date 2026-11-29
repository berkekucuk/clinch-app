package com.berkekucuk.mmaapp.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.viewinterop.UIKitInteropInteractionMode
import androidx.compose.ui.viewinterop.UIKitInteropProperties
import androidx.compose.ui.viewinterop.UIKitViewController
import kotlinx.cinterop.BetaInteropApi
import kotlinx.cinterop.ExperimentalForeignApi
import kotlinx.cinterop.ObjCSignatureOverride
import kotlinx.cinterop.useContents
import kotlinx.coroutines.delay
import platform.AVFAudio.AVAudioSession
import platform.AVFAudio.AVAudioSessionCategoryPlayback
import platform.AVFAudio.AVAudioSessionSetActiveOptionNotifyOthersOnDeactivation
import platform.AVFAudio.setActive
import platform.AVFoundation.AVPlayer
import platform.AVFoundation.AVPlayerItemStatusFailed
import platform.AVFoundation.currentItem
import platform.AVFoundation.currentTime
import platform.AVFoundation.pause
import platform.AVFoundation.presentationSize
import platform.AVFoundation.replaceCurrentItemWithPlayerItem
import platform.AVFoundation.seekToTime
import platform.CoreMedia.CMTimeGetSeconds
import platform.CoreMedia.CMTimeMake
import platform.AVKit.AVPlayerViewController
import platform.AVKit.AVPlayerViewControllerDelegateProtocol
import platform.Foundation.NSURL
import platform.UIKit.UIViewControllerTransitionCoordinatorProtocol
import platform.darwin.NSObject

private class FullscreenOrientationDelegate : NSObject(), AVPlayerViewControllerDelegateProtocol {

    @ObjCSignatureOverride
    override fun playerViewController(
        playerViewController: AVPlayerViewController,
        willBeginFullScreenPresentationWithAnimationCoordinator: UIViewControllerTransitionCoordinatorProtocol,
    ) {
        VideoFullscreenOrientation.setFullscreen(true)
    }

    @ObjCSignatureOverride
    override fun playerViewController(
        playerViewController: AVPlayerViewController,
        willEndFullScreenPresentationWithAnimationCoordinator: UIViewControllerTransitionCoordinatorProtocol,
    ) {
        willEndFullScreenPresentationWithAnimationCoordinator.animateAlongsideTransition(
            animation = null,
            completion = { context ->
                if (context?.isCancelled() != true) VideoFullscreenOrientation.setFullscreen(false)
            },
        )
    }
}

@OptIn(ExperimentalForeignApi::class, BetaInteropApi::class)
@Composable
internal actual fun PlatformVideoPlayer(
    url: String,
    knownAspectRatio: Float?,
    startPositionMs: Long,
    onAspectRatioChanged: (Float) -> Unit,
    onPositionChanged: (Long) -> Unit,
    modifier: Modifier,
) {
    val player = remember(url) {
        NSURL.URLWithString(url)?.let { AVPlayer(uRL = it) }?.apply {
            if (startPositionMs > 0) seekToTime(CMTimeMake(value = startPositionMs, timescale = 1000))
        }
    } ?: return
    val currentOnAspectRatioChanged by rememberUpdatedState(onAspectRatioChanged)
    val currentOnPositionChanged by rememberUpdatedState(onPositionChanged)
    val fullscreenDelegate = remember { FullscreenOrientationDelegate() }

    DisposableEffect(player) {
        AVAudioSession.sharedInstance().setCategory(AVAudioSessionCategoryPlayback, error = null)
        onDispose {
            VideoFullscreenOrientation.setFullscreen(false)
            player.pause()
            player.currentPositionMs()?.let(currentOnPositionChanged)
            player.replaceCurrentItemWithPlayerItem(null)
            AVAudioSession.sharedInstance().setActive(
                false,
                withOptions = AVAudioSessionSetActiveOptionNotifyOthersOnDeactivation,
                error = null,
            )
        }
    }

    LaunchedEffect(player) {
        while (true) {
            player.currentPositionMs()?.let(currentOnPositionChanged)
            delay(POSITION_SAVE_INTERVAL_MS)
        }
    }

    LaunchedEffect(player) {
        while (true) {
            val item = player.currentItem ?: return@LaunchedEffect
            if (item.status == AVPlayerItemStatusFailed) return@LaunchedEffect
            val ratio = item.presentationSize.useContents {
                if (width > 0.0 && height > 0.0) (width / height).toFloat() else null
            }
            if (ratio != null) {
                currentOnAspectRatioChanged(ratio)
                return@LaunchedEffect
            }
            delay(SIZE_POLL_INTERVAL_MS)
        }
    }

    UIKitViewController(
        modifier = modifier,
        factory = {
            AVPlayerViewController().apply {
                this.player = player
                showsPlaybackControls = true
                delegate = fullscreenDelegate
            }
        },
        onRelease = { controller ->
            controller.delegate = null
            controller.player = null
        },
        properties = UIKitInteropProperties(
            interactionMode = UIKitInteropInteractionMode.Cooperative(),
            isNativeAccessibilityEnabled = true,
        ),
    )
}

@OptIn(ExperimentalForeignApi::class)
private fun AVPlayer.currentPositionMs(): Long? {
    val seconds = CMTimeGetSeconds(currentTime())
    return if (seconds.isFinite() && seconds >= 0.0) (seconds * 1000).toLong() else null
}

private const val SIZE_POLL_INTERVAL_MS = 100L
