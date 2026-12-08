class Day5 : AocBase(5) {
    override fun part1(input: String): String {
        val operations = input.split(" ").map { parseOperation(it) }
        val combinatations = generateCombinations(operations)
        val calculated = combinatations.map { calculate(it) }.toSet()
        return calculated.sum().toString()
    }

    fun calculatePreserving(operations: List<Operation>): Int{
        var result = 0
        for (operation in operations) {
            result = calcOperPreserving(operation, result)
        }
        return result

    }

    fun calculate(operations: List<Operation>): Int {
        var result = 0
        for (operation in operations) {
            result = calcOper(operation, result)
        }
        return result
    }

    private fun calcOperPreserving(operation: Operation, result: Int): Int {
        val calc = calcOper(operation, result)
        return if (calc > 9999) result else calc
    }
    private fun calcOper(operation: Operation, result: Int): Int {
        var result1 = result
        when (operation) {
            is Operation.Number -> result1 = (result1.toString() + operation.value.toString()).toInt()
            is Operation.Mult -> result1 *= operation.value
            is Operation.Div -> result1 /= operation.value
            is Operation.Replace -> result1 =
                result1.toString().replace(operation.from.toString(), operation.to.toString()).toInt()

            is Operation.Oct -> result1 = result1.toString(8).toInt(10)
            is Operation.Backspace -> result1 = result1.toString().dropLast(1).toIntOrNull() ?: 0
        }
        return result1
    }

    private fun generateCombinations(operations: List<Operation>): List<List<Operation>> {
        val combinations = mutableListOf<List<Operation>>()
        for (i in operations.indices) {
            combinations.add(listOf(operations[i]))
            for (y in operations.indices) {
                combinations.add(listOf(operations[i], operations[y]))
                for (z in operations.indices) {
                    combinations.add(listOf(operations[i], operations[y], operations[z]))
                }
            }
        }
        return combinations
    }


    override fun part2(input: String): String {
        val operations = input.split(" ").map { parseOperation(it) }
        var results = mutableListOf<Int>()
        press(operations[0], operations, results, 0)
        return results.sum().toString()
    }

    private fun press(operation: Operation, operations: List<Operation>, results: MutableList<Int>, result: Int) {
        if (results.contains(result)) return
        results.add(result)
        for (operation in operations) {
            press(operation, operations, results, calcOperPreserving(operation, result))
        }
    }


    fun parseOperation(content: String): Operation {
        val cleared = content.removePrefix("[").removeSuffix("]").lowercase()
        if (cleared == "oct") return Operation.Oct
        if (cleared == "bksp") return Operation.Backspace
        if (cleared.contains("->")) return Operation.Replace.from(cleared)
        if (cleared.contains("/")) return Operation.Div.from(cleared)
        if (cleared.contains("*")) return Operation.Mult.from(cleared)
        return Operation.Number(cleared.toInt())
    }
}

sealed interface Operation {
    data class Number(val value: Int) : Operation
    data class Mult(val value: Int) : Operation {
        companion object {
            fun from(content: String): Mult {
                return Mult(content.removePrefix("*").toInt())
            }
        }
    }

    data class Div(val value: Int) : Operation {
        companion object {
            fun from(content: String): Div {
                return Div(content.removePrefix("/").toInt())
            }
        }
    }

    data class Replace(val from: Int, val to: Int) : Operation {
        companion object {
            fun from(content: String): Replace {
                val parts = content.split("->")
                return Replace(parts[0].toInt(), parts[1].toInt())
            }
        }
    }

    object Oct : Operation
    object Backspace : Operation
}