package p806_number_of_lines_to_write_string;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.Arrays;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void shouldSplitAlphabetIntoThreeLinesWhenEachLetterHasWidthTen() {

        int[] widths = new int[26];
        Arrays.fill(widths, 10);
        assertArrayEquals(new int[] { 3, 60 }, s.numberOfLines(widths, "abcdefghijklmnopqrstuvwxyz"));
    }

    @Test
    void shouldStartNewLineWhenNextCharacterExceedsMaximumWidth() {

        int[] widths = { 4, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10,
                10, 10 };
        assertArrayEquals(new int[] { 2, 4 }, s.numberOfLines(widths, "bbbcccdddaaa"));
    }

    @Test
    void shouldHandleSingleCharacter() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);

        assertArrayEquals(new int[] { 1, 10 }, s.numberOfLines(widths, "a"));
    }

    @Test
    void shouldHandleEmptyText() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);

        assertArrayEquals(new int[] { 1, 0 }, s.numberOfLines(widths, ""));
    }

    @Test
    void shouldFitExactlyOneLine() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);

        assertArrayEquals(new int[] { 1, 100 }, s.numberOfLines(widths, "abcdefghij"));
    }

    @Test
    void shouldStartNewLineWhenWidthExceedsOneHundred() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);

        assertArrayEquals(new int[] { 2, 10 }, s.numberOfLines(widths, "abcdefghijk"));
    }

    @Test
    void shouldHandleMultipleCompleteLines() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);

        assertArrayEquals(new int[] { 3, 30 }, s.numberOfLines(widths, "abcdefghijklmnopqrstuvw"));
    }

    @Test
    void shouldHandleDifferentCharacterWidths() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);
        widths[0] = 50;
        widths[1] = 50;
        widths[2] = 50;

        assertArrayEquals(new int[] { 2, 50 }, s.numberOfLines(widths, "abc"));
    }

    @Test
    void shouldHandleCharacterWithMaximumWidth() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);
        widths[0] = 100;

        assertArrayEquals(new int[] { 1, 100 }, s.numberOfLines(widths, "a"));
    }

    @Test
    void shouldStartNewLineAfterMaximumWidthCharacter() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);
        widths[0] = 100;

        assertArrayEquals(new int[] { 2, 10 }, s.numberOfLines(widths, "ab"));
    }

    @Test
    void shouldHandleSeveralCharactersOnDifferentLines() {
        int[] widths = new int[26];
        Arrays.fill(widths, 25);

        assertArrayEquals(new int[] { 2, 25 }, s.numberOfLines(widths, "abcde"));
    }

    @Test
    void shouldHandleRepeatedCharacters() {
        int[] widths = new int[26];
        Arrays.fill(widths, 10);

        assertArrayEquals(new int[] { 2, 20 }, s.numberOfLines(widths, "aaaaaaaaaaaa"));
    }

}
