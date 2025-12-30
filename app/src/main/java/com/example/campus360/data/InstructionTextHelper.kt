package com.example.campus360.data

import com.example.campus360.model.Location

object InstructionTextHelper {

    fun buildInstructions(
        from: Location?,
        to: Location?
    ): List<String> {

        if (from == null || to == null) {
            return listOf("Invalid start or destination.")
        }

        return if (from.floor == to.floor) {
            listOf(
                "You are currently at ${from.displayName} on Floor ${from.floor}.",
                "Follow the highlighted path.",
                "You have reached ${to.displayName}."
            )
        } else {
            listOf(
                "You are currently at ${from.displayName} on Floor ${from.floor}.",
                "Follow the path to the stairs.",
                if (to.floor > from.floor)
                    "Take the stairs up to Floor ${to.floor}."
                else
                    "Take the stairs down to Floor ${to.floor}.",
                "Continue navigation on Floor ${to.floor} to reach ${to.displayName}."
            )
        }
    }
}