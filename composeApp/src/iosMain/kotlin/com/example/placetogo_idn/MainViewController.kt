package com.example.placetogo_idn

import androidx.compose.ui.window.ComposeUIViewController
import com.example.placetogo_idn.data.local.db.DatabaseDriverFactory
import com.example.placetogo_idn.di.appModules
import org.koin.core.context.startKoin
import org.koin.dsl.module

fun MainViewController() = ComposeUIViewController {
    App()
}

fun initKoin() {
    startKoin {
        modules(appModules + listOf(
            module { single { DatabaseDriverFactory() } }
        ))
    }
}