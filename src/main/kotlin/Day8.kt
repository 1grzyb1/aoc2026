class Day8 : AocBase(8) {

    override fun part1(input: String): String {
        val input = Input.from(readLines(input))
        return solve(input)
    }

    private fun solve(input: Input): String {
        val extended = extendInput(input)
        return extended.substring(input.pStart.toInt() - 1, input.pStart.toInt() + input.pLength - 1)
    }

    override fun part2(input: String): String {
        val input = Input.from(readLines(input))
        return solve(Input(input.seed, input.pStart + 100000000000000, input.pLength))
    }

    private fun extendInput(input: Input): String {
        var res = input.seed
        var i = 0
        while (res.length < input.pLength + input.pStart) {
//            println(res.length)
            val toAdd = res.substring(i, 2 * i + 1).reversed()
            println(toAdd)
            res += toAdd
            i++
        }
        return res
    }
}

data class Input(val seed: String, val pStart: Long, val pLength: Int) {
    companion object {
        fun from(input: List<String>): Input {
            fun afterColon(s: String) = s.substringAfter(": ")
            val seed = afterColon(input[0])
            val pStart = afterColon(input[1]).toLong()
            val pLength = afterColon(input[2]).toInt()
            return Input(seed, pStart, pLength)
        }
    }
}