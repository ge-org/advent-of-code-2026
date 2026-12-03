fun main() {

    fun part1(input: List<String>): Int {
        TODO()
    }

    fun part2(input: List<String>): Int {
        TODO()
    }

    val testInput1 = readLines("Day02_test1")
    val testInput2 = readLines("Day02_test2")
    val testInput3 = readLines("Day02_test3")
    part1(testInput1).check(11)
    part1(testInput2).check(30)
    part1(testInput3).check(35)
//    part2(testInput).check(42)

    val input = readLines("Day02")
    part1(input).println().check(42)
//    part2(input).println().check(42)
}
