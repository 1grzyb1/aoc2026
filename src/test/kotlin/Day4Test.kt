import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.Test
import kotlin.test.assertEquals

class Day4Test : AocTestBase(Day4()) {

    @ParameterizedTest
    @CsvSource(
        "'rgbrgbrgbr', 3",
        "'?rv', 2",
        "'o??v???y', 5",
        "'??bg?v??', 4",
        "'??b?????', 1",
        "'???', 1",
    )
    fun part1PartialCases(input: String, expected: Int) {
        assertEquals(expected, (day as Day4).findCost(input))
    }

    @Test
    fun part1Test() {
        val testInput = """
            rgbrgbrgbr
            ?rv
            o??v???y
            ??bg?v??
            ??b?????
            ??? 
        """.trimIndent()
        test("test", testInput, 16, Part.PART1)
        showResult(readFile("input"), Part.PART1)
    }

    @Test
    fun shouldSolvePart2() {
        test("input", readFile("testPart2"), 16, Part.PART2)
        showResult(readFile("input"), Part.PART2)
    }
}
