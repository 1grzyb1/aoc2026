import com.microsoft.z3.Context
import com.microsoft.z3.RatNum
import kotlin.use

class Day7 : AocBase(7) {

    override fun part1(input: String): String {
        return search(input, "SHOVEL")
    }

    private fun search(input: String, searchItem: String): String {
        val instructions = readLines(input).map { parseInstruction(it) }.toMutableList()
        var result: Cord

        Context().use { ctx ->
            val solver = ctx.mkSolver()
            fun r(n: String) = ctx.mkRealConst(n)


            for (i in instructions) {
                when (i) {
                    is Instruction.At -> {
                        solver.add(ctx.mkEq(r("${i.place}0"), ctx.mkReal(i.value.x)))
                        solver.add(ctx.mkEq(r("${i.place}1"), ctx.mkReal(i.value.y)))
                    }

                    is Instruction.Between -> {
                        solver.add(ctx.mkEq(ctx.mkMul(ctx.mkReal(2), r("${i.place}0")), ctx.mkAdd(r("${i.from}0"), r("${i.to}0"))))
                        solver.add(ctx.mkEq(ctx.mkMul(ctx.mkReal(2), r("${i.place}1")), ctx.mkAdd(r("${i.from}1"), r("${i.to}1"))))
                    }

                    is Instruction.From -> {
                        solver.add(ctx.mkEq(r("${i.place}0"), ctx.mkAdd(r("${i.from}0"), ctx.mkReal(i.value.x))))
                        solver.add(ctx.mkEq(r("${i.place}1"), ctx.mkAdd(r("${i.from}1"), ctx.mkReal(i.value.y))))
                    }

                    is Instruction.ReversedBetween -> {}
                }
            }

            solver.check()
            val model = solver.model!!
            val x = (model.eval(r("${searchItem}0"), false) as RatNum).let { it.numerator.int / it.denominator.int }
            val y = (model.eval(r("${searchItem}1"), false) as RatNum).let { it.numerator.int / it.denominator.int }
            result = Cord(x, y)
        }

        return "${result.x},${result.y}"
    }

    fun parseInstruction(it: String): Instruction {
        val split = it.split(" is ")
        val place = split[0]
        val value = split[1]
        return when {
            value.startsWith("at") -> {
                val withoutPrefix = value.removePrefix("at ").split(",")
                Instruction.At(place, Cord(withoutPrefix[0].toInt(), withoutPrefix[1].toInt()))
            }

            value.contains("from") -> {
                val withoutPrefix = value.split(" from ")
                val cords = withoutPrefix[0].split(",")
                Instruction.From(place, withoutPrefix[1], Cord(cords[0].toInt(), cords[1].toInt()))
            }

            value.startsWith("between") -> {
                val places = value.removePrefix("between ").split(" and ")
                Instruction.Between(place, places[0], places[1])
            }

            else -> throw IllegalArgumentException("Unknown instruction: $it")
        }
    }

    override fun part2(input: String): String {
        return search(input, "X")
    }
}

data class Cord(val x: Int, val y: Int) {
    operator fun plus(c: Cord): Cord {
        return Cord(x + c.x, y + c.y)
    }

    fun reverse(): Cord {
        return Cord(-x, -y)
    }

    operator fun minus(b: Cord): Cord {
        return Cord(x - b.x, y - b.y)
    }
}

sealed class Instruction(open val place: String) {

    open fun reverse(): List<Instruction> {
        return emptyList()
    }

    data class At(override val place: String, val value: Cord) : Instruction(place)
    data class From(override val place: String, val from: String, val value: Cord) : Instruction(place) {
        override fun reverse(): List<Instruction> {
            return listOf(From(from, place, value.reverse()))
        }
    }

    data class Between(override val place: String, val from: String, val to: String) : Instruction(place) {
        override fun reverse(): List<Instruction> {
            return listOf(ReversedBetween(from, place, to), ReversedBetween(to, place, from))
        }
    }

    data class ReversedBetween(override val place: String, val a: String, val b: String) : Instruction(place)
}