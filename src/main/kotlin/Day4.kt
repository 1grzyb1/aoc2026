import kotlin.math.acos

class Day4 : AocBase(4) {

    override fun part1(input: String): String {
        return input.split("\n").sumOf { findCost(it) }.toString()
    }

    fun findCost(input: String): Int {
        for (i in 1 until input.length) {
            if (canMatchPattern(input, input.slice(0 until i))) {
                return i
            }
        }
        return input.length
    }

    private fun canMatchPattern(input: String, pattern: String): Boolean {
        val replaces = replaceQuestionMarks(pattern, input)
        val extended = replaces.repeat((input.length / pattern.length) + 1).slice(input.indices)
        for ((i, element) in input.withIndex()) {
            if (element != '?' && extended[i] != element) {
                return false
            }
        }
        return true
    }

    private fun replaceQuestionMarks(pattern: String, input: String): String {
        val allignedPattern = pattern.toCharArray()
        for (i in input.indices step pattern.length) {
            val inputPart = input.subSequence(i until minOf(input.length, i + pattern.length ))
            for (x in allignedPattern.indices) {
                if (x >= inputPart.length) break
                if (allignedPattern[x] == '?' && inputPart[x] != '?') {
                    allignedPattern[x] = inputPart[x]
                }
            }
        }
        return String(allignedPattern)
    }

    override fun part2(input: String): String {
        return findCost(input.split("\n").joinToString("")).toString()
    }

}