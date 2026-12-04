import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class Day2Test : AocTestBase(Day2()) {

    val input: String =
        "bbgorbobbobvbbrgrvrroovoovvgggooovbogboobvoogroorrvbgborgrorroogboobvoboroovrobbovgbovrborooroboorobgoorrbbvoobboogrrvbrgbvoboogbvbvrboroogovrgggrorgbooogboogrrovooovbbogvorbgobgrvggbogbvorvvgbbboborbbgovroogoogoorgoovgbgbvrorrorbovrogrgvrrooogoooggvoovovborgogroboorbbgggrooroorrorbgobrbrgbbogbrbogrrorgrvrroovvbbobgbogoorggborooooogbgvrbobbooovrgrbvrorgovbovbgbvggrogrrbgovvrgbovorvgbgovoooogrobggbrvgrrgrobgorbrvoogrogooboobrrgobbrbgoorvbrogvbgrbbbbgbobgbbgovbvogorbbboobvvvooobrogvgovvboggrrvborobrbrgrrrrgrrggobgbobbggroorogoobrbbrbobbbbggrgorooggrgroorobbrgvrorbbbbovbrgrbroogoobobbboggvobrrobrovgvrbvgroorgbgogovrorbvvbobbbobvggrrborgbrvovvvgvorbobgboobbbbgoorboggrobrbrggvgrbvbgbvvrggobvoororobgbvrgbgbbooooobbooborrogggorovgbbobgbbvrggovogobboobgrrrbbgborbbrvgrbbvvvbgbrvooooororobobvgrovogvrvogoogbvoobrgrovboobrbgovboboboobgbvvoorbogbggbbvrovrgggovrbovogggovbggboobbbgggrobobgobbvoorborbooogvbvvgbgrogrrrbobggvvgoorrvrooobroboroorobgbogrgorbgvbgogogvboooobrrrrogrggrvrbovobogbvoboogovbbrobobbggv\n"

    @ParameterizedTest
    @CsvSource(
        "obbvb, 16, sample",
        "roygbv, 11, full pattern in order",
        "vbgyor, 30, full pattern reversed",
        "vvvvvv, 35, repeated char",
    )
    fun shouldSolvePart1(program: String, expected: Int, description: String) {
        test(description, program, expected, Part.PART1)
        showResult(input, Part.PART1)
    }

    @ParameterizedTest
    @CsvSource(
        "rybryb, 32, sample",
        "vrvbvg, 33, sample",
        "groovyyoyo, 55, sample",
        "roygbvroygbvroygbv, 103, sample",
    )
    fun shouldSolvePart2(program: String, expected: Int, description: String) {
        test(description, program, expected, Part.PART2)
        showResult(input, Part.PART2)
    }
}
