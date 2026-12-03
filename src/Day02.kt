fun main() {

    fun part1(input: String): Int {
        val distances = mapOf(
            'r' to mapOf(
                'r' to 6,
                'o' to 1,
                'y' to 2,
                'g' to 3,
                'b' to 4,
                'v' to 5,
            ),
            'o' to mapOf(
                'r' to 5,
                'o' to 6,
                'y' to 1,
                'g' to 2,
                'b' to 3,
                'v' to 4,
            ),
            'y' to mapOf(
                'r' to 4,
                'o' to 5,
                'y' to 6,
                'g' to 1,
                'b' to 2,
                'v' to 3,
            ),
            'g' to mapOf(
                'r' to 3,
                'o' to 4,
                'y' to 5,
                'g' to 6,
                'b' to 1,
                'v' to 2,
            ),
            'b' to mapOf(
                'r' to 2,
                'o' to 3,
                'y' to 4,
                'g' to 5,
                'b' to 6,
                'v' to 1,
            ),
            'v' to mapOf(
                'r' to 1,
                'o' to 2,
                'y' to 3,
                'g' to 4,
                'b' to 5,
                'v' to 6,
            ),
        )
        return input
            .toList()
            .fold('r' to 0) { (lastPosition, totalDistance), currentPosition ->
                val travelledDistance = distances[lastPosition]!![currentPosition]!!
                currentPosition to (totalDistance + travelledDistance)
            }.second
    }

    fun part2(input: List<String>): Int {
        TODO()
    }

    val testInput1 = readFile("Day02_test1")
    val testInput2 = readFile("Day02_test2")
    val testInput3 = readFile("Day02_test3")
    part1(testInput1).check(11)
    part1(testInput2).check(30)
    part1(testInput3).check(35)
//    part2(testInput).check(42)

    val input = readFile("Day02")
    part1(input).println().check(3400)
//    part2(input).println().check(42)
}
