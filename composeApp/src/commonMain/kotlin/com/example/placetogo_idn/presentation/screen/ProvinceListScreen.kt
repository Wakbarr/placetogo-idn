package com.example.placetogo_idn.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import cafe.adriel.voyager.navigator.LocalNavigator
import cafe.adriel.voyager.navigator.currentOrThrow
import com.example.placetogo_idn.navigation.PlaceListScreen
import com.example.placetogo_idn.domain.model.Province
import com.example.placetogo_idn.presentation.viewmodel.HomeViewModel
import com.example.placetogo_idn.presentation.viewmodel.UiState
import com.example.placetogo_idn.ui.theme.Spacing
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProvinceListScreen() {
    val viewModel = koinViewModel<HomeViewModel>()
    val uiState by viewModel.uiState.collectAsState()
    val navigator = LocalNavigator.currentOrThrow
    var query by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = { Text("Jelajahi Indonesia", fontWeight = FontWeight.SemiBold) })
        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            placeholder = { Text("Cari provinsi...") },
            modifier = Modifier.fillMaxWidth().padding(horizontal = Spacing.md, vertical = Spacing.sm),
            singleLine = true,
            leadingIcon = { Text("🔍") }
        )
        when (val state = uiState) {
            is UiState.Loading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }
            is UiState.Error -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text(state.message)
            }
            is UiState.Success -> {
                val filtered = state.data.provinces.filter {
                    query.isBlank() || it.name.contains(query, ignoreCase = true)
                }
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(Spacing.md),
                    horizontalArrangement = Arrangement.spacedBy(Spacing.sm),
                    verticalArrangement = Arrangement.spacedBy(Spacing.sm)
                ) {
                    items(filtered) { province ->
                        Card(
                            onClick = { navigator.push(PlaceListScreen(province.id, province.name)) },
                            modifier = Modifier.fillMaxWidth().aspectRatio(1.2f)
                        ) {
                            Box(modifier = Modifier.fillMaxSize().padding(Spacing.md)) {
                                Column(modifier = Modifier.align(Alignment.BottomStart)) {
                                    Text("🏔️", style = MaterialTheme.typography.headlineLarge)
                                    Text(province.name, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                    Text("${province.placeCount} tempat", style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
