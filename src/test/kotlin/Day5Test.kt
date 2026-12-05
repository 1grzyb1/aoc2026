import kotlin.test.Test

class Day5Test : AocTestBase(Day5()) {

    val testInput = "[9] [*9] [/2] [1->9] [oct] [bksp]"
    val input = "[6] [oct] [*5] [0->3] [1->9] [*9] [bksp] [/2] [9]"

    @Test
    fun part1Test() {
        test("test", testInput, 4268, Part.PART1)
        showResult(input, Part.PART1)
    }

    @Test
    fun shouldSolvePart2() {
        test("test", testInput, 35332647, Part.PART2)
        showResult(input, Part.PART2)
    }
}
