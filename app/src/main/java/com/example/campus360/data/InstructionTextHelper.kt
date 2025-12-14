package com.example.campus360.data

import com.example.campus360.model.Location
import com.example.campus360.model.Route

object InstructionTextHelper {

    fun buildInstructions(
        from: Location?,
        to: Location?,
        currentFloor: Int,
        route: Route
    ): List<String> {

        if (from == null || to == null) {
            return listOf("Invalid start or destination.")
        }

        //  Different floor case
        if (from.floor != to.floor) {
            return listOf(
                "You are currently on Floor ${from.floor}.",
                "${to.displayName} is located on Floor ${to.floor}.",
                "Please take the stairs or lift to Floor ${to.floor}."
            )
        }

        //  Same floor but no path
        if (route.path.isEmpty()) {
            return listOf("No route found on this floor.")
        }

        //  Normal navigation case
        return listOf(
            "Start from ${from.displayName}.",
            "Follow the highlighted path on the map.",
            "Total steps: ${route.path.size}.",
            "You have reached ${to.displayName}."
        )
    }
}