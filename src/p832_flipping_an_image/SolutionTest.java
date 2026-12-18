package p832_flipping_an_image;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void shouldFlipAndInvertThreeByThreeMatrix() {
        int[][] input = { { 1, 1, 0 }, { 1, 0, 1 }, { 0, 0, 0 } };

        int[][] expected = { { 1, 0, 0 }, { 0, 1, 0 }, { 1, 1, 1 } };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldFlipAndInvertFourByFourMatrix() {
        int[][] input = { { 1, 1, 0, 0 }, { 1, 0, 0, 1 }, { 0, 1, 1, 1 }, { 1, 0, 1, 0 } };

        int[][] expected = { { 1, 1, 0, 0 }, { 0, 1, 1, 0 }, { 0, 0, 0, 1 }, { 1, 0, 1, 0 } };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldHandleSingleElement() {
        int[][] input = { { 1 } };
        int[][] expected = { { 0 } };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldHandleSingleRow() {
        int[][] input = { { 1, 0, 0, 1 } };
        int[][] expected = { { 0, 1, 1, 0 } };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldHandleSingleColumn() {
        int[][] input = { { 1 }, { 0 }, { 1 } };

        int[][] expected = { { 0 }, { 1 }, { 0 } };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldInvertAllZeros() {
        int[][] input = { { 0, 0 }, { 0, 0 } };

        int[][] expected = { { 1, 1 }, { 1, 1 } };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldInvertAllOnes() {
        int[][] input = { { 1, 1 }, { 1, 1 } };

        int[][] expected = { { 0, 0 }, { 0, 0 } };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldHandleEmptyMatrix() {
        int[][] input = {};

        int[][] expected = {};

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

    @Test
    void shouldHandleEmptyRows() {
        int[][] input = { {}, {} };

        int[][] expected = { {}, {} };

        assertArrayEquals(expected, s.flipAndInvertImage(input));
    }

}
