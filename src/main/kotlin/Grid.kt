
class Grid<T>(val grid: List<List<T>>) {

    val width: Int = grid[0].size
    val height: Int = grid.size

    companion object {
    }

    fun at(x: Int, y: Int): T? {
        if (x < 0 || y < 0 || x >= width || y >= height) {
            return null
        }
        return grid[y][x]
    }
}