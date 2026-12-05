package p804_unique_morse_code_words;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {
    private final Solution s = new Solution();

    @Test
    void shouldReturnOneForDuplicateWords() {
        assertEquals(1, s.uniqueMorseRepresentations(new String[] { "hello", "hello", "hello" }));
    }

    @Test
    void shouldRecognizeDifferentWordsWithSameMorseRepresentation() {
        assertEquals(1, s.uniqueMorseRepresentations(new String[] { "gin", "zen" }));
    }

    @Test
    void shouldCountAllWordsWhenRepresentationsAreDifferent() {
        assertEquals(3, s.uniqueMorseRepresentations(new String[] { "a", "b", "c" }));
    }

    @Test
    void shouldHandleWordsWithRepeatedCharacters() {
        assertEquals(1, s.uniqueMorseRepresentations(new String[] { "aaa", "aaa" }));
    }

    @Test
    void shouldDistinguishWordsWithSameCharactersInDifferentOrder() {
        assertEquals(2, s.uniqueMorseRepresentations(new String[] { "ab", "ba" }));
    }

    @Test
    void shouldHandleWordsOfDifferentLengths() {
        assertEquals(3, s.uniqueMorseRepresentations(new String[] { "a", "ab", "abc" }));
    }

    @Test
    void shouldHandleAllTwentySixLetters() {
        assertEquals(
                26,
                s.uniqueMorseRepresentations(
                        new String[] { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p",
                                "q", "r", "s", "t", "u", "v", "w", "x", "y", "z" }));
    }
}
