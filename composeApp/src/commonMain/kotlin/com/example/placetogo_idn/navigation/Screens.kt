package com.example.placetogo_idn.navigation

import androidx.compose.runtime.Composable
import cafe.adriel.voyager.core.screen.Screen
import cafe.adriel.voyager.core.screen.ScreenKey
import cafe.adriel.voyager.core.screen.uniqueScreenKey

// ─── Tab Screens (used by Tabs in AppTabs.kt) ─────────────────────────────
object HomeScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.HomeScreen()
    }
}

object ProvinceListScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.ProvinceListScreen()
    }
}

object BookmarkScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.BookmarkScreen()
    }
}

object ProfileScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.ProfileScreen()
    }
}

// ─── Flow Screens ─────────────────────────────────────────────────────────
object SplashScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.SplashScreen()
    }
}

object OnboardingScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.OnboardingScreen()
    }
}

// Entry point after onboarding — wraps MainScaffold with bottom nav
object MainScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        MainScaffold()
    }
}

data class PlaceListScreen(val provinceId: String, val provinceName: String) : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.PlaceListScreen(provinceId, provinceName)
    }
}

data class PlaceDetailScreen(val placeId: String) : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.PlaceDetailScreen(placeId)
    }
}

object SearchScreen : Screen {
    override val key: ScreenKey = uniqueScreenKey
    @Composable
    override fun Content() {
        com.example.placetogo_idn.presentation.screen.SearchScreen()
    }
}
