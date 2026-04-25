package com.example.placetogo_idn.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.rememberVectorPainter
import cafe.adriel.voyager.navigator.tab.Tab
import cafe.adriel.voyager.navigator.tab.TabOptions

object HomeTab : Tab {
    override val options: TabOptions
        @Composable
        get() = TabOptions(
            index = 0u,
            title = "Beranda",
            icon = rememberVectorPainter(Icons.Filled.Home)
        )

    @Composable
    override fun Content() {
        HomeScreen.Content()
    }
}

object ExploreTab : Tab {
    override val options: TabOptions
        @Composable
        get() = TabOptions(
            index = 1u,
            title = "Jelajahi",
            icon = rememberVectorPainter(Icons.Filled.Explore)
        )

    @Composable
    override fun Content() {
        ProvinceListScreen.Content()
    }
}

object BookmarkTab : Tab {
    override val options: TabOptions
        @Composable
        get() = TabOptions(
            index = 2u,
            title = "Tersimpan",
            icon = rememberVectorPainter(Icons.Filled.Bookmark)
        )

    @Composable
    override fun Content() {
        BookmarkScreen.Content()
    }
}

object ProfileTab : Tab {
    override val options: TabOptions
        @Composable
        get() = TabOptions(
            index = 3u,
            title = "Profil",
            icon = rememberVectorPainter(Icons.Filled.Person)
        )

    @Composable
    override fun Content() {
        ProfileScreen.Content()
    }
}
