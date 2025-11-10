package com.example.examen.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

class ThemeDataStore(context: Context) {
    private val dataStore = context.dataStore

    private val DARK_THEME_KEY = booleanPreferencesKey("dark_theme_enabled")

    val isDarkTheme: Flow<Boolean> = dataStore.data
        .map { preferences ->
            preferences[DARK_THEME_KEY] ?: false
        }

    suspend fun saveThemePreference(isDark: Boolean) {
        dataStore.edit { settings ->
            settings[DARK_THEME_KEY] = isDark
        }
    }
}