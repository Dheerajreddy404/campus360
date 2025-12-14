package com.example.campus360.data

import androidx.compose.ui.graphics.Color
import com.example.campus360.model.Location

/**
 * Small helper for POI related queries and color mapping.
 * It reads from LocationsData (which you already have in the project).
 */

object POIData {

    private val defaultColors = mapOf(
        "library" to Color(0xFF1976D2),
        "cafeteria" to Color(0xFFEF6C00),
        "poi" to Color(0xFF6A1B9A),
        "entrance" to Color(0xFF2E7D32),
        "stair" to Color(0xFFB71C1C)
    )

    fun poisForFloor(floor: Int): List<Location> {
        return LocationsData.locationsForFloor(floor).filter {
            val t = it.type.lowercase()
            t == "poi" || t == "library" || t == "cafeteria" || t == "entrance"
        }
    }

    fun colorForType(type: String) = defaultColors[type.lowercase()] ?: Color.Magenta
}