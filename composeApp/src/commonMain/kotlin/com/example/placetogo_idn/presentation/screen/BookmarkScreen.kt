package com.example.placetogo_idn.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import com.example.placetogo_idn.navigation.PlaceDetailScreen
import com.example.placetogo_idn.presentation.viewmodel.BookmarkViewModel
import com.example.placetogo_idn.ui.theme.Spacing
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BookmarkScreen() {
    val viewModel = koinViewModel<BookmarkViewModel>()
    val bookmarks by viewModel.filteredBookmarks.collectAsState()
    val navigator = LocalNavigator.currentOrThrow

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = { Text("Tempat Tersimpan", fontWeight = FontWeight.SemiBold) })
        if (bookmarks.isEmpty()) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("🔖", style = MaterialTheme.typography.displayLarge)
                    Spacer(Modifier.height(Spacing.md))
                    Text("Belum ada tempat tersimpan", style = MaterialTheme.typography.bodyLarge)
                    Text("Tap ikon bookmark di halaman detail untuk menyimpan", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        } else {
            LazyColumn(contentPadding = PaddingValues(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.sm)) {
                items(bookmarks, key = { it.id }) { place ->
                    Card(
                        onClick = { navigator.push(PlaceDetailScreen(place.id)) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(modifier = Modifier.padding(Spacing.md), verticalAlignment = Alignment.CenterVertically) {
                            Text("🏛️", style = MaterialTheme.typography.headlineMedium, modifier = Modifier.padding(end = Spacing.sm))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(place.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                Text("${place.category.displayName} • ${place.priceRange.displayName}", style = MaterialTheme.typography.labelSmall)
                                Text(place.address, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant, maxLines = 1)
                            }
                            IconButton(onClick = { viewModel.removeBookmark(place.id) }) {
                                Text("🗑️")
                            }
                        }
                    }
                }
            }
        }
    }
}
