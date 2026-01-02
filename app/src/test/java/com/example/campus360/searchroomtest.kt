package com.example.campus360

import org.junit.Test
import org.junit.Assert.*
import com.example.campus360.model.Room

class SearchRoomTest {

    @Test
    fun searchRoom_findsMatchingRoom() {
        // Arrange
        val rooms = listOf(
            Room("1", "C Block", 1, "C101", "Lecture Room", true, 0),
            Room("2", "J Block", 1, "J1620", "Lecture Room", true, 0),
            Room("3", "C Block", 0, "Cafeteria", "Food Area", true, 0)
        )

        // Act
        val result = rooms.filter {
            it.name.contains("J1620", ignoreCase = true)
        }

        // Assert
        assertEquals(1, result.size)
        assertEquals("J1620", result.first().name)
    }
}
