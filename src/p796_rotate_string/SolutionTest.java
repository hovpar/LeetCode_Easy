package p796_rotate_string;

import static org.junit.Assert.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void shouldReturnTrueWhenStringsAreIdentical() {
        assertTrue(s.rotateString("abcde", "abcde"));
    }

    @Test
    void shouldReturnTrueForSingleCharacterStrings() {
        assertTrue(s.rotateString("a", "a"));
    }

    @Test
    void shouldReturnFalseForDifferentSingleCharacters() {
        assertFalse(s.rotateString("a", "b"));
    }

    @Test
    void shouldReturnTrueWhenRotatedByOnePosition() {
        assertTrue(s.rotateString("abcde", "bcdea"));
    }

    @Test
    void shouldReturnTrueWhenRotatedByLastPosition() {
        assertTrue(s.rotateString("abcde", "eabcd"));
    }

    @Test
    void shouldReturnTrueWhenAllCharactersAreIdentical() {
        assertTrue(s.rotateString("aaaa", "aaaa"));
    }

    @Test
    void shouldHandleRepeatedCharacters() {
        assertTrue(s.rotateString("aab", "aba"));
    }

    @Test
    void shouldReturnFalseWhenRepeatedCharactersAreNotAValidRotation() {
        assertFalse(s.rotateString("aab", "abb"));
    }

    @Test
    void shouldReturnFalseWhenStringsHaveDifferentLengths() {
        assertFalse(s.rotateString("abc", "ab"));
    }

    @Test
    void shouldReturnTrueForEmptyStrings() {
        assertTrue(s.rotateString("", ""));
    }

    @Test
    void shouldReturnFalseWhenStringsContainSameCharactersInDifferentOrder() {
        assertFalse(s.rotateString("abc", "acb"));
    }

}
