package lv.esupe.aoc.year2026

import lv.esupe.aoc.DayTest
import org.junit.jupiter.api.Test

class Day8Test : DayTest<String, String>() {
    override val puzzle = { Day8() }

    @Test
    fun day8_1() {
        runTest("_1", "dceacbed", "edebcaac")
    }
}