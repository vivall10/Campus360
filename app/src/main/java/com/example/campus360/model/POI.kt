package com.example.campus360.model

data class POI(
    val id: String,
    val title: String,
    val category: String,
    val description: String,
    val openingHours: String? = null,
    val typicalCrowd: String? = null
)
