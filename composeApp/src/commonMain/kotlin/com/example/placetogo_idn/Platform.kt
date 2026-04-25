package com.example.placetogo_idn

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform
expect fun openMaps(lat: Double, lng: Double, name: String)
expect fun sharePlace(name: String, address: String)
expect fun getPlatformName(): String