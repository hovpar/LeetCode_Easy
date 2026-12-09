package p819_most_common_word;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SolutionTest {

    private final Solution solution = new Solution();

    @ParameterizedTest(name = "{0}")
    @MethodSource("mostCommonWordCases")
    void shouldReturnMostFrequentNonBannedWord(String testName, String paragraph, String[] banned, String expected) {
        assertEquals(expected, solution.mostCommonWord(paragraph, banned));
    }

    private static Stream<Arguments> mostCommonWordCases() {
        return Stream.of(
                Arguments.of(
                        "shouldIgnoreBannedWord",
                        "Bob hit a ball, the hit BALL flew far after it was hit.",
                        new String[] { "hit" },
                        "ball"),
                Arguments.of("shouldHandleSingleCharacter", "a.", new String[] {}, "a"),
                Arguments.of("shouldIgnoreCaseDifferences", "Bob bob BOB Alice", new String[] {}, "bob"),
                Arguments.of(
                        "shouldHandleMultipleBannedWords",
                        "the cat and the dog",
                        new String[] { "the", "and" },
                        "cat"),
                Arguments.of(
                        "shouldReturnWordWithHighestFrequency",
                        "apple banana apple orange banana apple",
                        new String[] {},
                        "apple"),
                Arguments.of(
                        "shouldHandlePunctuationBetweenWords",
                        "Hello, world! Hello; world. Hello?",
                        new String[] {},
                        "hello"),
                Arguments.of(
                        "shouldHandleAllWordsBeingBannedExceptOne",
                        "red blue green blue",
                        new String[] { "red", "green" },
                        "blue"),
                Arguments.of("shouldHandleRepeatedSingleLetterWords", "a, b, a, c, a.", new String[] { "b", "c" }, "a"),
                Arguments.of(
                        "shouldHandleBannedWordWithDifferentCase",
                        "Apple apple BANANA banana banana",
                        new String[] { "banana" },
                        "apple"));
    }

}
