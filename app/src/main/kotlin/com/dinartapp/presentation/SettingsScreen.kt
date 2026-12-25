package com.dinartapp.presentation

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.dinartapp.datastore.UserSettings

@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel,
    onNavigate: (String) -> Unit
) {
    val uiState by viewModel.uiState.collectAsState()

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item { SectionTitle("Appearance") }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(vertical = 8.dp)) {
                    OptionRow(
                        label = "System default",
                        selected = uiState.theme == UserSettings.THEME_SYSTEM,
                        onClick = { viewModel.setTheme(UserSettings.THEME_SYSTEM) }
                    )
                    OptionRow(
                        label = "Light",
                        selected = uiState.theme == UserSettings.THEME_LIGHT,
                        onClick = { viewModel.setTheme(UserSettings.THEME_LIGHT) }
                    )
                    OptionRow(
                        label = "Dark",
                        selected = uiState.theme == UserSettings.THEME_DARK,
                        onClick = { viewModel.setTheme(UserSettings.THEME_DARK) }
                    )
                }
            }
        }

        item { SectionTitle("Language") }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(vertical = 8.dp)) {
                    OptionRow(
                        label = "English",
                        selected = uiState.language == "en",
                        onClick = { viewModel.setLanguage("en") }
                    )
                    OptionRow(
                        label = "Arabic",
                        selected = uiState.language == "ar",
                        onClick = { viewModel.setLanguage("ar") }
                    )
                    OptionRow(
                        label = "French",
                        selected = uiState.language == "fr",
                        onClick = { viewModel.setLanguage("fr") }
                    )
                }
            }
        }

        item { SectionTitle("About") }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        text = "DinarTrack",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Personal finance tracker for Algerian Dinar (DZD)",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Text(
                        text = "Version ${uiState.version}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }

        item { SectionTitle("Data & privacy") }
        item {
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(16.dp)) {
                    Text(
                        text = "All data is stored locally on your device. No internet connection is used.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
private fun OptionRow(
    label: String,
    selected: Boolean,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        RadioButton(selected = selected, onClick = onClick)
        Text(label, style = MaterialTheme.typography.bodyLarge)
    }
}
