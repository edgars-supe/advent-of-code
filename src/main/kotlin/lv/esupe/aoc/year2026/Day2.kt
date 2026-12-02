package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.solve
import lv.esupe.aoc.utils.asInfiniteSequence
import lv.esupe.aoc.utils.modulo
import kotlin.math.abs
import kotlin.math.absoluteValue

fun main() = solve { Day2() }

class Day2 : Puzzle<Int, Int>(2026, 2) {
    override val input = rawInput
        .first()
        .map { c ->
            Waypoint.entries.first { wp -> wp.char == c }
        }

    override fun solvePartOne(): Int {
        val path = listOf(Waypoint.Red) + input
        return sumDistance(path)
    }

    override fun solvePartTwo(): Int {
        val path = mutableListOf(Waypoint.Red)
        val rem = input.toMutableList()
        while (rem.isNotEmpty()) {
            val newWp = rem.maxBy { wp -> path.last().distanceTo(wp) }
            rem -= newWp
            path += newWp
        }
        return sumDistance(path)
    }

    private fun sumDistance(path: List<Waypoint>): Int = path
        .zipWithNext()
        .sumOf { (a, b) -> a.distanceTo(b) }

    enum class Waypoint(val char: Char) {
        Red('r'),
        Orange('o'),
        Yellow('y'),
        Green('g'),
        Blue('b'),
        Violet('v'),;

        fun distanceTo(wp: Waypoint): Int {
            if (this == wp) return Waypoint.count

            return (wp.ordinal - this.ordinal) modulo Waypoint.count
        }

        companion object {
            val count = Waypoint.entries.count()
        }
    }
}
