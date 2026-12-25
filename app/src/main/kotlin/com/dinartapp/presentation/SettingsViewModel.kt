package com.dinartapp.presentation

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dinartapp.datastore.DataStoreManager
import com.dinartapp.datastore.UserSettings
import com.dinartapp.util.Constants
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

data class SettingsUiState(
    val loading: Boolean = true,
    val theme: Int = UserSettings.THEME_SYSTEM,
    val language: String = "en",
    val version: String = Constants.VERSION_NAME
)

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val dataStore = DataStoreManager(application)

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            combine(dataStore.themeFlow, dataStore.languageFlow) { theme, language ->
                SettingsUiState(loading = false, theme = theme, language = language)
            }.collect { _uiState.value = it }
        }
    }

    fun setTheme(theme: Int) {
        viewModelScope.launch { dataStore.setTheme(theme) }
    }

    fun setLanguage(language: String) {
        viewModelScope.launch { dataStore.setLanguage(language) }
    }
}
