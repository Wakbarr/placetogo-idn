package com.example.placetogo_idn

import android.app.Application
import com.example.placetogo_idn.di.androidDatabaseModule
import com.example.placetogo_idn.di.appModules
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin
import org.koin.core.logger.Level

class PlaceToGoApp : Application() {
    override fun onCreate() {
        super.onCreate()
        AppContextHolder.applicationContext = this
        startKoin {
            androidLogger(Level.ERROR)
            androidContext(this@PlaceToGoApp)
            modules(appModules + listOf(androidDatabaseModule))
        }
    }
}
