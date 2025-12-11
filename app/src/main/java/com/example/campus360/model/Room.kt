package com.example.campus360.model

import androidx.annotation.DrawableRes

data class  Room(
    val id: String,
    val building:  String,
    val floor: Int,
    val name: String,
    val description: String,
    val isAccessible: Boolean,
    @param:DrawableRes
    val imageRes:  Int
)
