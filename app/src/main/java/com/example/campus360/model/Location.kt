package com.example.campus360.model

data class Location(
    val id: String,
    val displayName: String,
    val x: Int,
    val y: Int,
    val floor: Int = 0,   // new: floor index (0-based)
    val type: String = "room" // new: optional type like "class","lab","library","poi"
)
