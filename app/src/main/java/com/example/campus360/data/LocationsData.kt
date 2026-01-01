package com.example.campus360.data

import com.example.campus360.model.Location

object LocationsData {
    // Example: several locations across floor 0 and floor 1.
    // Update coordinates (x,y) and floors to match your actual campus grid.
    val locations = listOf(
        // Floor 0 (ground)
        Location(id = "J001", displayName = "J001", x = 0, y = 0, floor = 0, type = "Class", block = "J"),
        Location(id = "J002", displayName = "J002", x = 0, y = 1, floor = 0, type = "Class", block = "J"),
        Location(id = "J003", displayName = "J003", x = 0, y = 2, floor = 0, type = "Class", block = "J"),
        Location(id = "J004", displayName = "J004", x = 3, y = 3, floor = 0, type = "Class", block = "J"),
        Location(id = "Lab-01", displayName = "Lab-01", x = 0 , y = 3, floor = 0, type = "Lab", block = "J"),
        Location(id = "Restroom", displayName = "Restroom", x = 0 , y = 4, floor = 0, type = "Others", block = "J"),
        Location(id = "block_C", displayName = "Route X block", x = 3 , y = 6, floor = 0, type = "Others", block = "J"),
        Location(id = "Lab-02", displayName = "Lab-02", x = 3 , y = 2, floor = 0, type = "Lab", block = "J"),
        Location(id = "Entrance", displayName = "Entrance", x = 1 , y =6, floor = 0, type = "Others", block = "J"),
        Location(id = "stairs-to-floor-1", displayName = "Stairs-to-floor1", x = 6, y = 1, floor = 0, type = "stairs", block = "J"),
        Location(id = "Study place", displayName = "Study place", x = 5 , y = 4, floor = 0, type = "Others", block = "J"),
        Location(id = "Study place", displayName = "Study place", x = 6 , y = 4, floor = 0, type = "Others", block = "J"),

        // Floor 1 (first floor)
        Location(id = "Library", displayName = "Library", x = 3, y = 2, floor = 1, type = "poi", block = "J"),
        Location(id = "Library", displayName = "Library", x = 3, y = 3, floor = 1, type = "poi", block = "J" ),
        Location(id = "J101", displayName = "J101", x = 0, y = 0, floor = 1, type = "Class", block = "J"),
        Location(id = "J102", displayName = "J102", x = 0, y = 2, floor = 1, type = "Class", block = "J"),
        Location(id = "J103", displayName = "J103", x = 0, y = 3, floor = 1, type = "Class", block = "J"),
        Location(id = "J104", displayName = "J104", x = 3, y = 1, floor = 1, type = "Class", block = "J"),
        Location(id = "Cafeteria", displayName = "Cafeteria", x = 5, y = 4, floor = 1, type = "poi", block = "J"),
        Location(id = "Cafeteria", displayName = "Cafeteria", x = 6, y = 4, floor = 1, type = "poi", block = "J"),
        Location(id = "RoofView", displayName = "RoofView", x = 6, y = 0, floor = 1, type = "poi", block = "J"),
        Location(id = "RoofView", displayName = "RoofView", x = 6, y = 1, floor = 1, type = "poi", block = "J"),
        Location(id = "stairs-from-floor-0", displayName = "Stairs-from-floor0", x = 0, y = 1, floor = 1, type = "stairs", block = "J"),
        Location(id = "Lab-03", displayName = "Lab-03", x = 5 , y = 0, floor = 1, type = "Lab", block = "J"),
        Location(id = "Lift-01", displayName = "Lift-01", x = 4 , y = 6, floor = 1, type = "Others", block = "J"),
        Location(id = "Study place", displayName = "Study place", x = 1 , y = 6, floor = 1, type = "Others", block = "J"),
        Location(id = "Study place", displayName = "Study place", x = 2 , y = 6, floor = 1, type = "Others", block = "J"),
        Location(id = "Study place", displayName = "Study place", x = 3 , y = 6, floor = 1, type = "Others", block = "J")
    )

    fun locationsForFloor(floor: Int) =
        locations.filter { it.floor == floor }
}