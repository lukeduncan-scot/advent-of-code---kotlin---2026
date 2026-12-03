fun main() {
    fun part1(input: List<String>): Int {
        return input.map { it.toInt() }
            .groupBy { it }
            .entries.sortedByDescending { it.value.size }
            .take(3)
            .map { it.key }
            .reduce { acc, i -> acc * i }
    }

    // Or read a large test input from the `src/Day01_test.txt` file:
    val testInput = readInput("Day01_test")
    check(part1(testInput) == 186276)

    // Read the input from the `src/Day01.txt` file.
    val input = readInput("Day01")
    part1(input).println()
}
