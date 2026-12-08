import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Timeout

class Day7Test : AocTestBase(Day7()){

    @Test
    fun shouldSolvePart1() {
        test("test", "10185,13797", Part.PART1)
        showResult("input", Part.PART1)
    }

    @Test
    @Timeout(value = 5, threadMode = Timeout.ThreadMode.SEPARATE_THREAD)
    fun shouldSolveCycle() {
        test("cycle", "14,14", Part.PART2)
    }

    @Test
    fun shouldSolvePart2() {
        showResult("input", Part.PART2)
    }
}