// Compose Multiplatform
implementation(compose.runtime)
implementation(compose.foundation)
implementation(compose.material3)
implementation(compose.ui)
implementation(compose.components.resources)

// Navigation - Voyager
implementation("cafe.adriel.voyager:voyager-navigator:1.1.0")
implementation("cafe.adriel.voyager:voyager-tab-navigator:1.1.0")
implementation("cafe.adriel.voyager:voyager-transitions:1.1.0")
implementation("cafe.adriel.voyager:voyager-koin:1.1.0")

// DI - Koin
implementation("io.insert-koin:koin-core:3.6.0")
implementation("io.insert-koin:koin-compose:1.2.0")
implementation("io.insert-koin:koin-android:3.6.0")

// Database - SQLDelight
implementation("app.cash.sqldelight:runtime:2.0.2")
implementation("app.cash.sqldelight:coroutines-extensions:2.0.2")
androidMain.implementation("app.cash.sqldelight:android-driver:2.0.2")
iosMain.implementation("app.cash.sqldelight:native-driver:2.0.2")

// Network - Ktor
implementation("io.ktor:ktor-client-core:2.3.x")
implementation("io.ktor:ktor-client-content-negotiation:2.3.x")
implementation("io.ktor:ktor-serialization-kotlinx-json:2.3.x")
androidMain.implementation("io.ktor:ktor-client-android:2.3.x")
iosMain.implementation("io.ktor:ktor-client-darwin:2.3.x")

// Image - Coil3
implementation("io.coil-kt.coil3:coil-compose:3.0.x")
implementation("io.coil-kt.coil3:coil-network-ktor:3.0.x")

// Serialization
implementation("org.jetbrains.kotlinx:kotlinx-serialization-json:1.7.x")

// Coroutines
implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.8.x")
androidMain.implementation("org.jetbrains.kotlinx:kotlinx-coroutines-android:1.8.x")

// ViewModel KMP
implementation("androidx.lifecycle:lifecycle-viewmodel:2.8.x")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.x")

// Settings (multiplatform prefs)
implementation("com.russhwolf:multiplatform-settings:1.1.x")
implementation("com.russhwolf:multiplatform-settings-coroutines:1.1.x")