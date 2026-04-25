package com.example.placetogo_idn

import androidx.compose.runtime.*
import cafe.adriel.voyager.navigator.Navigator
import cafe.adriel.voyager.transitions.SlideTransition
import com.example.placetogo_idn.navigation.SplashScreen
import com.example.placetogo_idn.ui.theme.PlaceToGoTheme

// Android: Koin started in PlaceToGoApp (Application class)
// iOS: Koin started via iosMain KoinApplication wrapper

@Composable
fun App() {
    var isDarkTheme by remember { mutableStateOf(false) }
    PlaceToGoTheme(darkTheme = isDarkTheme) {
        Navigator(screen = SplashScreen) { navigator ->
            SlideTransition(navigator)
        }
    }
}