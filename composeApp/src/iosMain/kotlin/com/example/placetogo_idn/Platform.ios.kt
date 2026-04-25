package com.example.placetogo_idn

import platform.Foundation.NSURL
import platform.UIKit.UIActivityViewController
import platform.UIKit.UIApplication
import platform.UIKit.UIDevice

class IOSPlatform : Platform {
    override val name: String = UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion
}

actual fun getPlatform(): Platform = IOSPlatform()

actual fun getPlatformName(): String =
    UIDevice.currentDevice.systemName() + " " + UIDevice.currentDevice.systemVersion

actual fun openMaps(lat: Double, lng: Double, name: String) {
    val encodedName = name.replace(" ", "+")
    // Try Apple Maps first
    val appleMapsUrl = NSURL.URLWithString("maps://?q=$encodedName&ll=$lat,$lng")
    if (appleMapsUrl != null && UIApplication.sharedApplication.canOpenURL(appleMapsUrl)) {
        UIApplication.sharedApplication.openURL(appleMapsUrl)
        return
    }
    // Fallback to Google Maps
    val googleMapsUrl = NSURL.URLWithString("https://maps.google.com/?q=$lat,$lng")
    if (googleMapsUrl != null) {
        UIApplication.sharedApplication.openURL(googleMapsUrl)
    }
}

actual fun sharePlace(name: String, address: String) {
    val text = "Kunjungi $name\n📍 $address\n\nDitemukan di PlaceToGo Indonesia"
    val activityController = UIActivityViewController(
        activityItems = listOf(text),
        applicationActivities = null
    )
    UIApplication.sharedApplication.keyWindow?.rootViewController
        ?.presentViewController(activityController, animated = true, completion = null)
}