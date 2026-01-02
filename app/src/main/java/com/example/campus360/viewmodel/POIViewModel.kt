package com.example.campus360.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.campus360.data.CampusRepository
import com.example.campus360.model.POI

class POIViewModel(private val context: Context) : ViewModel() {
    var category by mutableStateOf<String?>(null)
        private set

    var pois by mutableStateOf(listOf<POI>())
        private set

    fun load(cat: String? = null) {
        category = cat
        pois = CampusRepository.listPOIs(context, cat)
    }
}
