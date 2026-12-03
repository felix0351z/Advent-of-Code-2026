
const val WAYPOINT_PATTERN = "roygbv"

fun main() {
    val text = readInput("Day02")[0]

    fun part1(input: String): Int {
        // Count from zero
        var counter = 0
        // Start at 'r'
        var currentIndex = 0

        for (char in input) {
            val idxInPattern = WAYPOINT_PATTERN.indexOf(char)

            if (currentIndex == idxInPattern) {
                // The next waypoint has the same color as the last
                // This means, we can go as many steps as colors exists.
                counter += WAYPOINT_PATTERN.length
            } else if (currentIndex < idxInPattern) {
                val steps =  idxInPattern - currentIndex
                counter += steps
            } else {
                val remaining = WAYPOINT_PATTERN.length - currentIndex
                val steps = remaining + idxInPattern
                counter += steps
            }

            // Update the current index
            currentIndex = idxInPattern
        }
        return counter
    }

    fun part2(input: String): Int {

        // 1. Create the map and count every color
        val map = mutableMapOf<Char, Int>()
        for (char in input) {
            if (map.containsKey(char)) map[char] = map[char]!! + 1
            else map[char] = 1
        }

        var currentColor = 'r'
        var newInput = ""

        for (i in 0 until map.size) {
            // Add the current color
            val count = map[currentColor] ?: 0
            if (count > 0) {
                newInput += currentColor.toString().repeat(count)
            }
            map.remove(currentColor)
            if (map.isEmpty()) break


            // Search for the next color with the longest distance
            var counter = WAYPOINT_PATTERN.length
            var nextChar: Char
            do {
                counter -= 1
                val currentIdx = WAYPOINT_PATTERN.indexOf(currentColor)
                var newIdx = currentIdx + counter
                if (newIdx >= WAYPOINT_PATTERN.length) newIdx -= WAYPOINT_PATTERN.length
                nextChar = WAYPOINT_PATTERN[newIdx]

            } while (!map.containsKey(nextChar))
            currentColor = nextChar

        }
        return part1(newInput)
    }

    part1(text).println()
    part2(text).println()
}