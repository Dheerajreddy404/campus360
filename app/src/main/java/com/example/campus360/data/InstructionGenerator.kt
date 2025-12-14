package com.example.campus360.data

class InstructionGenerator {

    fun generate(path: List<Pair<Int, Int>>): List<String> {
        if (path.size < 2) return emptyList()

        val instructions = mutableListOf<String>()

        var prevDx = 0
        var prevDy = 0
        var count = 0

        for (i in 1 until path.size) {
            val (x1, y1) = path[i - 1]
            val (x2, y2) = path[i]

            val dx = x2 - x1
            val dy = y2 - y1

            if (dx == prevDx && dy == prevDy) {
                count++
            } else {
                if (count > 0) {
                    instructions.add(format(prevDx, prevDy, count))
                }
                prevDx = dx
                prevDy = dy
                count = 1
            }
        }

        instructions.add(format(prevDx, prevDy, count))
        return instructions
    }

    private fun format(dx: Int, dy: Int, steps: Int): String {
        val dir = when {
            dx > 0 -> "right"
            dx < 0 -> "left"
            dy > 0 -> "down"
            else -> "up"
        }
        return "Go $dir for $steps steps"
    }
}