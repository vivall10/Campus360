package com.example.campus360.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.campus360.data.CampusRepository
import com.example.campus360.model.Room

class RoomViewModel : ViewModel() {

    var room: Room? by mutableStateOf(null)
        private set

    private val savedIds = mutableSetOf<String>()

    var isSaved: Boolean by mutableStateOf(false)
        private set

    fun loadRoom(id: String?) {
        if (id == null) { room = null; return }
        room = CampusRepository.getRoomById(id)
        isSaved = room?.id?.let { savedIds.contains(it) } ?: false
    }

    fun toggleSave() {
        val id = room?.id ?: return
        if (savedIds.contains(id)) savedIds.remove(id) else savedIds.add(id)
        isSaved = savedIds.contains(id)
    }

    fun getSavedRooms(): List<Room> = savedIds.mapNotNull { CampusRepository.getRoomById(it) }
}
