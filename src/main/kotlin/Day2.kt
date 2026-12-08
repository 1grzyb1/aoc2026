class Day2 : AocBase(2) {

    val pattern: String = "roygbv"

    override fun part1(program: String): String {
        var result = 0
        var currPosition = 0
        for (char in program) {
            val nextPosition = pattern.indexOf(char)

            if (nextPosition <= currPosition) {
                result += pattern.length - (currPosition - nextPosition)
            } else {
                result += nextPosition - currPosition
            }

            currPosition = nextPosition
        }
        return result.toString()
    }

    override fun part2(program: String): String {
        val results = mutableListOf<Int>()
        for (firstChar in pattern) {
            val order = getCharOrder(firstChar)
            var newProgram = ""
            for (char in order) {
                newProgram += char.toString().repeat(program.count { it == char })
            }
            results.add(part1(newProgram).toInt())
        }
        return results.max().toString()
    }

    private fun getCharOrder(firstChar: Char): String {
        var order = "$firstChar"
        var i = pattern.indexOf(firstChar) - 1
        while (i >= 0) {
            order += pattern[i]
            i -= 1
        }
        i = pattern.length - 1
        while (i > pattern.indexOf(firstChar)) {
            order += pattern[i]
            i -= 1
        }
        return order
    }

}