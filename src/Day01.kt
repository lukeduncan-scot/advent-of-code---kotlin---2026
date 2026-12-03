import kotlin.text.toInt

private fun countIds(input: List<Int>): List<Map.Entry<Int, List<Int>>> {
    return input.groupBy { it }
        .entries.sortedByDescending { it.value.size }
}

fun main() {
    fun part1(input: List<String>): Int {
        return countIds(input = input.map { it.toInt() })
            .take(3)
            .map { it.key }
            .reduce { acc, i -> acc * i }
    }

    fun part2(input: List<String>): Int {
        return countIds(input = input.map { it.toInt() })
            .takeLast(3)
            .map { it.key }
            .reduce { acc, i -> acc * i }
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
    part2(input).println()
}
