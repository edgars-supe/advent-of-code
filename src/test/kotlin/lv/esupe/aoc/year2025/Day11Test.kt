package lv.esupe.aoc.year2025

import lv.esupe.aoc.DayTest
import org.junit.jupiter.api.Test

class Day11Test : DayTest<Int, Long>() {
    override val puzzle = { Day11() }

    @Test
    fun day11_1() {
        testPartOneWithFile("_1", 5)
    }

    @Test
    fun day11_2() {
        testPartTwoWithFile("_2", 2, runPartOne = false)
    }
}
