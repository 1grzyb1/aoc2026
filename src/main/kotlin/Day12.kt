import java.util.PriorityQueue

class Day12 : AocBase(12) {
    override fun part1(input: String): String {
        val rooms = readRooms(input)
        var expandedRooms = rooms.map { expandRoom(it.value, rooms) }

        for (i in 0 until 8) {
            val roomsConnections = mutableMapOf<String, Connections>()
            for (room in expandedRooms) {
                val connections = findConnections(room.grid)
                roomsConnections[room.name] = connections
            }

            val newExpanded = mutableListOf<ExpandedRoom>()
            for (room in expandedRooms) {
                val grid = room.baseRoom
                val expanded = Grid.empty(grid.width, Connections(listOf()))
                room.baseRoom.iterate().forEach { cord ->
                    val v = grid.at(cord)
                    val connections = roomsConnections[v.toString()]!!
                    expanded.set(cord.x, cord.y, connections)
                }
                newExpanded.add(ExpandedRoom(room.name, expanded, room.baseRoom))
            }

            expandedRooms = newExpanded
        }

        return dijkstra(Side.LEFT, Side.RIGHT, expandedRooms.first { it.name == "T" }.grid)!!.length.toString()
    }

    data class ExpandedRoom(val name: String, val grid: Grid<Connections>, val baseRoom: Grid<Char>)

    fun findConnections(grid: Grid<Connections>): Connections {
        val edges = listOf(Side.TOP, Side.RIGHT, Side.BOTTOM, Side.LEFT)
        val paths = mutableListOf<Path>()
        for (i in edges.indices) for (j in i + 1 until edges.size) {
            val path = dijkstra(edges[i], edges[j], grid)
            if (path != null) paths.add(path)
        }
        return Connections(paths)
    }

    internal fun dijkstra(from: Side, to: Side, grid: Grid<Connections>): Path? {
        val distances = mutableMapOf<DijsktraItem, Long>().withDefault { Long.MAX_VALUE }

        val start = grid.middleOf(from)
        val priorityQueue = PriorityQueue<Pair<DijsktraItem, Long>>(compareBy { it.second }).apply {
            add(
                DijsktraItem(
                    start,
                    from
                ) to 0
            )
        }

        distances[DijsktraItem(start, from)] = 0L

        while (priorityQueue.isNotEmpty()) {
            val (node, currentDist) = priorityQueue.poll()
            val connected = getConnected(node, grid)
            connected.forEach { (adjacent, weight) ->
                val totalDist = currentDist + weight
                if (totalDist < distances.getValue(adjacent)) {
                    distances[adjacent] = totalDist
                    priorityQueue.add(adjacent to totalDist)
                }
            }
        }
        val dist = distances[DijsktraItem(grid.middleOf(to), to)] ?: return null
        return Path(listOf(from, to), dist)
    }

    private fun getConnected(node: DijsktraItem, grid: Grid<Connections>): List<Pair<DijsktraItem, Long>> {
        val result = mutableListOf<Pair<DijsktraItem, Long>>()
        grid.at(node.cord)!!.paths
            .filter { node.from in it.sides && it.sides.contains(node.from) }
            .forEach { p -> result.add(DijsktraItem(node.cord, p.sides.first { it != node.from }) to p.length) }
        val n = getNeighbour(node.from, node.cord)
        if (grid.at(n) != null) result.add(DijsktraItem(n, node.from.reverse()) to 1)
        return result
    }

    fun getNeighbour(pathTo: Side, c: Cord): Cord {
        return when (pathTo) {
            Side.LEFT -> Cord(c.x - 1, c.y)
            Side.RIGHT -> Cord(c.x + 1, c.y)
            Side.TOP -> Cord(c.x, c.y - 1)
            Side.BOTTOM -> Cord(c.x, c.y + 1)
        }
    }

    data class DijsktraItem(val cord: Cord, val from: Side)

    fun expandRoom(
        room: BaseRoom,
        rooms: Map<String, BaseRoom>
    ): ExpandedRoom {
        val grid = room.recursive
        val expanded = Grid.empty(grid.width, Connections(listOf()))
        room.recursive.iterate().forEach { cord ->
            val v = grid.at(cord)
            val mundanePaths = rooms[v.toString()]!!.mundanePaths
            expanded.set(cord.x, cord.y, Connections(mundanePaths))
        }
        return ExpandedRoom(room.name, expanded, room.recursive)
    }

    fun readRooms(input: String): Map<String, BaseRoom> {
        return readFile(input).split("\n\n\n").map { readRoom(it) }.groupBy { it.name }.mapValues { it.value.first() }
    }

    private fun readRoom(input: String): BaseRoom {
        val split = input.split("\n")
        val name = split[0][6]
        val h = (split.size - 3) / 2
        val recursive = split.subList(2, 2 + h)
        val mundane = split.subList(3 + h, split.size)
        val mundaneGrid =
            Grid(mundane.map { it.toCharArray().toMutableList() }.toMutableList())

        return BaseRoom(
            name.toString(),
            Grid(recursive.map { it.toCharArray().toMutableList() }.toMutableList()),
            mundaneGrid, mundanePaths(mundaneGrid)
        )
    }


    data class BaseRoom(
        val name: String,
        val recursive: Grid<Char>,
        val mundane: Grid<Char>,
        val mundanePaths: List<Path>
    )

    fun mundanePaths(mundane: Grid<Char>): List<Path> {
        val doors = listOf(
            Cord(0, mundane.height / 2),
            Cord(mundane.width / 2, 0),
            Cord(mundane.width - 1, mundane.height / 2),
            Cord(mundane.width / 2, mundane.height - 1)
        )
        val paths = mutableListOf<Path>()
        for (i in doors.indices) for (j in i + 1 until doors.size) {
            bfs(doors[i], doors[j], mundane)?.let { paths.add(it) }
        }
        return paths
    }


    enum class Side {
        LEFT, RIGHT, TOP, BOTTOM;

        fun reverse(): Side {
            return when (this) {
                LEFT -> RIGHT
                RIGHT -> LEFT
                TOP -> BOTTOM
                BOTTOM -> TOP
            }
        }
    }

    fun <T> Grid<T>.getSide(c: Cord): Side = when {
        c.x == 0 -> Side.LEFT
        c.x == width - 1 -> Side.RIGHT
        c.y == 0 -> Side.TOP
        c.y == height - 1 -> Side.BOTTOM
        else -> error("$c nie leży na brzegu")
    }

    private fun bfs(from: Cord, to: Cord, grid: Grid<Char>): Path? {
        val visited = mutableSetOf<Cord>()
        if (from == to) return null
        val toVisit = ArrayDeque(mutableSetOf(Pair(from, 0L)))
        var c: Pair<Cord, Long> = Pair(from, 0)
        while (toVisit.isNotEmpty()) {
            c = toVisit.removeFirst()
            if (c.first == to) return Path(listOf(grid.getSide(from), grid.getSide(to)), c.second)

            visited.add(c.first)
            val neighbours = grid.neighbours(c.first).neighbours
            val next = neighbours.filter { it.value != '#' && !visited.contains(it.key) }.keys.map {
                Pair(
                    it,
                    c.second + 1
                )
            }
            toVisit.addAll(next)
        }
        return null
    }

    data class Connections(val paths: List<Path>)

    data class Path(val sides: List<Side>, val length: Long) {

    }
}

