package com.example.campus360.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class SettingsViewModel : ViewModel() {

    var language by mutableStateOf("en") // "en" or "sv" short
        private set

    var preferAccessibleRoutes by mutableStateOf(false)
        private set

    var darkMode by mutableStateOf(false)
        private set

    fun updateLanguage(lang: String) {  // ✔ renamed to avoid clash
        language = lang
    }

    fun toggleAccessibility() {
        preferAccessibleRoutes = !preferAccessibleRoutes
    }

    fun toggleDarkMode() {
        darkMode = !darkMode
    }
}
