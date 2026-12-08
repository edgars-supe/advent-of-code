package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.solve

fun main() = solve { Day8() }

class Day8 : Puzzle<String, String>(2026, 8) {
    override val input = rawInput
    private val seed = input[0].split(' ').last()
    private val start = input[1].split(' ').last().toInt()
    private val length = input[2].split(' ').last().toInt()

    override fun solvePartOne(): String {
        var password = seed
        var n = 1
        while (password.length <= start + length) {
            password = generatePassword(password, n++)
        }
        return password.substring(start - 1, start - 1 + length)
    }

    override fun solvePartTwo(): String {
        return ""
    }

    private fun generatePassword(password: String, n: Int): String {
        val add = password.substring(n - 1, (n - 1) + n).reversed()
        return password + add
    }

    companion object {
        const val PART_TWO = 100_000_000_000_000L
    }
}