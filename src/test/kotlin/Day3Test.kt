import day3.Day3
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class Day3Test : AocTestBase(Day3()) {

    @ParameterizedTest
    @CsvSource(
        "simpleSquare, 1, corners of the map",
        "cornerSquare, 1, square offset from the edge",
        "adjacentSquare, 1, 2x2 block",
        "oneInManySquare, 1, one square in a dense map",
        "nestedSquares, 2, 2x2 block inside a big square",
        "cornerSharedSquares, 2, squares sharing a corner",
        "overlappingSquares, 2, overlapping squares",
        "twoAdjacentSquares, 2, two separate small squares",
        "latticeSquares, 5, 3x3 lattice",
        "fullSquares, 30, full 5x5 map",
    )
    fun shouldSolvePart1(input: String, expected: Int, description: String) {
        test(description, input, expected, Part.PART1)
        showResult("input", Part.PART1)
    }

    @ParameterizedTest
    @CsvSource(
        "simpleSquare, 1, corners of the map",
        "tiltedSquare, 1, tilted square",
        "diamondSquare, 1, square rotated by 45 degrees",
        "wideTiltedSquare, 1, big tilted square",
        "sparseLatticeSquares, 6, sparse 3x3 lattice",
        "tiltedLatticeSquares, 6, tilted 3x3 lattice",
        "oneInManySquare, 5, dense map",
        "bigFullSquares, 196, full 7x7 map",
    )
    fun shouldSolvePart2(input: String, expected: Int, description: String) {
        test(description, input, expected, Part.PART2)
        showResult("input", Part.PART2)
    }
}
