import org.junit.jupiter.api.Test

class Day10Test : AocTestBase(Day10()) {

    @Test
    fun shouldSolvePart1() {
        test("test", 48384, Part.PART1)
        showResult("input", Part.PART1)
    }

    @Test
    fun shouldSolvePart2() {
        test("test", 11424, Part.PART2)
        println("git")
        showResult("input", Part.PART2)
    }
}