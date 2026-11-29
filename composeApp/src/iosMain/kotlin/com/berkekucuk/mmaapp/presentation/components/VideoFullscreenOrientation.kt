package com.berkekucuk.mmaapp.presentation.components

import platform.UIKit.UIApplication
import platform.UIKit.UIWindow
import platform.UIKit.UIWindowScene
import platform.UIKit.setNeedsUpdateOfSupportedInterfaceOrientations

object VideoFullscreenOrientation {

    var isFullscreen: Boolean = false
        private set

    internal fun setFullscreen(fullscreen: Boolean) {
        if (isFullscreen == fullscreen) return
        isFullscreen = fullscreen
        UIApplication.sharedApplication.connectedScenes
            .filterIsInstance<UIWindowScene>()
            .flatMap { scene -> scene.windows.filterIsInstance<UIWindow>() }
            .forEach { window -> window.rootViewController?.setNeedsUpdateOfSupportedInterfaceOrientations() }
    }
}
