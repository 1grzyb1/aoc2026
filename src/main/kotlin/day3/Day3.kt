package day3

import AocBase
import Grid

class Day3 : AocBase(3) {

    override fun part1(file: String): String {
        fun isSquare(grid: Grid<Char>, rightCorner: Pair<Int, Int>, leftCorner: Pair<Int, Int>): Boolean {
            val distance = rightCorner.first - leftCorner.first
            return grid.at(rightCorner.first, rightCorner.second + distance) == '#' &&
                    grid.at(leftCorner.first, leftCorner.second + distance) == '#'
        }

        fun findRightCandidates(grid: Grid<Char>, x: Int, y: Int): MutableList<Pair<Int, Int>> {
            val candidates = mutableListOf<Pair<Int, Int>>()
            for (cx in x + 1 until grid.width) {
                if (grid.at(cx, y) == '#') candidates.add(Pair(cx, y))
            }
            return candidates
        }

        var squares = 0
        val grid = grid(file)
        for (y in 0 until grid.height) {
            for (x in 0 until grid.width) {
                val char = grid.at(x, y)
                if (char != '#') continue
                val rightCandidates = findRightCandidates(grid, x, y)
                for (candidate in rightCandidates) {
                    if (isSquare(grid, candidate, Pair(x, y))) squares++
                }
            }
        }
        return squares.toString()
    }


    override fun part2(file: String): String {
        fun isSquare(grid: Grid<Char>, rightCorner: Pair<Int, Int>, leftCorner: Pair<Int, Int>): Boolean {
            val xDistance = rightCorner.first - leftCorner.first
            val yDistance = rightCorner.second - leftCorner.second
            return grid.at(rightCorner.first - yDistance, rightCorner.second + xDistance) == '#' &&
                    grid.at(leftCorner.first - yDistance, leftCorner.second + xDistance) == '#'
        }

        fun findRightCandidates(grid: Grid<Char>, x: Int, y: Int): MutableList<Pair<Int, Int>> {
            val candidates = mutableListOf<Pair<Int, Int>>()
            for (cx in x + 1 until grid.width) {
                for (cy in y until grid.height) {
                    if (grid.at(cx, cy) == '#') candidates.add(Pair(cx, cy))
                }
            }
            return candidates
        }

        var squares = 0
        val grid = gridFromFile<Char>(3, file)
        for (y in 0 until grid.height) {
            for (x in 0 until grid.width) {
                val char = grid.at(x, y)
                if (char != '#') continue
                val rightCandidates = findRightCandidates(grid, x, y)
                for (candidate in rightCandidates) {
                    if (isSquare(grid, candidate, Pair(x, y))) squares++
                }
            }
        }
        return squares.toString()

    }

    fun grid(file: String): Grid<Char> {
        return gridFromFile<Char>(3, file)
    }

}