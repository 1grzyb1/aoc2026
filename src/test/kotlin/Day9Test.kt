import kotlin.test.Test

class Day9Test  : AocTestBase(Day9()) {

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
}