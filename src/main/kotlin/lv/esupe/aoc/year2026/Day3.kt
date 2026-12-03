package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.model.Grid
import lv.esupe.aoc.model.Point
import lv.esupe.aoc.solve
import lv.esupe.aoc.utils.forAllPairs

fun main() = solve { Day3() }

class Day3 : Puzzle<Int, Int>(2026, 3) {
    override val input = Grid.from(rawInput)

    override fun solvePartOne(): Int {
        var sum = 0
        input.forEach { (point, _) -> sum += countSquares(point) }
        return sum
    }

    override fun solvePartTwo(): Int {
        return countRotatedSquares()
    }

    private fun countSquares(topLeft: Point): Int {
        var d = 1
        var count = 0
        while (d + topLeft.x <= input.maxX && d + topLeft.y <= input.maxY) {
            val topRight = input[Point(topLeft.x + d, topLeft.y)]
            val bottomLeft = input[Point(topLeft.x, topLeft.y + d)]
            val bottomRight = input[Point(topLeft.x + d, topLeft.y + d)]
            if (topRight != null && bottomLeft != null && bottomRight != null)
                count++
            d++
        }
        return count
    }

    private fun countRotatedSquares(): Int {
        val squares = mutableSetOf<Set<Point>>()
        input.keys.toList().forAllPairs { a, b ->
            val vector = a.vector(b)
            val vectorPerpendicular = Point(-vector.y, vector.x)
            val c = a + vectorPerpendicular
            val d = b + vectorPerpendicular
            if (input[a] != null && input[b] != null && input[c] != null && input[d] != null) {
                squares += setOf(a, b, c, d)
            }
        }
        return squares.count()
    }
}
