package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.solve

fun main() = solve { Day5() }

class Day5 : Puzzle<Int, Int>(2026, 5) {
    override val input = rawInput
        .first()
        .split(" ")
        .map { s ->
            val s = s.substring(1, s.lastIndex)
            when {
                s == "bksp" -> Button.Backspace
                s == "oct" -> Button.Octal
                s[0] == '/' -> Button.Divide(s.substring(1).toInt())
                s[0] == '*' -> Button.Multiply(s.substring(1).toInt())
                s.contains("->") -> Button.Replace(s.substringBefore("->").toInt(), s.substringAfter("->").toInt())
                else -> Button.Append(s.toInt())
            }
        }

    override fun solvePartOne(): Int {
        return buildCombinations(input, maxButtons = 3)
            .map { combination ->
                combination.fold(0) { number, button -> button.onPress(number) }
            }
            .toSet()
            .sum()
    }

    private fun buildCombinations(buttons: List<Button>, maxButtons: Int): List<List<Button>> {
        if (maxButtons == 1) {
            return buttons
                .filter { it is Button.Append || it is Button.Replace }
                .map { listOf(it) }
        }

        return buildCombinations(buttons, maxButtons - 1)
            .let { combinations ->
                combinations + combinations.flatMap { combination ->
                    buttons.map { combination + it }
                }
            }
    }

    override fun solvePartTwo(): Int {
        val memoization = mutableMapOf<Pair<Int, Button>, Int>()
        val queue = input.filter { it is Button.Append || it is Button.Replace && it.find == 0 }
            .map { 0 to it }
            .toMutableList()
        while (queue.isNotEmpty()) {
            val pair = queue.removeFirst()
            val [number, button] = pair
            if (pair in memoization) continue

            var result = button.onPress(number)
            if (result >= 10000) {
                result = number
            }
            memoization[pair] = result
            input.forEach { b -> queue.add(result to b) }
        }
        return memoization.values.toSet().sum()
    }

    sealed class Button {
        abstract fun onPress(number: Int): Int

        class Append(val n: Int) : Button() {
            override fun onPress(number: Int): Int = number * 10 + n
        }

        class Multiply(val n: Int) : Button() {
            override fun onPress(number: Int): Int = number * n
        }

        class Divide(val n: Int) : Button() {
            override fun onPress(number: Int) = number / n
        }

        class Replace(val find: Int, val replace: Int) : Button() {
            override fun onPress(number: Int) =
                number.toString().replace(find.digitToChar(), replace.digitToChar()).toInt()
        }

        data object Octal : Button() {
            override fun onPress(number: Int) = number.toString(radix = 8).toInt()
        }

        data object Backspace : Button() {
            override fun onPress(number: Int) = number / 10
        }
    }
}