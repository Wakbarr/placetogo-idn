package com.example.placetogo_idn.presentation.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import com.example.placetogo_idn.presentation.viewmodel.SearchViewModel
import com.example.placetogo_idn.presentation.viewmodel.UiState
import com.example.placetogo_idn.ui.theme.Spacing
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchScreen() {
    val viewModel = koinViewModel<SearchViewModel>()
    val query by viewModel.query.collectAsState()
    val results by viewModel.searchResults.collectAsState()
    val recentSearches by viewModel.recentSearches.collectAsState()
    val navigator = LocalNavigator.currentOrThrow

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = {
                OutlinedTextField(
                    value = query,
                    onValueChange = { viewModel.updateQuery(it) },
                    placeholder = { Text("Cari tempat wisata, kuliner...") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
            },
            navigationIcon = {
                IconButton(onClick = { navigator.pop() }) { Text("←") }
            }
        )
        if (query.isBlank()) {
            LazyColumn(contentPadding = PaddingValues(Spacing.md)) {
                if (recentSearches.isNotEmpty()) {
                    item {
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text("Pencarian Terakhir", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                            TextButton(onClick = { viewModel.clearAllRecentSearches() }) { Text("Hapus Semua") }
                        }
                    }
                    items(recentSearches) { recent ->
                        ListItem(
                            headlineContent = { Text(recent) },
                            leadingContent = { Text("🕐") },
                            trailingContent = {
                                IconButton(onClick = { viewModel.removeRecentSearch(recent) }) { Text("✕") }
                            },
                            modifier = Modifier.clickable(
                                indication = null,
                                interactionSource = remember { MutableInteractionSource() }
                            ) { viewModel.updateQuery(recent) }
                        )
                    }
                }
            }
        } else {
            when (val state = results) {
                is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
                is UiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(state.message)
                }
                is UiState.Success -> {
                    if (state.data.isEmpty() && query.length >= 2) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text("🔍", style = MaterialTheme.typography.displayMedium)
                                Text("Tidak ada hasil untuk \"$query\"", style = MaterialTheme.typography.bodyLarge)
                            }
                        }
                    } else {
                        LazyColumn(contentPadding = PaddingValues(Spacing.md)) {
                            items(state.data) { place ->
                                ListItem(
                                    headlineContent = { Text(place.name, fontWeight = FontWeight.Medium) },
                                    supportingContent = { Text("${place.category.displayName} • ${place.address}", maxLines = 1) },
                                    leadingContent = { Text("🏛️") },
                                    modifier = Modifier.clickable(
                                        indication = null,
                                        interactionSource = remember { MutableInteractionSource() }
                                    ) {
                                        viewModel.saveRecentSearch(query)
                                        navigator.push(PlaceDetailScreen(place.id))
                                    }
                                )
                                HorizontalDivider()
                            }
                        }
                    }
                }
            }
        }
    }
}
