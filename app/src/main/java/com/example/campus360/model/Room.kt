package com.example.campus360.model

import androidx.annotation.DrawableRes

enum class RoomType {
    LECTURE,
    MEETING,
    LAB,
    OTHER
}

data class Room(
    val id: String,
    val building: String,
    val floor: Int,
    val name: String,
    val description: String,
    val isAccessible: Boolean,
    val type: RoomType,
    @DrawableRes
    val imageRes: Int
)
