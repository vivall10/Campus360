package com.example.campus360

import org.junit.Test
import org.junit.Assert.*
import com.example.campus360.model.Room

class RoomSearchTest {

    @Test
    fun searchRoom_byName_returnsCorrectRoom() {
        // Arrange
        val rooms = listOf(
            Room("1", "J Block", 1, "J1620", "Lecture Room", true, 0),
            Room("2", "C Block", 0, "Cafeteria", "Food Area", true, 0)
        )

        // Act
        val result = rooms.filter { it.name.contains("J1620", ignoreCase = true) }

        // Assert
        assertEquals(1, result.size)
        assertEquals("J1620", result.first().name)
    }
}
