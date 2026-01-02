package com.example.campus360.viewmodel

import android.app.Application
import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel

class SettingsViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs =
        application.getSharedPreferences("settings", Context.MODE_PRIVATE)

    var language by mutableStateOf(
        prefs.getString("lang", "en") ?: "en"
    )
        private set

    var preferAccessibleRoutes by mutableStateOf(
        prefs.getBoolean("accessible_routes", false)
    )
        private set

    var darkMode by mutableStateOf(
        prefs.getBoolean("dark_mode", false)
    )
        private set

    fun updateLanguage(lang: String) {
        language = lang
        prefs.edit().putString("lang", lang).apply()
    }

    fun toggleAccessibility() {
        preferAccessibleRoutes = !preferAccessibleRoutes
        prefs.edit()
            .putBoolean("accessible_routes", preferAccessibleRoutes)
            .apply()
    }

    fun toggleDarkMode() {
        darkMode = !darkMode
        prefs.edit()
            .putBoolean("dark_mode", darkMode)
            .apply()
    }
}
