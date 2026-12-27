package p867_transpose_matrix;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void transposeSquareMatrix() {
        int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

        int[][] expected = { { 1, 4, 7 }, { 2, 5, 8 }, { 3, 6, 9 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeRectangularMatrix() {
        int[][] matrix = { { 1, 2, 3 }, { 4, 5, 6 } };

        int[][] expected = { { 1, 4 }, { 2, 5 }, { 3, 6 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeSingleRowMatrix() {
        int[][] matrix = { { 1, 2, 3, 4 } };

        int[][] expected = { { 1 }, { 2 }, { 3 }, { 4 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeSingleColumnMatrix() {
        int[][] matrix = { { 1 }, { 2 }, { 3 }, { 4 } };

        int[][] expected = { { 1, 2, 3, 4 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeSingleElementMatrix() {
        int[][] matrix = { { 42 } };

        int[][] expected = { { 42 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeMatrixWithNegativeNumbers() {
        int[][] matrix = { { -1, -2 }, { -3, -4 } };

        int[][] expected = { { -1, -3 }, { -2, -4 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeMatrixWithZeroValues() {
        int[][] matrix = { { 0, 0, 0 }, { 0, 1, 0 } };

        int[][] expected = { { 0, 0 }, { 0, 1 }, { 0, 0 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeMatrixWithDuplicateValues() {
        int[][] matrix = { { 5, 5, 5 }, { 5, 5, 5 } };

        int[][] expected = { { 5, 5 }, { 5, 5 }, { 5, 5 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeWideMatrix() {
        int[][] matrix = { { 1, 2, 3, 4, 5 }, { 6, 7, 8, 9, 10 } };

        int[][] expected = { { 1, 6 }, { 2, 7 }, { 3, 8 }, { 4, 9 }, { 5, 10 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeTallMatrix() {
        int[][] matrix = { { 1, 2 }, { 3, 4 }, { 5, 6 }, { 7, 8 }, { 9, 10 } };

        int[][] expected = { { 1, 3, 5, 7, 9 }, { 2, 4, 6, 8, 10 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

    @Test
    void transposeMatrixWithIntegerBoundaries() {
        int[][] matrix = { { Integer.MIN_VALUE, Integer.MAX_VALUE }, { 0, -1 } };

        int[][] expected = { { Integer.MIN_VALUE, 0 }, { Integer.MAX_VALUE, -1 } };

        assertArrayEquals(expected, s.transpose(matrix));
    }

}
