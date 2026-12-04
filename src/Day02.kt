val lookupOrder = listOf('r', 'o', 'y', 'g', 'b', 'v')

fun main() {
    fun part1(input: List<String>): Int {
        val waypoints: List<Char> = input[0].map { it }

        var routeIndex = 0
        var distance = 0
        var orderIndex = 0
        var consumed = 0

        while (routeIndex < waypoints.size) {
            val currentWaypoint: Char = waypoints[routeIndex]

            if (lookupOrder[orderIndex] == currentWaypoint) {
                consumed += 6
            }

            while (lookupOrder[orderIndex] != currentWaypoint) {
                consumed++
                orderIndex++
                if (orderIndex == 6) {
                    orderIndex = 0
                }
            }

            routeIndex++
        }

        distance += consumed
        return distance
    }

    fun part2(input: List<String>): Int {
        return input.size
    }

    // Or read a large test input from the `src/Day02_test.txt` file:
    val testInput = readInput("Day02_test")
    check(part1(testInput) == 16)
    check(part1(listOf("roygbv")) == 11)
    check(part1(listOf("vbgyor")) == 30)
    check(part1(listOf("vvvvvv")) == 35)

    // Read the input from the `src/Day02.txt` file.
    val input = readInput("Day02")
    part1(input).println()
}
