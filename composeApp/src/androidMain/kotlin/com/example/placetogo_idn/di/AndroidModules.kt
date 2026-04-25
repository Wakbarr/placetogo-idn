package com.example.placetogo_idn.di

import com.example.placetogo_idn.data.local.db.DatabaseDriverFactory
import org.koin.android.ext.koin.androidContext
import org.koin.dsl.module

val androidDatabaseModule = module {
    single { DatabaseDriverFactory(androidContext()) }
}
