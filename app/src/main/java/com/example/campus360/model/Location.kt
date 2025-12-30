package com.example.campus360.model

data class Location(
    val id: String,
    val displayName: String,
    val x: Int,
    val y: Int,
    val floor: Int,
    val type: String,
    val block: String
)