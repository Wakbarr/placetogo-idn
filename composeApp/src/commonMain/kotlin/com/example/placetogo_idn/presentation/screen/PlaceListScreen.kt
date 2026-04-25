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
import com.example.placetogo_idn.navigation.PlaceDetailScreen
import com.example.placetogo_idn.presentation.viewmodel.PlaceListViewModel
import com.example.placetogo_idn.presentation.viewmodel.UiState
import com.example.placetogo_idn.ui.theme.Spacing
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PlaceListScreen(provinceId: String, provinceName: String) {
    val viewModel = koinViewModel<PlaceListViewModel> { parametersOf(provinceId, provinceName) }
    val uiState by viewModel.uiState.collectAsState()
    val navigator = LocalNavigator.currentOrThrow

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text(provinceName, fontWeight = FontWeight.SemiBold) },
            navigationIcon = {
                IconButton(onClick = { navigator.pop() }) {
                    Text("←")
                }
            }
        )
        when (val state = uiState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is UiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("😕", style = MaterialTheme.typography.displayMedium)
                    Text(state.message)
                    Button(onClick = {}) { Text("Coba Lagi") }
                }
            }
            is UiState.Success -> {
                if (state.data.isEmpty()) {
                    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🏜️", style = MaterialTheme.typography.displayMedium)
                            Text("Belum ada tempat di provinsi ini", style = MaterialTheme.typography.bodyLarge)
                        }
                    }
                } else {
                    LazyColumn(contentPadding = PaddingValues(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                        items(state.data) { place ->
                            Card(
                                onClick = { navigator.push(PlaceDetailScreen(place.id)) },
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(modifier = Modifier.padding(Spacing.md)) {
                                    Text("🏛️", style = MaterialTheme.typography.headlineLarge, modifier = Modifier.padding(end = Spacing.sm))
                                    Column {
                                        Text(place.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Text(place.category.displayName, style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.primary)
                                        Text(place.address, style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                                        Text("⭐ ${place.rating} (${place.reviewCount} ulasan) • ${place.priceRange.label}",
                                            style = MaterialTheme.typography.labelSmall)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
