package lv.esupe.aoc.year2026

import lv.esupe.aoc.DayTest
import org.junit.jupiter.api.Test

class Day7Test : DayTest<String, String>() {
    override val puzzle = { Day7() }

    @Test
    fun day7_1() {
        testPartOneWithFile("_1", "10185,13797")
    }
}