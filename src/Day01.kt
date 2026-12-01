fun main() {
    val input = readInput("Day01")

    // Create a map with the id as key and their occurrence count as value
    val map = mutableMapOf<String, Int>()
    for (id in input) {
        if (map.containsKey(id)) map[id] = map[id]!! + 1
        else map[id] = 1
    }

    val sortedIds = map.toList()
        .sortedBy { it.second } // Sort by occurrence
        .reversed() // Most common as first value


    // Part One
    sortedIds
        .subList(0, 3)
        .map { it.first.toInt() }
        .reduce { a, b -> a * b }
        .println()

    // Part Two
    val len = sortedIds.size
    sortedIds
        .subList(len - 3, len)
        .map { it.first.toInt() }
        .reduce { a, b -> a * b }
        .println()
}
