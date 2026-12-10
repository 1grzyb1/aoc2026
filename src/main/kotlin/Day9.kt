class Day9 : AocBase(9) {

    override fun part1(input: String): String {
        val grid = prepareBaseGrid(input)
        grid.print()
        val cost: Long = calculateCost(grid)
        return "$cost"
    }

    override fun part2(input: String): String {
        val grid = prepareBaseGrid(input)
        grid.print()
        val possibilities = findPossibilities(grid)
        val filledGrid = fillGrid(grid, possibilities, Cord(0, 0))
        filledGrid!!.print()
        val cost: Long = calculateCost(filledGrid)
        return "$cost"
    }

    private fun findPossibilities(grid: Grid<Char>): MutableMap<Cord, List<Char>> {
        val possibilities = mutableMapOf<Cord, List<Char>>()
        for (c in grid.iterate()) {
            val value = grid.at(c.x, c.y)
            if (value != '.') continue
            val matching = matchingShapes(grid, c)
            possibilities[c] = matching
        }
        return possibilities
    }

    private fun fillGrid(
        grid: Grid<Char>,
        possibilities: MutableMap<Cord, List<Char>>,
        c: Cord,
        cPrev: Cord? = null
    ): Grid<Char>? {
        var prev: Cord? = cPrev
        var current: Cord = c
        while (grid.at(current) != '.') {
            val next = next(prev, current, grid.at(current), grid)!!.first
            prev = current
            current = next
        }
        val matching = possibilities[current] ?: return null
        for (m in matching) {
            val gridCopy = grid.copy()
            gridCopy.set(current.x, current.y, m)
            val filledGrid = fillGrid(gridCopy)
            if (isSingleLoop(filledGrid)) return filledGrid
            if (anyClosedLoop(filledGrid)) continue
            val newPossibilities = findPossibilities(gridCopy)
            if (anyEmpty(newPossibilities, filledGrid)) continue
            next(prev, current, m, filledGrid) ?: return null
            val min = possibilities.minBy { it.value.size }.key
            val nextGrid = fillGrid(filledGrid, newPossibilities, min, current)
            if (nextGrid != null) return nextGrid
        }
        return null
    }

    private fun anyClosedLoop(grid: Grid<Char>): Boolean {
        val gridCopy = grid.copy()
        val visited = HashSet<Cord>()
        for (cord in grid.iterate()) {
            if (visited.contains(cord)) continue
            val isClosedLoop = isClosedLoop(gridCopy, cord)
            visited.addAll(isClosedLoop.second)
            if (isClosedLoop.first) return true
        }
        return false
    }

    private fun isClosedLoop(filledGrid: Grid<Char>, startCord: Cord): Pair<Boolean, List<Cord>> {
        val visited = mutableListOf<Cord>()
        var cord = startCord
        visited.add(cord)
        var current = filledGrid.at(cord)
        var prev: Cord? = null
        filledGrid.set(cord.x, cord.y, '#')
        var next = next(prev, cord, current, filledGrid)
        while (next != null) {
            prev = cord
            current = next.second
            cord = next.first
            filledGrid.set(cord.x, cord.y, '#')
            next = next(prev, cord, current, filledGrid)
            visited.add(cord)
            if (next?.first == startCord) return Pair(true, visited)
        }
        return Pair(false, visited)
    }

    private fun anyEmpty(
        newPossibilities: MutableMap<Cord, List<Char>>,
        filledGrid: Grid<Char>
    ): Boolean {
        if (newPossibilities.isEmpty()) return true
        for (c in filledGrid.iterate()) {
            val value = filledGrid.at(c)
            if (value != '.') continue
            if (newPossibilities[c] == null || newPossibilities[c]?.isEmpty() == true) return true
        }
        return false
    }

    private fun isSingleLoop(filledGrid: Grid<Char>): Boolean {
        val gridCopy = filledGrid.copy()
        var cord = Cord(0, 0)
        var current = filledGrid.at(cord)
        var prev: Cord? = null
        gridCopy.set(0, 0, '#')
        var next = next(prev, cord, current, gridCopy)
        while (next != null) {
            prev = cord
            current = next.second
            cord = next.first
            gridCopy.set(cord.x, cord.y, '#')
            next = next(prev, cord, current, gridCopy)
        }
        for (cord in gridCopy.iterate()) {
            if (gridCopy.at(cord) != '#') return false
        }
        return true
    }

    private fun next(prev: Cord?, cCord: Cord, current: Char?, grid: Grid<Char>): Pair<Cord, Char?>? {
        val vectors = when (current) {
            '|' -> listOf(Cord(0, 1), Cord(0, -1))
            '-' -> listOf(Cord(-1, 0), Cord(1, 0))
            'F' -> listOf(Cord(0, 1), Cord(1, 0))
            '7' -> listOf(Cord(0, 1), Cord(-1, 0))
            'L' -> listOf(Cord(0, -1), Cord(1, 0))
            'J' -> listOf(Cord(0, -1), Cord(-1, 0))
            else -> listOf()
        }
        return vectors.map { it + cCord }
            .firstOrNull { it != prev && grid.at(it) != null }
            ?.let { it to grid.at(it) }
    }

    private fun calculateCost(grid: Grid<Char>): Long {
        var cost: Long = 0
        for ((x, y) in grid.iterate()) {
            val value = grid.at(x, y)
            val charCost = getCharCost(value)
            cost += charCost * (1 + y + x * 1000)
        }
        return cost
    }

    private fun prepareBaseGrid(input: String): Grid<Char> {
        val grid = gridFromFile<Char>(9, input)
        return fillGrid(grid)
    }

    private fun fillGrid(grid: Grid<Char>): Grid<Char> {
        var replaced: Boolean
        do {
            replaced = false
            for (c in grid.iterate()) {
                val value = grid.at(c.x, c.y)
                if (value != '.') continue
                val matching = matchingShapes(grid, c)

                if (matching.size == 1) {
                    grid.set(c.x, c.y, matching.first())
                    replaced = true
                }
            }
        } while (replaced)
        return grid
    }

    private fun matchingShapes(grid: Grid<Char>, c: Cord): MutableList<Char> {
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
        return matching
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
        val notMatching =
            listOf(Direction.UP, Direction.DOWN, Direction.LEFT, Direction.RIGHT).filter { !cocnectable.contains(it) }
        for (direction in notMatching) {
            val neighbour = neighbours.get(direction)
            if (neighbour.value != null && matchDirection(direction, neighbour.value as Char)) return false
        }
        for (direction in cocnectable) {
            val neighbour = neighbours.get(direction)
            if (neighbour.value == null || (neighbour.value != '.' && !matchDirection(
                    direction,
                    neighbour.value as Char
                ))
            ) return false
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
