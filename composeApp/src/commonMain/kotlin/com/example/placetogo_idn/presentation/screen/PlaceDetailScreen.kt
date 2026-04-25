package com.example.placetogo_idn.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.placetogo_idn.openMaps
import com.example.placetogo_idn.presentation.viewmodel.PlaceDetailViewModel
import com.example.placetogo_idn.presentation.viewmodel.UiState
import com.example.placetogo_idn.sharePlace
import com.example.placetogo_idn.ui.theme.Spacing
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceDetailScreen(placeId: String) {
    val viewModel = koinViewModel<PlaceDetailViewModel> { parametersOf(placeId) }
    val uiState by viewModel.uiState.collectAsState()
    val navigator = LocalNavigator.currentOrThrow

    when (val state = uiState) {
        is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        is UiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("😕", style = MaterialTheme.typography.displayMedium)
                Text(state.message)
                Button(onClick = { navigator.pop() }) { Text("Kembali") }
            }
        }
        is UiState.Success -> {
            val data = state.data
            val place = data.place
            Scaffold(
                topBar = {
                    TopAppBar(
                        title = { Text(place.name, fontWeight = FontWeight.SemiBold, maxLines = 1) },
                        navigationIcon = {
                            IconButton(onClick = { navigator.pop() }) { Text("←") }
                        },
                        actions = {
                            IconButton(onClick = { viewModel.onBookmarkToggle() }) {
                                Text(if (place.isBookmarked) "🔖" else "📌")
                            }
                        }
                    )
                },
                bottomBar = {
                    Row(modifier = Modifier.fillMaxWidth().padding(Spacing.md), horizontalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        OutlinedButton(
                            onClick = { sharePlace(place.name, place.address) },
                            modifier = Modifier.weight(1f)
                        ) { Text("Bagikan") }
                        Button(
                            onClick = { openMaps(place.latitude, place.longitude, place.name) },
                            modifier = Modifier.weight(1f)
                        ) { Text("📍 Buka Maps") }
                    }
                }
            ) { padding ->
                LazyColumn(modifier = Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(Spacing.md)) {
                    item {
                        Text("🏛️", style = MaterialTheme.typography.displayLarge)
                        Spacer(Modifier.height(Spacing.sm))
                        Text(place.name, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                        Text("${place.category.displayName} • ${place.priceRange.displayName}",
                            style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.height(Spacing.sm))
                        Text("⭐ ${place.rating} (${place.reviewCount} ulasan)", style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(Spacing.sm))
                        Text("📍 ${place.address}", style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(Spacing.md))
                        HorizontalDivider()
                        Spacer(Modifier.height(Spacing.md))
                        Text("Deskripsi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        Spacer(Modifier.height(Spacing.sm))
                        Text(place.description, style = MaterialTheme.typography.bodyMedium)
                        Spacer(Modifier.height(Spacing.md))
                        if (place.tags.isNotEmpty()) {
                            Text("Tag: ${place.tags.joinToString(" • ")}", style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                        if (data.similarPlaces.isNotEmpty()) {
                            Spacer(Modifier.height(Spacing.md))
                            HorizontalDivider()
                            Spacer(Modifier.height(Spacing.md))
                            Text("Tempat Serupa", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                        }
                    }
                    items(data.similarPlaces) { similar ->
                        Card(modifier = Modifier.fillMaxWidth().padding(vertical = Spacing.xs)) {
                            Row(modifier = Modifier.padding(Spacing.sm)) {
                                Text("🏛️", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(end = Spacing.sm))
                                Column {
                                    Text(similar.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("⭐ ${similar.rating}", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
