fun List<CharArray>.flipAxes(): Array<CharArray> {
    val output = Array(this[0].size) { CharArray(this.size) }

    this.forEachIndexed { outIdx, chunk ->
        chunk.forEachIndexed { inIdx, c ->
            output[inIdx][outIdx] = c
        }

    }

    return output
}

fun Array<CharArray>.isValid(): Boolean {
    for (code in this) {
        val colors = code
            .distinct()
            .filterNot { (it == '\u0000')  }
        val valid = ((colors.size == 2 && colors.contains('?') || colors.size == 1))

        if (!valid) return false
    }
    return true
}

fun main() {

    val input = readInput("Day04")


    fun part1(barcodes: List<String>): Int {
        var totalCosts = 0

        for (barcode in barcodes) {
            var chunkSize = 0
            do {
                chunkSize += 1
                val chunks = barcode
                    .chunked(chunkSize)
                    .map { it.toCharArray() }

                val isValid = chunks.flipAxes().isValid()
            } while (!isValid)

            totalCosts += chunkSize
        }

        return totalCosts
    }

    fun part2(barcodes: List<String>): Int {
        val barcode = barcodes.joinToString(separator = "")
        return part1(listOf(barcode))
    }



    part1(input).println()
    part2(input).println()
}