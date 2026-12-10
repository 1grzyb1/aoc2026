import kotlin.test.Test

class Day9Test : AocTestBase(Day9()) {

    @Test
    fun shouldSolvePart1() {
        test("test", 290521, Part.PART1)
        showResult("input", Part.PART1)
    }

    @Test
    fun shouldSolvePart1Larger() {
        test("larger", 1853455, Part.PART1)
    }

    @Test
    fun shouldSolvePart1Tiny() {
        test("tiny", 50104, Part.PART1)
    }

    @Test
    fun shouldSolvePart2() {
//        test("test", 662985, Part.PART2)
        showResult("input", Part.PART2)
    }

    @Test
    fun shouldSolvePart2Larger() {
        test("larger", 2663193, Part.PART2)
    }
}