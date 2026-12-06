package lv.esupe.aoc.year2026

import lv.esupe.aoc.Puzzle
import lv.esupe.aoc.model.Point
import lv.esupe.aoc.solve
import lv.esupe.aoc.utils.Paths
import lv.esupe.aoc.utils.Paths.findPath

fun main() = solve(benchmark = true) { Day6() }

class Day6 : Puzzle<Int, Int>(2026, 6) {
    override val input = rawInput.associate { line ->
        val id = line.substringBefore('-').toInt()
        val ls = line.substringAfter('-').split(',').map(String::toInt).toSet()
        id to ls
    }
    private val lightMap = createLights()
    private val lights = lightMap.values

    override fun solvePartOne(): Int {
        fun findPath(start: Light, target: Light): Paths.TargetResult<Light> {
            return findPath(start, target, { it }, { it.connectedTo }) ?: error("No path found")
        }

        // find the 4 corners
        val [a, b, c, d] = lights.filter { it.connectedTo.size == 2 }

        // find the diagonal
        val toB = findPath(start = a, target = b)
        val toC = findPath(start = a, target = c)
        val toD = findPath(start = a, target = d)
        val longestPath = maxOf(toB, toC, toD, Comparator { p, q -> p.steps - q.steps })
        val diagonal = longestPath.path.last()

        // find parallel edges
        val [x, y] = listOf(b, c, d).filterNot { it == diagonal }
        val aToX = when (x) {
            b -> toB
            c -> toC
            d -> toD
            else -> error("Unreachable")
        }
        val yToDiagonal = findPath(y, diagonal)

        // find the middles of the parallel edges
        val aToXMiddle = aToX.path[aToX.steps / 2]
        val yToDiagonalMiddle = yToDiagonal.path[yToDiagonal.steps / 2]

        // find the path between the middles
        val middlePath = findPath(aToXMiddle, yToDiagonalMiddle)

        // find the middle of the path between the middles
        return middlePath.path[middlePath.steps / 2].id
    }

    override fun solvePartTwo(): Int {
        val l1 = Point(47, 30)
        val l2 = Point(29, 59)
        val l3 = Point(56, 35)
        return 0
    }

    private fun createLights(): Map<Int, Light> {
        val map = mutableMapOf<Int, Light>()
        input.forEach { [lightId, connections] ->
            val light = map.getOrPut(lightId) { Light(lightId) }
            connections.forEach { connectionId ->
                val connection = map.getOrPut(connectionId) { Light(connectionId) }
                light.connectLight(connection)
            }
        }
        return map
    }

    class Light(val id: Int) {
        private val _connectedTo: MutableSet<Light> = mutableSetOf()
        val connectedTo: Set<Light> = _connectedTo

        fun connectLight(other: Light) {
            other._connectedTo += this
            this._connectedTo += other
        }

        override fun equals(other: Any?): Boolean = other is Light && other.id == id

        override fun hashCode(): Int = id.hashCode()

        override fun toString(): String = "$id"
    }
}