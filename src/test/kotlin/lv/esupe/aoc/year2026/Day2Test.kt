package lv.esupe.aoc.year2026

import lv.esupe.aoc.DayTest
import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test

class Day2Test : DayTest<Int, Int>() {
    override val puzzle = { Day2() }

    @Test
    fun day2_1() {
        testPartOne("roygbv", 11)
    }

    @Test
    fun day2_2() {
        testPartOne("vbgyor", 30)
    }

    @Test
    fun day2_3() {
        testPartOne("vvvvvv", 35)
    }


    @Test
    fun day2_4() {
        testPartTwo("rybryb", 32)
    }

    @Test
    fun day2_5() {
        testPartTwo("vrvbvg", 33)
    }

    @Test
    fun day2_6() {
        testPartTwo("groovyyoyo", 55)
    }

    @Test
    fun day2_7() {
        testPartTwo("roygbvroygbvroygbv", 103)
    }

    @Test
    fun day2_Waypoint_distanceTo() {
        assertEquals(1, Day2.Waypoint.Red.distanceTo(Day2.Waypoint.Orange))
        assertEquals(4, Day2.Waypoint.Orange.distanceTo(Day2.Waypoint.Violet))
        assertEquals(6, Day2.Waypoint.Red.distanceTo(Day2.Waypoint.Red))
        assertEquals(1, Day2.Waypoint.Violet.distanceTo(Day2.Waypoint.Red))
        assertEquals(2, Day2.Waypoint.Blue.distanceTo(Day2.Waypoint.Red))
    }
}
