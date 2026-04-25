package com.example.placetogo_idn.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material3.*
import androidx.compose.material3.pulltorefresh.PullToRefreshBox
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.placetogo_idn.navigation.PlaceListScreen
import com.example.placetogo_idn.navigation.SearchScreen
import com.example.placetogo_idn.presentation.viewmodel.HomeViewModel
import com.example.placetogo_idn.presentation.viewmodel.UiState
import com.example.placetogo_idn.ui.theme.Spacing
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen() {
    val viewModel = koinViewModel<HomeViewModel>()
    val uiState by viewModel.uiState.collectAsState()
    val navigator = LocalNavigator.currentOrThrow
    var isRefreshing by remember { mutableStateOf(false) }

    PullToRefreshBox(
        isRefreshing = isRefreshing,
        onRefresh = {
            isRefreshing = true
            viewModel.loadData()
            isRefreshing = false
        }
    ) {
        when (val state = uiState) {
            is UiState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is UiState.Error -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("😕", style = MaterialTheme.typography.displayMedium)
                        Spacer(Modifier.height(16.dp))
                        Text(state.message, style = MaterialTheme.typography.bodyLarge)
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = { viewModel.loadData() }) { Text("Coba Lagi") }
                    }
                }
            }
            is UiState.Success -> {
                val data = state.data
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 16.dp)
                ) {
                    item {
                        // Header
                        Column(modifier = Modifier.padding(Spacing.md)) {
                            Text(
                                "Selamat Datang! 👋",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            Text(
                                "Jelajahi Indonesia",
                                style = MaterialTheme.typography.headlineMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(Modifier.height(Spacing.sm))
                            // Search bar (non-interactive, navigates to SearchScreen on tap)
                            OutlinedCard(
                                onClick = { navigator.push(SearchScreen) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier.padding(Spacing.md).fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text("🔍", modifier = Modifier.padding(end = 8.dp))
                                    Text(
                                        "Cari tempat wisata, kuliner...",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    }
                    item {
                        // Provinsi section
                        Column(modifier = Modifier.padding(horizontal = Spacing.md)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text("Jelajahi Provinsi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                TextButton(onClick = {}) { Text("Lihat Semua") }
                            }
                        }
                        LazyRow(
                            contentPadding = PaddingValues(horizontal = Spacing.md),
                            horizontalArrangement = Arrangement.spacedBy(Spacing.sm)
                        ) {
                            items(data.provinces) { province ->
                                Card(
                                    onClick = { navigator.push(PlaceListScreen(province.id, province.name)) },
                                    modifier = Modifier.width(140.dp)
                                ) {
                                    Column(modifier = Modifier.padding(Spacing.sm)) {
                                        Text("🏔️", style = MaterialTheme.typography.displaySmall)
                                        Text(province.name, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold)
                                        Text("${province.placeCount} tempat", style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Spacer(Modifier.height(Spacing.md))
                        Column(modifier = Modifier.padding(horizontal = Spacing.md)) {
                            Text("Tempat Populer", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                            Spacer(Modifier.height(Spacing.sm))
                        }
                    }
                    items(data.popularPlaces) { place ->
                        Card(
                            onClick = { navigator.push(com.example.placetogo_idn.navigation.PlaceDetailScreen(place.id)) },
                            modifier = Modifier.fillMaxWidth().padding(horizontal = Spacing.md, vertical = Spacing.xs)
                        ) {
                            Row(modifier = Modifier.padding(Spacing.sm)) {
                                Text("🏛️", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(end = Spacing.sm))
                                Column {
                                    Text(place.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                                    Text(place.address, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                                    Text("⭐ ${place.rating} • ${place.category.displayName}", style = MaterialTheme.typography.labelSmall)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
