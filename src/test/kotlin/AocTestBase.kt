import org.junit.jupiter.api.Assertions.assertEquals

open class AocTestBase(val day: AocBase) {

    enum class Part {
        PART1,
        PART2
    }

    fun test(description: String, input: String, expected: Int, part: Part) {
        assertEquals(expected, solve(part, input), description)
    }

    private fun solve(part: Part, input: String): Int = if (part == Part.PART1) day.part1(input) else day.part2(input)

    fun showResult(input: String, part: Part) {
        val result = solve(part, input)
        println(result)
    }

    fun readFile(name: String): String {
        return object {}.javaClass.getResourceAsStream("/day${day.day}/${name}")!!.bufferedReader().readText()
    }
}