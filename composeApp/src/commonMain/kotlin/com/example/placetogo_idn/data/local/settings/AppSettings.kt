package com.example.placetogo_idn.data.local.settings

import com.russhwolf.settings.Settings

interface AppSettings {
    var onboardingDone: Boolean
    var recentSearches: String // JSON array as string
    var preferredCategories: String // JSON array as string
    var isDarkMode: Boolean
    var userName: String
}

class AppSettingsImpl(private val settings: Settings) : AppSettings {
    override var onboardingDone: Boolean
        get() = settings.getBoolean(KEY_ONBOARDING_DONE, false)
        set(value) = settings.putBoolean(KEY_ONBOARDING_DONE, value)

    override var recentSearches: String
        get() = settings.getString(KEY_RECENT_SEARCHES, "[]")
        set(value) = settings.putString(KEY_RECENT_SEARCHES, value)

    override var preferredCategories: String
        get() = settings.getString(KEY_PREFERRED_CATEGORIES, "[]")
        set(value) = settings.putString(KEY_PREFERRED_CATEGORIES, value)

    override var isDarkMode: Boolean
        get() = settings.getBoolean(KEY_DARK_MODE, false)
        set(value) = settings.putBoolean(KEY_DARK_MODE, value)

    override var userName: String
        get() = settings.getString(KEY_USER_NAME, "Traveler")
        set(value) = settings.putString(KEY_USER_NAME, value)

    companion object {
        const val KEY_ONBOARDING_DONE = "onboarding_done"
        const val KEY_RECENT_SEARCHES = "recent_searches"
        const val KEY_PREFERRED_CATEGORIES = "preferred_categories"
        const val KEY_DARK_MODE = "dark_mode"
        const val KEY_USER_NAME = "user_name"
    }
}
