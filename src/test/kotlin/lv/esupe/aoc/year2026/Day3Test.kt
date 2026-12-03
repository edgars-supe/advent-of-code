package lv.esupe.aoc.year2026

import lv.esupe.aoc.DayTest
import org.junit.jupiter.api.Test

class Day3Test : DayTest<Int, Int>() {
    override val puzzle = { Day3() }

    @Test
    fun day3_1_1() {
        testPartOne(
            listOf(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"
            ),
            1
        )
        testPartOne(
            listOf(
                ".#..#",
                ".....",
                ".....",
                ".#..#",
                "....."
            ),
            1
        )
        testPartOne(
            listOf(
                ".....",
                ".....",
                ".##..",
                ".##..",
                "....."
            ),
            1
        )
        testPartOne(
            listOf(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#"
            ),
            1
        )
    }

    @Test
    fun day3_1_2() {
        testPartOne(
            listOf(
                "#..#",
                ".##.",
                ".##.",
                "#..#"
            ),
            2
        )
        testPartOne(
            listOf(
                "#...#",
                ".....",
                "..#.#",
                ".....",
                "#.#.#"
            ),
            2
        )
        testPartOne(
            listOf(
                "#...#..",
                ".......",
                "..#...#",
                ".......",
                "#...#..",
                ".......",
                "..#...#"
            ),
            2
        )
        testPartOne(
            listOf(
                ".##..",
                ".##.#",
                ".....",
                "#.##.",
                "..##."
            ),
            2
        )
    }

    @Test
    fun day3_1_5() {
        testPartOne(
            listOf(
                "#.#.#",
                ".....",
                "#.#.#",
                ".....",
                "#.#.#"
            ),
            5
        )
    }

    @Test
    fun day3_1_30() {
        testPartOne(
            listOf(
                "#####",
                "#####",
                "#####",
                "#####",
                "#####"
            ),
            30
        )
    }

    @Test
    fun day3_2_1() {
        testPartTwo(
            listOf(
                "#...#",
                ".....",
                ".....",
                ".....",
                "#...#"
            ),
            1
        )
        testPartTwo(
            listOf(
                ".#...",
                "....#",
                ".....",
                "#....",
                "...#."
            ),
            1
        )
        testPartTwo(
            listOf(
                "..#..",
                ".....",
                "#...#",
                ".....",
                "..#.."
            ),
            1
        )
        testPartTwo(
            listOf(
                "....#..",
                ".......",
                "#......",
                ".......",
                "......#",
                ".......",
                "..#...."
            ),
            1
        )
    }

    @Test
    fun day3_2_5() {
        testPartTwo(
            listOf(
                "#.###",
                ".##.#",
                "##.##",
                ".#.#.",
                ".##.#"
            ),
            5
        )
    }

    @Test
    fun day3_2_6() {
        testPartTwo(
            listOf(
                "#..#..#",
                ".......",
                ".......",
                "#..#..#",
                ".......",
                ".......",
                "#..#..#"
            ),
            6
        )
        testPartTwo(
            listOf(
                "..#....",
                "....#..",
                ".#....#",
                "...#...",
                "#....#.",
                "..#....",
                "....#.."
            ),
            6
        )
    }

    @Test
    fun day3_2_196() {
        testPartTwo(
            listOf(
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######",
                "#######"
            ),
            196
        )
    }
}
