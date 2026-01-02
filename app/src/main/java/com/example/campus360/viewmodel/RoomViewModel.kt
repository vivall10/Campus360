package com.example.campus360.viewmodel

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.campus360.data.CampusRepository
import com.example.campus360.model.Room

class RoomViewModel : ViewModel() {

    // Currently viewed room
    var room: Room? by mutableStateOf(null)
        private set

    // In-memory saved room IDs
    private val savedIds = mutableSetOf<String>()

    // Save state
    var isSaved by mutableStateOf(false)
        private set

    /**
     * Load room using Context (repository unchanged)
     */
    fun loadRoom(context: Context, id: String?) {
        if (id == null) {
            room = null
            isSaved = false
            return
        }

        val normalizedId = id.lowercase()

        room = CampusRepository.getRoomById(context, normalizedId)
        isSaved = savedIds.contains(normalizedId)
    }

    /**
     * Toggle save / unsave
     */
    fun toggleSave() {
        val id = room?.id ?: return

        if (savedIds.contains(id)) {
            savedIds.remove(id)
        } else {
            savedIds.add(id)
        }

        isSaved = savedIds.contains(id)
    }

    /**
     * Get saved rooms
     */
    fun getSavedRooms(context: Context): List<Room> =
        savedIds.mapNotNull { CampusRepository.getRoomById(context, it) }
}
