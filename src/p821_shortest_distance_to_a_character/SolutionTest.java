package p821_shortest_distance_to_a_character;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SolutionTest {

    private final Solution solution = new Solution();

    @ParameterizedTest(name = "{0}")
    @MethodSource("shortestToCharCases")
    void shouldReturnShortestDistances(String testName, String input, char target, int[] expected) {
        assertArrayEquals(expected, solution.shortestToChar(input, target));
    }

    private static Stream<Arguments> shortestToCharCases() {
        return Stream.of(
                Arguments.of(
                        "shouldHandleLeetCodeExample",
                        "loveleetcode",
                        'e',
                        new int[] { 3, 2, 1, 0, 1, 0, 0, 1, 2, 2, 1, 0 }),
                Arguments.of("shouldHandleSingleOccurrenceAtEnd", "aaab", 'b', new int[] { 3, 2, 1, 0 }),
                Arguments.of("shouldHandleSingleOccurrenceAtBeginning", "baaa", 'b', new int[] { 0, 1, 2, 3 }),
                Arguments.of("shouldReturnZeroForEveryCharacterWhenAllMatch", "aaaa", 'a', new int[] { 0, 0, 0, 0 }),
                Arguments.of("shouldHandleTargetAtBothEnds", "abac", 'a', new int[] { 0, 1, 0, 1 }),
                Arguments.of("shouldHandleTargetInTheMiddle", "abcba", 'c', new int[] { 2, 1, 0, 1, 2 }),
                Arguments.of("shouldHandleConsecutiveTargetCharacters", "abbba", 'b', new int[] { 1, 0, 0, 0, 1 }),
                Arguments.of("shouldHandleAlternatingCharacters", "abababa", 'a', new int[] { 0, 1, 0, 1, 0, 1, 0 }),
                Arguments.of(
                        "shouldHandleUnevenDistancesBetweenOccurrences",
                        "aabcaada",
                        'a',
                        new int[] { 0, 0, 1, 1, 0, 0, 1, 0 }),
                Arguments.of("shouldHandleSingleCharacterString", "a", 'a', new int[] { 0 }),
                Arguments.of("shouldHandleTargetAtBothBoundaries", "cbbbbc", 'c', new int[] { 0, 1, 2, 2, 1, 0 }),
                Arguments.of(
                        "shouldHandleTargetWithUnequalLeftAndRightDistances",
                        "abccccc",
                        'c',
                        new int[] { 2, 1, 0, 0, 0, 0, 0 }));
    }
}
