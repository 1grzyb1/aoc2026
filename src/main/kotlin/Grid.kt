class Grid<T>(val grid: MutableList<MutableList<T>>) {

    val width: Int = grid[0].size
    val height: Int = grid.size

    companion object {
        fun <T> empty(): Grid<T> {
            return Grid(mutableListOf(mutableListOf()))
        }

        fun <T> empty(n: Int, empty: T): Grid<T> {
            return Grid(MutableList(n) { MutableList(n) { empty } })
        }
    }

    fun copy(): Grid<T> = Grid(grid.map { it.toMutableList() }.toMutableList())

    fun iterate(): Iterator<Cord> = iterator {
        for (y in 0 until height) {
            for (x in 0 until width) {
                yield(Cord(x, y))
            }
        }
    }

    fun find(item: T): List<Cord> {
        val results = mutableListOf<Cord>()
        for (y in 0 until height) {
            for (x in 0 until width) {
                if (at(x, y) == item) {
                    results.add(Cord(x, y))
                }
            }
        }
        return results
    }


    fun at(cord: Cord): T? {
        return at(cord.x, cord.y)
    }

    fun at(x: Int, y: Int): T? {
        if (x < 0 || y < 0 || x >= width || y >= height) {
            return null
        }
        return grid[y][x]
    }

    fun neighbours(c: Cord): Neighbours {
        return Neighbours(
            c,
            mapOf(
                Cord(c.x + 1, c.y) to at(c.x + 1, c.y),
                Cord(c.x - 1, c.y) to at(c.x - 1, c.y),
                Cord(c.x, c.y + 1) to at(c.x, c.y + 1),
                Cord(c.x, c.y - 1) to at(c.x, c.y - 1)
            ).filter { it.value != null })
    }

    fun set(x: Int, y: Int, t: T) {
        grid[y][x] = t
    }

    fun print() {
        for (y in 0 until height) {
            for (x in 0 until width) {
                print(at(x, y))
            }
            println()
        }
    }

    fun isAtEdge(c: Cord): Boolean {
        val (x, y) = c
        return x == 0 || y == 0 || x == width || y == height
    }

    fun edges(): List<Cord> {
        val result = mutableListOf<Cord>()
        for (y in 0 until height) {
            result.add(Cord(0, y))
            result.add(Cord(width, y))
        }
        for (x in 0 until width) {
            result.add(Cord(x, 0))
            result.add(Cord(x, height))
        }
        return result
    }

    fun middleOf(side: Day12.Side): Cord {
        return when (side) {
            Day12.Side.LEFT -> Cord(0, height/2)
            Day12.Side.RIGHT -> Cord(width - 1, height / 2)
            Day12.Side.TOP -> Cord(width/2, 0)
            Day12.Side.BOTTOM -> Cord(width / 2, height - 1)
        }
    }
}

data class Neighbours(val middle: Cord, val neighbours: Map<Cord, Any?>) {
    fun get(direction: Direction): Neighbour {
        val cord = cord(direction)
        return Neighbour(cord + middle, neighbours[cord + middle])
    }

    private fun cord(direction: Direction): Cord {
        val cord = when (direction) {
            Direction.UP -> Cord(0, -1)
            Direction.DOWN -> Cord(0, 1)
            Direction.LEFT -> Cord(-1, 0)
            Direction.RIGHT -> Cord(1, 0)
        }
        return cord
    }
}

enum class Direction {
    UP, DOWN, LEFT, RIGHT
}

data class Neighbour(val cord: Cord, val value: Any?)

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
