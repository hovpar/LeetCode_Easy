
package p859_buddy_strings;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SolutionTest {

    private final Solution solution = new Solution();

    @ParameterizedTest(name = "{0}")
    @MethodSource("buddyStringCases")
    void shouldCheckBuddyStrings(String testName, String s, String goal, boolean expected) {

        assertEquals(expected, solution.buddyStrings(s, goal));
    }

    private static Stream<Arguments> buddyStringCases() {
        return Stream.of(

                // --- true: a valid swap exists ---

                Arguments.of("shouldReturnTrueForAdjacentSwap", "ab", "ba", true),

                Arguments.of("shouldReturnTrueForNonAdjacentSwap", "abcd", "dbca", true),

                Arguments.of("shouldReturnTrueForSwapNearTheEnd", "abcde", "abced", true),

                Arguments.of("shouldReturnTrueForSwapInMiddleOfWord", "hello", "hlelo", true),

                Arguments.of("shouldReturnTrueForAlternatingPattern", "abab", "abba", true),

                Arguments.of("shouldReturnTrueForDuplicateAtStart", "aab", "aba", true),

                Arguments.of("shouldReturnTrueForRepeatedCharactersAndSwap", "aabb", "abab", true),

                Arguments.of("shouldReturnTrueForTwoDifferentCharacters", "xy", "yx", true),

                Arguments.of("shouldReturnTrueForLeetCodeExample", "aaaaaaabc", "aaaaaaacb", true),

                // --- true: equal strings with duplicates ---

                Arguments.of("shouldReturnTrueForEqualStringWithDuplicate", "aa", "aa", true),

                Arguments.of("shouldReturnTrueForDuplicateFarApart", "abcb", "abcb", true),

                Arguments.of("shouldReturnTrueForLongEqualStringWithDuplicate", "abcabc", "abcabc", true),

                Arguments.of("shouldReturnTrueForAllCharactersDuplicated", "aabbcc", "aabbcc", true),

                Arguments.of("shouldReturnTrueForThreeIdenticalCharacters", "aaa", "aaa", true),

                Arguments.of(
                        "shouldReturnTrueForLongEqualStringWithRepeatedCharacters",
                        "aabbccddeeff",
                        "aabbccddeeff",
                        true),

                // --- false: equal strings without duplicates ---

                Arguments.of("shouldReturnFalseForEqualStringWithoutDuplicates", "ab", "ab", false),

                Arguments.of("shouldReturnFalseForLongEqualStringWithoutDuplicates", "abcdef", "abcdef", false),

                // --- false: too short to swap ---

                Arguments.of("shouldReturnFalseForSingleCharacterString", "a", "a", false),

                Arguments.of("shouldReturnFalseForSingleCharacterMismatch", "a", "b", false),

                // --- false: incorrect number of mismatches ---

                Arguments.of("shouldReturnFalseForSingleMismatch", "abcde", "abcdf", false),

                Arguments.of("shouldReturnFalseForDisjointStrings", "ab", "cd", false),

                Arguments.of("shouldReturnFalseForThreeMismatches", "abc", "bcd", false),

                Arguments.of("shouldReturnFalseForFourMismatches", "abcd", "badc", false),

                Arguments.of("shouldReturnFalseForReversedString", "abcde", "edcba", false),

                Arguments.of("shouldReturnFalseForLeetCodeExampleTwo", "abcaa", "abcbb", false),

                Arguments.of("shouldReturnFalseForOnlyOneMismatchWithDuplicates", "aab", "abb", false),

                Arguments.of("shouldReturnFalseForMultipleMismatchesWithDuplicates", "aabb", "bbaa", false),

                // --- false: different lengths ---

                Arguments.of("shouldReturnFalseForBothEmptyStrings", "", "", false),

                Arguments.of("shouldReturnFalseForEmptyAgainstNonEmpty", "", "aa", false),

                Arguments.of("shouldReturnFalseForNonEmptyAgainstEmpty", "a", "", false),

                Arguments.of("shouldReturnFalseForShorterGoal", "ab", "a", false),

                Arguments.of("shouldReturnFalseForLongerGoal", "a", "ab", false),

                Arguments.of("shouldReturnFalseForRepeatedCharactersOfDifferentLength", "aaaaaaaa", "aaaaaaa", false));
    }
}
