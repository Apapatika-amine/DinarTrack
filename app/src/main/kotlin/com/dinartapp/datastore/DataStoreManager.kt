package com.dinartapp.datastore

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.dinartapp.util.Constants
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = Constants.DATASTORE_NAME
)

data class UserSettings(
    val theme: Int = THEME_SYSTEM,
    val language: String = "en"
) {
    companion object {
        const val THEME_SYSTEM = 0
        const val THEME_LIGHT = 1
        const val THEME_DARK = 2
    }
}

class DataStoreManager(private val context: Context) {

    val themeFlow: Flow<Int> = context.settingsDataStore.data
        .map { it[THEME_KEY] ?: UserSettings.THEME_SYSTEM }

    val languageFlow: Flow<String> = context.settingsDataStore.data
        .map { it[LANGUAGE_KEY] ?: "en" }

    suspend fun setTheme(theme: Int) {
        context.settingsDataStore.edit { it[THEME_KEY] = theme }
    }

    suspend fun setLanguage(language: String) {
        context.settingsDataStore.edit { it[LANGUAGE_KEY] = language }
    }

    suspend fun deleteAll() {
        context.settingsDataStore.edit { it.clear() }
    }

    companion object {
        private val THEME_KEY = intPreferencesKey("theme")
        private val LANGUAGE_KEY = stringPreferencesKey("language")
    }
}
