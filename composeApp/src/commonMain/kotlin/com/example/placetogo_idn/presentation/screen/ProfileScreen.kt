package com.example.placetogo_idn.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.placetogo_idn.presentation.viewmodel.ProfileViewModel
import com.example.placetogo_idn.ui.theme.Spacing
import org.koin.compose.viewmodel.koinViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen() {
    val viewModel = koinViewModel<ProfileViewModel>()
    val uiState by viewModel.uiState.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(title = { Text("Profil", fontWeight = FontWeight.SemiBold) })
        Column(modifier = Modifier.fillMaxSize().padding(Spacing.md), verticalArrangement = Arrangement.spacedBy(Spacing.md)) {
            // Avatar + name
            Card(modifier = Modifier.fillMaxWidth()) {
                Row(modifier = Modifier.padding(Spacing.md), verticalAlignment = Alignment.CenterVertically) {
                    Text("👤", style = MaterialTheme.typography.displaySmall, modifier = Modifier.padding(end = Spacing.md))
                    Column {
                        Text(uiState.userName, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text("Traveler 🌍", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
            // Settings
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(modifier = Modifier.padding(Spacing.md)) {
                    Text("Pengaturan", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.SemiBold)
                    Spacer(Modifier.height(Spacing.sm))
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                        Text("Mode Gelap", style = MaterialTheme.typography.bodyMedium)
                        Switch(checked = uiState.isDarkMode, onCheckedChange = { viewModel.toggleDarkMode() })
                    }
                    HorizontalDivider(modifier = Modifier.padding(vertical = Spacing.sm))
                    ListItem(headlineContent = { Text("Tentang Aplikasi") }, leadingContent = { Text("ℹ️") },
                        trailingContent = { Text("v1.0.0", style = MaterialTheme.typography.labelSmall) })
                }
            }
        }
    }
}
