class Day1 : AocBase(1) {

    override fun part1(file: String): String {
        val nums =
            readLines(file).map { it.toInt() }.groupingBy { it }.eachCount().entries.sortedByDescending { it.value }
                .take(3)
        return nums.map { it.key }.mult().toString()
    }

    override fun part2(file: String): String {
        val nums =
            readLines(file).map { it.toInt() }.groupingBy { it }.eachCount().entries.sortedBy { it.value }
                .take(3)
        return nums.map { it.key }.mult().toString()
    }
}