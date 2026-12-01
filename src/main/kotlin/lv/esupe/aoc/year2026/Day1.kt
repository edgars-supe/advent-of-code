package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.solve
import lv.esupe.aoc.utils.product

fun main() = solve { Day1() }

class Day1 : Puzzle<Int, Int>(2026, 1) {
    override val input = rawInput.map { it.toInt() }
    private val grouped = input.groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .map { it.key }

    override fun solvePartOne(): Int {
        return grouped
            .take(3)
            .product()
    }

    override fun solvePartTwo(): Int {
        return grouped
            .takeLast(3)
            .product()
    }
}
