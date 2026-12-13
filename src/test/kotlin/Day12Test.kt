import org.junit.jupiter.api.Test

class Day12Test : AocTestBase(Day12()) {
    private val d = Day12()

    @Test
    fun shouldSolvePart1() {
        test("test", 19472200, Part.PART1)
        showResult("input", Part.PART1)
    }
}
