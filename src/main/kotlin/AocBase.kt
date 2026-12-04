open class AocBase(val day: Int) {

    open fun part1(input: String): Int {
        return 0
    }

    open fun part2(input: String): Int {
        return 0
    }

    fun readLines(file: String): List<String> {
        return object {}.javaClass.getResourceAsStream("/day${day}/${file}")!!.bufferedReader().readAllLines()
    }

    fun <T> gridFromFile(day: Int, file: String): Grid<Char> {
        val lines = readLines(file)
        val rows = mutableListOf<List<Char>>()
        lines.forEach { rows.add(it.toList()) }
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
    }

}