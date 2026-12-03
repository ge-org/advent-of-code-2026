fun main() {

    fun part1(input: List<String>): Int = input
        .groupingBy { it }
        .eachCount()
        .entries
        .sortedByDescending { it.value }
        .take(3)
        .map { it.key.toInt() }.reduce(Int::times)

    fun part2(input: List<String>): Int {
        TODO()
    }

    val testInput = readLines("Day01_test")
    part1(testInput).check(186276)
//    part2(testInput).check(42)

    val input = readLines("Day01")
    part1(input).println().check(206750750)
//    part2(input).println().check(42)
}
