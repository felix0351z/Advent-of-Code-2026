import kotlin.math.min

data class Point(val x: Int, val y: Int) {
    override fun toString() = "$x;$y"
}

data class Vector(val x: Int, val y: Int) {
    operator fun plus(p: Point) = Point(x + p.x, y + p.y)
}

fun main() {
    // Create a two-2 array from the input
    val input = readInput("Day03")
        .map { line ->
            line
                .toCharArray()
                .map { if (it == '#') true else false }
                .toTypedArray()
        }
        .toTypedArray()

    fun part1(): Int {
        fun checkForGrid(topLeft: Point, distance: Int) : String? {
            val topRight = Point(topLeft.x + distance, topLeft.y)
            val bottomLeft = Point(topLeft.x, topLeft.y + distance)
            val bottomRight = Point(topLeft.x + distance, topLeft.y + distance)

            val isGrid = listOf(topRight, bottomLeft, bottomRight)
                .all { input[it.y][it.x] }

            if (isGrid) {
                // It is a grid
                return "$topLeft,$topRight,$bottomLeft,$bottomRight"
            }
            return null
        }

        // Grid storage
        val foundGrids = mutableSetOf<String>()

        for (y in input.indices) {
            for (x in input.indices) {

                val topLeft = Point(x, y)
                val isTree = input[topLeft.y][topLeft.x]

                if (isTree) {
                    val maxDistanceY = input.size - y
                    val maxDistanceX = input[y].size - x
                    val maxDistance = min(maxDistanceX, maxDistanceY)

                    for (i in 1 until maxDistance) {
                        val grid = checkForGrid(topLeft, i)
                        if (grid != null) {
                            foundGrids.add(grid)
                        }
                    }
                }
            }
        }

        return foundGrids.size
    }

    fun part2(): Int {
        fun checkForGrid(topLeft: Point, distanceX: Int, distanceY: Int) : String? {
            // Create two vectors for each transformation. The main lookup direction is from left to right.
            val leftToRight = Vector(x = distanceX, y = distanceY)
            val topToBottom = Vector(x = -distanceY, y= distanceX)

            val topRight = leftToRight + topLeft
            val bottomLeft = topToBottom + topLeft
            val bottomRight = topToBottom + topRight

            val isGrid = listOf(topRight, bottomLeft, bottomRight)
                .all {
                    try { input[it.y][it.x] }
                    catch (_: ArrayIndexOutOfBoundsException) { false }
                }

            if (isGrid) {
                // It is a grid
                return "$topLeft,$topRight,$bottomLeft,$bottomRight"
            }
            return null
        }

        // Grid storage
        val foundGrids = mutableSetOf<String>()

        for (y in input.indices) {
            for (x in input.indices) {
                val topLeft = Point(x, y)
                val isTree = input[topLeft.y][topLeft.x]

                if (isTree) {
                    val maxDistanceY = input.size - y
                    val maxDistanceX = input[y].size - x

                    for (ix in 1 until maxDistanceX) {
                        for (iy in 0 until maxDistanceY) {
                            val grid = checkForGrid(topLeft, ix, iy)
                            grid?.let { foundGrids.add(it) }
                        }
                    }
                }
            }
        }

        return foundGrids.size
    }

    part1().println()
    part2().println()
}