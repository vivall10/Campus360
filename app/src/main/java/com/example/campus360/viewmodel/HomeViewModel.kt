package com.example.campus360.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.campus360.data.CampusRepository
import com.example.campus360.model.Room

class HomeViewModel : ViewModel() {
    var query by mutableStateOf( "")
        private set

    var results by mutableStateOf(listOf<Room>())
        private set

    fun updateQuery(q: String) {
        query = q
        results = if (q.isNotEmpty()) CampusRepository.searchRooms(q) else emptyList()
    }

    fun clearQuery() {
        updateQuery("")
    }
}
