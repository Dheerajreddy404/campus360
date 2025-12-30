package com.example.campus360.data

import com.example.campus360.model.Route
import java.util.ArrayDeque

class RouteCalculator {

    data class Node(val x: Int, val y: Int)

    fun findRoute(
        grid: Array<IntArray>,
        start: Pair<Int, Int>?,
        end: Pair<Int, Int>?,
        blockedCells: Set<Pair<Int, Int>> = emptySet()
    ): Route {

        if (start == null || end == null) return Route(emptyList())

        val (sx, sy) = start
        val (ex, ey) = end

        val rows = grid.size
        val cols = grid[0].size

        if (
            sx !in 0 until cols || sy !in 0 until rows ||
            ex !in 0 until cols || ey !in 0 until rows
        ) return Route(emptyList())

        if (grid[sy][sx] != 0 || grid[ey][ex] != 0)
            return Route(emptyList())

        val visited = Array(rows) { BooleanArray(cols) }
        val parent = Array(rows) { Array<Pair<Int, Int>?>(cols) { null } }
        val queue = ArrayDeque<Node>()

        queue.add(Node(sx, sy))
        visited[sy][sx] = true

        val directions = listOf(
            1 to 0, -1 to 0, 0 to 1, 0 to -1
        )

        while (queue.isNotEmpty()) {
            val node = queue.removeFirst()
            if (node.x == ex && node.y == ey) break

            for ((dx, dy) in directions) {
                val nx = node.x + dx
                val ny = node.y + dy
                val cell = nx to ny

                if (
                    nx in 0 until cols &&
                    ny in 0 until rows &&
                    !visited[ny][nx] &&
                    grid[ny][nx] == 0 &&
                    (cell !in blockedCells || cell == end)
                ) {
                    visited[ny][nx] = true
                    parent[ny][nx] = node.x to node.y
                    queue.add(Node(nx, ny))
                }
            }
        }

        val path = mutableListOf<Pair<Int, Int>>()
        var cur: Pair<Int, Int>? = end
        while (cur != null) {
            path.add(cur)
            cur = parent[cur.second][cur.first]
        }

        return Route(path.reversed())
    }
}