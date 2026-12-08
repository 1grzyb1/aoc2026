import kotlin.math.ceil
import kotlin.math.sqrt

class Day8 : AocBase(8) {

    override fun part1(input: String): String {
        val input = Input.from(readLines(input))
        return solve(input)
    }

    private fun solve(input: Input): String {
        return (input.pStart - 1 until input.pStart + input.pLength - 1).map { findAt(input.seed, it) }.joinToString("")
    }

    fun findAt(seed: String, at: Long): Char {
        var nextAt: Long = at
        do {
            val step = ceil((-1 + sqrt((1 + 8 * (nextAt - seed.length + 1)).toDouble())) / 2)
            val stepEnd = seed.length + step * (step + 1) / 2 - 1

            val searching = stepEnd.toLong() - nextAt
            nextAt = (step + searching - 1).toLong()
        } while (nextAt >= seed.length)
        return seed[(nextAt).toInt()]
    }

    override fun part2(input: String): String {
        val input = Input.from(readLines(input))
        return solve(Input(input.seed, input.pStart + 100000000000000, input.pLength))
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