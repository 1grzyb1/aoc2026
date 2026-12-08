import org.junit.jupiter.api.Test
import kotlin.test.assertEquals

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

    @Test
    fun shouldFindAt1() {
        assertEquals('a', Day8().findAt("abcde", 1L))
    }

    @Test
    fun shouldFindAt5() {
        assertEquals('a', Day8().findAt("abcde", 5L))
    }

    @Test
    fun shouldFindAt6() {
        assertEquals('c', Day8().findAt("abcde", 6L))
    }
}