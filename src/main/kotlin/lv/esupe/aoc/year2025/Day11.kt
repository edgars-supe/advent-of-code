package lv.esupe.aoc.year2025

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.solve
import lv.esupe.aoc.utils.Paths
import lv.esupe.aoc.utils.memoize

fun main() = solve { Day11() }

class Day11 : Puzzle<Int, Long>(2025, 11) {
    override val input = rawInput.associate { line ->
        val (start, e) = line.split(":")
        val ends = e.trim().split(" ")
        start to ends
    }

    private val traverse = memoize(::_traverse)

    override fun solvePartOne(): Int {
        return Paths.findAllPaths("you", "out") { s -> input[s].orEmpty() }
            .count()
    }

    override fun solvePartTwo(): Long {
        return traverse("svr", false, false)
    }

    private fun _traverse(node: String, hasDac: Boolean, hasFft: Boolean): Long {
        return if (node == "out" && (hasDac && hasFft)) {
            1L
        } else {
            input[node]
                .orEmpty()
                .sumOf { n -> traverse(n, hasDac || node == "dac", hasFft || node == "fft") }
        }
    }
}
