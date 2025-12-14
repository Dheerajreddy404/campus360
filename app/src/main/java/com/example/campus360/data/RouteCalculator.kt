package com.example.campus360.data

import com.example.campus360.model.Route
import kotlin.collections.ArrayDeque

class RouteCalculator {

    fun findRoute(
        grid: Array<IntArray>,
        start: Pair<Int, Int>?,
        end: Pair<Int, Int>?
    ): Route {

        if (start == null || end == null) return Route(emptyList())
        if (start == end) return Route(listOf(start))

        val rows = grid.size
        val cols = grid[0].size

        val visited = Array(rows) { BooleanArray(cols) }
        val parent = Array(rows) { Array<Pair<Int, Int>?>(cols) { null } }

        val q = ArrayDeque<Pair<Int, Int>>()
        q.add(start)
        visited[start.second][start.first] = true

        val directions = listOf(
            1 to 0, -1 to 0,
            0 to 1, 0 to -1
        )

        var found = false

        while (q.isNotEmpty()) {
            val current = q.removeFirst()
            if (current == end) {
                found = true
                break
            }

            for (d in directions) {
                val nx = current.first + d.first
                val ny = current.second + d.second

                if (nx in 0 until cols && ny in 0 until rows &&
                    !visited[ny][nx] && grid[ny][nx] == 0
                ) {
                    visited[ny][nx] = true
                    parent[ny][nx] = current
                    q.add(nx to ny)
                }
            }
        }

        if (!found) return Route(emptyList())

        val path = mutableListOf<Pair<Int, Int>>()
        var cur: Pair<Int, Int>? = end
        while (cur != null) {
            path.add(cur)
            cur = parent[cur.second][cur.first]
        }

        path.reverse()
        return Route(path)
    }
}