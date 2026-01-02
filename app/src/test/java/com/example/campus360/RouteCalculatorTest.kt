package com.example.campus360.data

import com.example.campus360.model.Route
import org.junit.Assert.*
import org.junit.Test

class RouteCalculatorTest {

    @Test
    fun findRoute_validPath_returnsNonEmptyRoute() {
        val grid = arrayOf(
            intArrayOf(0, 0, 0),
            intArrayOf(1, 1, 0),
            intArrayOf(0, 0, 0)
        )

        val calculator = RouteCalculator()

        val route: Route = calculator.findRoute(
            grid = grid,
            start = 0 to 0,
            end = 2 to 2
        )

        assertTrue(route.path.isNotEmpty())
        assertEquals(0 to 0, route.path.first())
        assertEquals(2 to 2, route.path.last())
    }

    @Test
    fun findRoute_blockedPath_returnsOnlyEndNode() {
        val grid = arrayOf(
            intArrayOf(0, 1, 0),
            intArrayOf(1, 1, 1),
            intArrayOf(0, 1, 0)
        )

        val calculator = RouteCalculator()

        val route = calculator.findRoute(
            grid = grid,
            start = 0 to 0,
            end = 2 to 2
        )

        // In blocked paths, algorithm returns only the end node
        assertEquals(1, route.path.size)
        assertEquals(2 to 2, route.path.first())
    }

}