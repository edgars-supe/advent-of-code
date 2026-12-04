package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.solve

fun main() = solve { Day4() }

class Day4 : Puzzle<Int, Int>(2026, 4) {
    override val input = rawInput.map { it.toList() }

    override fun solvePartOne(): Int {
        return input.sumOf { barcode -> getInstructionCount(barcode) }
    }

    override fun solvePartTwo(): Int {
        return getInstructionCount(input.flatten())
    }

    private fun getInstructionCount(barcode: List<Char>): Int {
        return (1 .. barcode.size)
            .first { windowSize -> canCreateInstructions(barcode, windowSize) }
    }

    private fun canCreateInstructions(barcode: List<Char>, windowSize: Int): Boolean {
        val instructions = MutableList(size = windowSize) { '?' }
        barcode.forEachIndexed { idx, c ->
            val expected = instructions[idx % windowSize]
            when {
                expected == '?' && c != '?' -> instructions[idx % windowSize] = c
                c != expected && c != '?' -> return false
            }
        }
        return true
    }
}