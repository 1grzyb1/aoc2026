import kotlin.math.abs

class Day10 : AocBase(10) {

    override fun part1(input: String): String {
        val fileContent = readFile(input)
        val mazes = createMazes(fileContent)
        val coststs = mazes.map { calculateCost(it) }.map { it.toLong() }
        return coststs.mult().toString()
    }

    override fun part2(input: String): String {
        val fileContent = readFile(input)
        val mazes = createMazes(fileContent)
        val coststs = mazes.map { aStarCost(it) }
        return coststs.mult().toString()
    }

    fun aStarCost(maze: Grid<Char>): Long {
        val atPositions = maze.find('@')
        val openPositions = mutableListOf(AtLocations(atPositions, 0, f(maze, 0, atPositions)))
        val closed = mutableSetOf<AtLocations>()
        val sPositions = maze.find('S')

        while (openPositions.isNotEmpty()) {
            val current = openPositions.minByOrNull { it.f }!!
            if (current.positions.sortedBy { it.x }.sortedBy { it.y } == sPositions.sortedBy { it.x }
                    .sortedBy { it.y }){
                println("found")
                return current.steps.toLong()
            }

            openPositions.remove(current)
            closed.add(current)

            for (move in listOf('U', 'D', 'L', 'R')) {
                val newPositions = executePath(maze, current.positions, move)
                if (newPositions == current.positions) continue
                if (closed.map { it.positions }.contains(newPositions)) continue
                val existing = openPositions.find { it.positions == newPositions }
                if (existing == null || current.steps + 1 < existing.steps) {
                    openPositions.remove(existing)
                    openPositions.add(
                        AtLocations(
                            newPositions,
                            current.steps + 1,
                            f(maze, current.steps + 1, newPositions)
                        )
                    )
                }
            }

        }
        return 0
    }

    data class AtLocations(val positions: List<Cord>, val steps: Int, val f: Int)

    private fun f(maze: Grid<Char>, steps: Int, atPositions: List<Cord>): Int {
        val g = steps
        val h = h(maze, atPositions)
        return g + h
    }

    private fun h(maze: Grid<Char>, atPositions: List<Cord>): Int {
        return atPositions.maxOf { findSafe(maze, it)!! }
    }

    fun executePath(maze: Grid<Char>, positions: List<Cord>, move: Char): List<Cord> {
        val sPositions = maze.find('S')
        return when (move) {
            'U' -> moveAt(positions, Cord(0, -1), maze, sPositions)
            'D' -> moveAt(positions, Cord(0, 1), maze, sPositions)
            'L' -> moveAt(positions, Cord(-1, 0), maze, sPositions)
            'R' -> moveAt(positions, Cord(1, 0), maze, sPositions)
            else -> positions
        }
    }

    private fun moveAt(startingPoints: List<Cord>, cord: Cord, maze: Grid<Char>, sPositions: List<Cord>): List<Cord> {
        val newPositions = mutableListOf<Cord>()
        for (point in startingPoints) {
            val next = point + cord
            if (maze.at(next).let { it != null && it != '#' }) {
                newPositions.add(next)
            } else newPositions.add(point)
        }
        return newPositions
    }

    fun calculateCost(grid: Grid<Char>): Int {
        val startingPoints = grid.find('@')
        val safeDistances = startingPoints.map { findSafe(grid, it) }
        return safeDistances.filterNotNull().sum()
    }

    val safeDistances = mutableMapOf<Pair<Grid<Char>, Cord>, Int>()

    fun findSafe(grid: Grid<Char>, start: Cord): Int? {
        if (safeDistances.containsKey(Pair(grid, start))) return safeDistances[Pair(grid, start)]
        val dist = mutableMapOf(start to 0)
        val queue = ArrayDeque(listOf(start))
        while (queue.isNotEmpty()) {
            val c = queue.removeFirst()
            if (grid.at(c) == 'S') {
                safeDistances[Pair(grid, start)] = dist[c]!!
                return dist[c]
            }
            for (d in listOf(Cord(1, 0), Cord(-1, 0), Cord(0, 1), Cord(0, -1))) {
                val next = c + d
                if (grid.at(next).let { it != null && it != '#' } && next !in dist) {
                    dist[next] = dist[c]!! + 1
                    queue.addLast(next)
                }
            }
        }
        return null
    }

    private fun createMazes(fileContent: String): List<Grid<Char>> {
        var lines = mutableListOf<MutableList<Char>>()
        val mazes = mutableListOf<Grid<Char>>()
        for (line in fileContent.lines()) {
            if (line.isBlank()) {
                mazes.add(Grid(lines))
                lines = mutableListOf()
                continue
            }
            lines.add(line.toCharArray().toMutableList())
        }
        mazes.add(Grid(lines))
        return mazes
    }
}