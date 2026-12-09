class Day9 : AocBase(9) {

    override fun part1(input: String): String {
        val grid = gridFromFile<Char>(9, input)
        var replaced = false
        do {
            replaced = false
            for (c in grid.iterate()) {
                val value = grid.at(c.x, c.y)
                if (value != '.') continue
                val neighbours = grid.neighbours(c)
                val matching = mutableListOf<Char>()

                if (matchShape(listOf(Direction.DOWN, Direction.RIGHT), neighbours)) {
                    matching.add('F')
                }

                if (matchShape(listOf(Direction.DOWN, Direction.LEFT), neighbours)) {
                    matching.add('7')
                }

                if (matchShape(listOf(Direction.UP, Direction.RIGHT), neighbours)) {
                    matching.add('L')
                }

                if (matchShape(listOf(Direction.UP, Direction.LEFT), neighbours)) {
                    matching.add('J')
                }

                if (matchShape(listOf(Direction.UP, Direction.DOWN), neighbours)) {
                    matching.add('|')
                }

                if (matchShape(listOf(Direction.LEFT, Direction.RIGHT), neighbours)) {
                    matching.add('-')
                }

                if (matching.size == 1) {
                    grid.set(c.x, c.y, matching.first())
                    replaced = true
                }
            }
        } while (replaced)
        grid.print()
        var cost: Long = 0
        for ((x, y) in grid.iterate()) {
            val value = grid.at(x, y)
            val charCost = getCharCost(value)
            cost += charCost * (1 + y + x * 1000)
        }
        return "$cost"
    }

    private fun getCharCost(value: Char?): Int {
        return when (value) {
            '|' -> 2
            '-' -> 3
            'F' -> 5
            '7' -> 7
            'L' -> 11
            'J' -> 13
            else -> 0
        }
    }

    private fun matchShape(cocnectable: List<Direction>, neighbours: Neighbours): Boolean {
        val notMatching = listOf(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT).filter { !cocnectable.contains(it) }
        for (direction in notMatching) {
            val neighbour = neighbours.get(direction)
            if (neighbour.value != null && matchDirection(direction, neighbour.value as Char)) return false
        }
        for (direction in cocnectable) {
            val neighbour = neighbours.get(direction)
            if (neighbour.value == null || ( neighbour.value != '.' && !matchDirection(direction, neighbour.value as Char ))) return false
        }
        return true
    }

    fun matchDirection(direction: Direction, char: Char): Boolean {
        return when (direction) {
            Direction.UP -> listOf('F', '7', '|').contains(char)
            Direction.DOWN -> listOf('L', 'J', '|').contains(char)
            Direction.LEFT -> listOf('F', 'L', '-').contains(char)
            Direction.RIGHT -> listOf('7', 'J', '-').contains(char)
        }
    }
}
