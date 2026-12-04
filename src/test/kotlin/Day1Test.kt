import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class Day1Test : AocTestBase(Day1()) {

    @ParameterizedTest
    @CsvSource("test, 186276, sample")
    fun shouldSolvePart1(input: String, expected: Int, description: String) {
        test(description, input, expected, Part.PART1)
        showResult(input, Part.PART1)
    }

    @ParameterizedTest
    @CsvSource("test, 193050, sample")
    fun shouldSolvePart2(input: String, expected: Int, description: String) {
        test(description, input, expected, Part.PART2)
        showResult(input, Part.PART2)
    }
}