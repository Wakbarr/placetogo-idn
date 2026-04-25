package com.example.placetogo_idn

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Build

class AndroidPlatform : Platform {
    override val name: String = "Android ${Build.VERSION.SDK_INT}"
}

actual fun getPlatform(): Platform = AndroidPlatform()

actual fun getPlatformName(): String = "Android ${Build.VERSION.SDK_INT}"

// Note: context is passed via Koin in a real implementation.
// For now, using application context via a global holder.
actual fun openMaps(lat: Double, lng: Double, name: String) {
    val uri = Uri.parse("geo:$lat,$lng?q=$lat,$lng(${Uri.encode(name)})")
    val intent = Intent(Intent.ACTION_VIEW, uri).apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    AppContextHolder.applicationContext?.startActivity(intent)
}

actual fun sharePlace(name: String, address: String) {
    val text = "Kunjungi $name\n📍 $address\n\nDitemukan di PlaceToGo Indonesia"
    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_TEXT, text)
        flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    val chooser = Intent.createChooser(intent, "Bagikan ke...").apply {
        flags = Intent.FLAG_ACTIVITY_NEW_TASK
    }
    AppContextHolder.applicationContext?.startActivity(chooser)
}

object AppContextHolder {
    var applicationContext: Context? = null
}