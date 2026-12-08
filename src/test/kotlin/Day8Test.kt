import org.junit.jupiter.api.Test

class Day8Test : AocTestBase(Day8()) {

    @Test
    fun shouldSolvePart1() {
        test("test", "dceacbed", Part.PART1)
        showResult("input", Part.PART1)
    }

    @Test
    fun shouldSolvePart2() {
        test("test", "edebcaac", Part.PART2)
        showResult("input", Part.PART2)
    }
}