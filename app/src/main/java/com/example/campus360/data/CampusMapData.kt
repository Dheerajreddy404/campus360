package com.example.campus360.data


object CampusMapData {

    // -------------------------------
    // FLOOR 0 (7 × 7)
    // -------------------------------
    private val floor0: Array<IntArray> = arrayOf(
        // Row 0
        intArrayOf(0, 0, 0, 0, 1, 1, 1),
        // Row 1
        intArrayOf(0, 0, 0, 0, 0, 0, 0),
        // Row 2
        intArrayOf(0, 0, 0, 0, 0, 0, 1),
        // Row 3
        intArrayOf(0, 0, 1, 0, 0, 0, 1),
        // Row 4
        intArrayOf(0, 0, 1, 1, 1, 0, 0),
        // Row 5
        intArrayOf(1, 0, 0, 0, 0, 0, 1),
        // Row 6
        intArrayOf(1, 0, 1, 0, 0, 1, 1)
    )

    // -------------------------------
    // FLOOR 1 (7 × 7)
    // -------------------------------
    private val floor1: Array<IntArray> = arrayOf(
        // Row 0
        intArrayOf(0, 0, 0, 0, 1, 1, 0),
        // Row 1
        intArrayOf(0, 0, 0, 0, 0, 0, 0),
        // Row 2
        intArrayOf(0, 0, 0, 0, 0, 0, 1),
        // Row 3
        intArrayOf(0, 0, 1, 0, 0, 0, 1),
        // Row 4
        intArrayOf(0, 0, 1, 1, 1, 0, 0),
        // Row 5
        intArrayOf(0, 0, 0, 0, 0, 1, 1),
        // Row 6
        intArrayOf(1, 0, 0, 0, 0, 1, 1)
    )

    fun getGridForFloor(floor: Int): Array<IntArray> {
        return if (floor == 1) floor1 else floor0
    }

    fun availableFloors() = listOf(0, 1)

}