package com.example.campus360.data

import com.example.campus360.model.Location

object StairHelper {

    data class StairPair(
        val from: Location,
        val to: Location
    )

    fun findStairPair(
        locations: List<Location>,
        floorA: Int,
        floorB: Int
    ): StairPair? {

        val stairsA = locations.filter {
            it.type.equals("stairs", true) && it.floor == floorA
        }

        val stairsB = locations.filter {
            it.type.equals("stairs", true) && it.floor == floorB
        }

        if (stairsA.isEmpty() || stairsB.isEmpty()) return null

        // choose nearest matching stair by x/y proximity
        val from = stairsA.first()
        val to = stairsB.minByOrNull {
            kotlin.math.abs(it.x - from.x) + kotlin.math.abs(it.y - from.y)
        } ?: return null

        return StairPair(from = from, to = to)
    }
}