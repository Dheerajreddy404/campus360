package com.example.campus360.data

import com.example.campus360.model.Location
import org.junit.Assert.*
import org.junit.Test

class InstructionTextHelperTest {

    @Test
    fun differentFloors_shouldSuggestStairs() {
        val from = Location(
            id = "J001",
            displayName = "J001",
            x = 0,
            y = 0,
            floor = 0,
            type = "class",
            block = "J"
        )

        val to = Location(
            id = "Library",
            displayName = "Library",
            x = 3,
            y = 2,
            floor = 1,
            type = "poi",
            block = "J"
        )

        val instructions = InstructionTextHelper.buildInstructions(
            from = from,
            to = to
        )

        assertTrue(instructions.any { it.contains("stairs", ignoreCase = true) })
        assertTrue(instructions.any { it.contains("Floor 1") })
    }

    @Test
    fun sameFloor_shouldGiveSimpleNavigationMessages() {
        val from = Location(
            id = "Lab-01",
            displayName = "Lab-01",
            x = 1,
            y = 1,
            floor = 0,
            type = "lab",
            block = "J"
        )

        val to = Location(
            id = "J004",
            displayName = "J004",
            x = 3,
            y = 3,
            floor = 0,
            type = "class",
            block = "J"
        )

        val instructions = InstructionTextHelper.buildInstructions(
            from = from,
            to = to
        )

        assertEquals(3, instructions.size)
        assertTrue(instructions.first().contains("currently"))
        assertTrue(instructions.last().contains("reached"))
    }

    @Test
    fun nullLocations_shouldReturnInvalidMessage() {
        val instructions = InstructionTextHelper.buildInstructions(
            from = null,
            to = null
        )

        assertEquals(1, instructions.size)
        assertTrue(instructions[0].contains("Invalid"))
    }
}
