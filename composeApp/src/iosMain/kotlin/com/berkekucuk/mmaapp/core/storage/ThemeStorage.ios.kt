package com.berkekucuk.mmaapp.core.storage

import platform.Foundation.NSUserDefaults

class IosThemeStorage : ThemeStorage {
    private val themeKey = "theme_mode"

    override fun save(mode: String) {
        NSUserDefaults.standardUserDefaults.setObject(mode, forKey = themeKey)
    }

    override fun load(): String =
        NSUserDefaults.standardUserDefaults.stringForKey(themeKey) ?: DEFAULT_THEME_MODE
}
