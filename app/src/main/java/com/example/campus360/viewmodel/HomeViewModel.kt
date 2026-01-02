package com.example.campus360.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import com.example.campus360.data.CampusRepository
import com.example.campus360.model.Room
import com.example.campus360.model.RoomType

class HomeViewModel(application: Application) : AndroidViewModel(application) {

    private val context = application.applicationContext

    var query by mutableStateOf("")
        private set

    var selectedType by mutableStateOf<RoomType?>(null)
        private set

    var results by mutableStateOf<List<Room>>(emptyList())
        private set

    var hasSearched by mutableStateOf(false)
        private set

    fun updateQuery(q: String) {
        query = q
        hasSearched = q.isNotBlank()
        search()
    }

    fun updateFilter(type: RoomType?) {
        selectedType = type
        search()
    }

    private fun search() {
        results = CampusRepository.searchRooms(
            context = context,
            query = query,
            type = selectedType
        )
    }

    fun clearQuery() {
        query = ""
        results = emptyList()
        hasSearched = false
    }
}
