package com.berkekucuk.mmaapp.core.storage

const val DEFAULT_THEME_MODE = "DARK"

interface ThemeStorage {
    fun save(mode: String)
    fun load(): String
}
