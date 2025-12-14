package com.example.campus360.model

enum class CellType {
    WALKABLE,
    WALL,
    STAIR,
    ENTRANCE,
    ROOM,
    POI
}

data class GridCell(
    val x: Int,
    val y: Int,
    val type: CellType
)
