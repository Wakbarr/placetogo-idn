package com.example.placetogo_idn.presentation.screen

import androidx.compose.animation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.placetogo_idn.navigation.MainScreen
import com.example.placetogo_idn.ui.theme.Primary
import com.example.placetogo_idn.ui.theme.Spacing
import kotlinx.coroutines.launch

private data class OnboardingPage(
    val emoji: String,
    val title: String,
    val subtitle: String
)

private val pages = listOf(
    OnboardingPage(
        emoji = "🗺️",
        title = "Temukan Tempat Terbaik\ndi Setiap Provinsi",
        subtitle = "Jelajahi ribuan destinasi wisata, kuliner, dan hiburan dari Sabang sampai Merauke."
    ),
    OnboardingPage(
        emoji = "🎯",
        title = "Filter Sesuai Budget\n& Kategorimu",
        subtitle = "Temukan tempat yang cocok dengan selera dan anggaran perjalananmu dengan mudah."
    ),
    OnboardingPage(
        emoji = "🔖",
        title = "Simpan & Rencanakan\nPerjalananmu",
        subtitle = "Simpan tempat favoritmu dan rencanakan itinerary perjalanan impianmu."
    )
)

@Composable
fun OnboardingScreen() {
    val navigator = LocalNavigator.currentOrThrow
    val pagerState = rememberPagerState { pages.size }
    val scope = rememberCoroutineScope()

    fun navigateToMain() {
        // TODO: save onboarding_done = true to settings
        navigator.replace(MainScreen)
    }

    Box(modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        // Skip button
        TextButton(
            onClick = { navigateToMain() },
            modifier = Modifier.align(Alignment.TopEnd).padding(Spacing.md)
        ) {
            Text("Lewati", color = MaterialTheme.colorScheme.primary)
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(Spacing.lg),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(Modifier.height(48.dp))
            HorizontalPager(
                state = pagerState,
                modifier = Modifier.weight(1f)
            ) { page ->
                Column(
                    modifier = Modifier.fillMaxSize(),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(pages[page].emoji, fontSize = 96.sp)
                    Spacer(Modifier.height(Spacing.xl))
                    Text(
                        text = pages[page].title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onBackground
                    )
                    Spacer(Modifier.height(Spacing.md))
                    Text(
                        text = pages[page].subtitle,
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }

            // Pager indicator
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                repeat(pages.size) { index ->
                    val isSelected = pagerState.currentPage == index
                    Box(
                        modifier = Modifier
                            .animateContentSize()
                            .height(8.dp)
                            .width(if (isSelected) 24.dp else 8.dp)
                            .clip(CircleShape)
                            .background(if (isSelected) Primary else Primary.copy(alpha = 0.3f))
                    )
                }
            }

            Spacer(Modifier.height(Spacing.xl))
            Button(
                onClick = {
                    if (pagerState.currentPage < pages.size - 1) {
                        scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) }
                    } else {
                        navigateToMain()
                    }
                },
                modifier = Modifier.fillMaxWidth().height(52.dp),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    text = if (pagerState.currentPage < pages.size - 1) "Lanjut" else "Mulai Jelajahi",
                    style = MaterialTheme.typography.labelLarge
                )
            }
            Spacer(Modifier.height(Spacing.lg))
        }
    }
}
