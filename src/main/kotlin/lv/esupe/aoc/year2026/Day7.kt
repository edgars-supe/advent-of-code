package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.model.Point
import lv.esupe.aoc.solve

fun main() = solve { Day7() }

class Day7 : Puzzle<String, String>(2026, 7) {
    override val input = rawInput
        .map { line ->
            val words = line.split(' ')
            val location = words[0]
            val instruction = when (words[2]) {
                "at" -> {
                    val [x, y] = words[3].split(',').map(String::toInt)
                    Instruction.Absolute(location, Point(x, y))
                }

                "between" -> {
                    Instruction.Between(location, words[3], words[5])
                }

                else -> {
                    val [x, y] = words[2].split(',').map(String::toInt)
                    val to = words[4]
                    Instruction.Relative(location, to, Point(x, y))
                }
            }
            Location(location, instruction)
        }
        .associateBy { it.name }

    override fun solvePartOne(): String {
        val shovel = getCoordinates("SHOVEL")
        return "${shovel.x},${shovel.y}"
    }

    override fun solvePartTwo(): String {
        return ""
    }

    private fun getCoordinates(name: String): Point {
        val location = input[name] ?: error("Invalid location $name")
        if (location.position != null) return location.position!!
        val position = when (location.instruction) {
            is Instruction.Absolute -> location.instruction.coordinates
            is Instruction.Between -> {
                val a = getCoordinates(location.instruction.a)
                val b = getCoordinates(location.instruction.b)
                (val x, val y) = a.vector(b)
                a.move(x / 2, y / 2)
            }
            is Instruction.Relative -> getCoordinates(location.instruction.to) + location.instruction.vector
        }
        location.position = position
        return position
    }

    class Location(val name: String, val instruction: Instruction) {
        var position: Point? = null
    }

    sealed class Instruction {
        abstract val location: String

        data class Absolute(override val location: String, val coordinates: Point) : Instruction()

        data class Relative(override val location: String, val to: String, val vector: Point) : Instruction()

        data class Between(override val location: String, val a: String, val b: String) : Instruction()
    }
}