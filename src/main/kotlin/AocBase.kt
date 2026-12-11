open class AocBase(val day: Int) {

    open fun part1(input: String): String {
        return ""
    }

    open fun part2(input: String): String {
        return ""
    }

    fun readFile(file: String): String {
        return object {}.javaClass.getResourceAsStream("/day${day}/${file}")!!.bufferedReader().readText()
    }

    fun readLines(file: String): List<String> {
        return object {}.javaClass.getResourceAsStream("/day${day}/${file}")!!.bufferedReader().readAllLines()
    }

    fun <T> gridFromFile(day: Int, file: String): Grid<Char> {
        val lines = readLines(file)
        val rows = mutableListOf<MutableList<Char>>()
        lines.forEach { rows.add(it.toMutableList()) }
        return Grid<Char>(rows)
    }

    companion object {

        fun Iterable<Int>.mult(): Int {
            var sum: Int = 1
            for (element in this) {
                sum *= element
            }
            return sum
        }

        fun Iterable<Long>.mult(): Long {
            var result = 1L
            for (element in this) {
                result *= element
            }
            return result
        }
    }

}