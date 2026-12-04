package lv.esupe.aoc.year2026

import lv.esupe.aoc.DayTest
import org.junit.jupiter.api.Test

class Day4Test : DayTest<Int, Int>() {
    override val puzzle = { Day4() }

    @Test
    fun day4_1() {
        testPartOneWithFile("_1", 16)
    }

    @Test
    fun day4_2() {
        testPartTwoWithFile("_2", 16, runPartOne = false)
    }

    @Test
    fun day4_3() {
        testPartOneWithFile("_3", expectedResult = 729)
    }
}