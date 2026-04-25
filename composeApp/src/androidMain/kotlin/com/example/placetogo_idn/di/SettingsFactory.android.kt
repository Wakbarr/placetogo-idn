package com.example.placetogo_idn.di

import com.russhwolf.settings.Settings
import com.russhwolf.settings.SharedPreferencesSettings
import android.preference.PreferenceManager
import com.example.placetogo_idn.AppContextHolder

actual fun createAppSettings(): Settings {
    val prefs = PreferenceManager.getDefaultSharedPreferences(
        AppContextHolder.applicationContext!!
    )
    return SharedPreferencesSettings(prefs)
}
