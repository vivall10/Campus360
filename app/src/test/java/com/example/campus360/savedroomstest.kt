package com.example.campus360

import org.junit.Test
import org.junit.Assert.*
import com.example.campus360.model.Room

class SavedRoomsTest {

    @Test
    fun saveRoom_addsRoomToSavedList() {
        // Arrange
        val savedRooms = mutableListOf<Room>()
        val room = Room(
            id = "3",
            building = "C Block",
            floor = 0,
            name = "Cafeteria",
            description = "Main Cafeteria",
            isAccessible = true,
            imageRes = 0
        )

        // Act
        savedRooms.add(room)

        // Assert
        assertTrue(savedRooms.contains(room))
        assertEquals(1, savedRooms.size)
    }

    @Test
    fun removeRoom_removesRoomFromSavedList() {
        // Arrange
        val room = Room("1", "J Block", 1, "J1620", "Lecture Room", true, 0)
        val savedRooms = mutableListOf(room)

        // Act
        savedRooms.remove(room)

        // Assert
        assertTrue(savedRooms.isEmpty())
    }
}
