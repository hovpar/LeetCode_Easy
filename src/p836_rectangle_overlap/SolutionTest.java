package p836_rectangle_overlap;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void shouldReturnTrueForOverlappingRectangles() {
        int[] rec1 = { 0, 0, 2, 2 };
        int[] rec2 = { 1, 1, 3, 3 };

        assertTrue(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseWhenRectanglesTouchAtEdge() {
        int[] rec1 = { 0, 0, 1, 1 };
        int[] rec2 = { 1, 0, 2, 1 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseForSeparateRectangles() {
        int[] rec1 = { 0, 0, 1, 1 };
        int[] rec2 = { 2, 2, 3, 3 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnTrueWhenOneRectangleIsInsideAnother() {
        int[] rec1 = { 0, 0, 5, 5 };
        int[] rec2 = { 1, 1, 3, 3 };

        assertTrue(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnTrueForIdenticalRectangles() {
        int[] rec1 = { 0, 0, 3, 3 };
        int[] rec2 = { 0, 0, 3, 3 };

        assertTrue(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseWhenRectanglesTouchAtCorner() {
        int[] rec1 = { 0, 0, 1, 1 };
        int[] rec2 = { 1, 1, 2, 2 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseWhenRectanglesAreSeparatedHorizontally() {
        int[] rec1 = { 0, 0, 1, 1 };
        int[] rec2 = { 3, 0, 4, 1 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseWhenRectanglesAreSeparatedVertically() {
        int[] rec1 = { 0, 0, 1, 1 };
        int[] rec2 = { 0, 3, 1, 4 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseWhenFirstRectangleHasZeroWidth() {
        int[] rec1 = { 1, 0, 1, 2 };
        int[] rec2 = { 0, 0, 3, 3 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseWhenFirstRectangleHasZeroHeight() {
        int[] rec1 = { 0, 1, 2, 1 };
        int[] rec2 = { 0, 0, 3, 3 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

    @Test
    void shouldReturnFalseWhenSecondRectangleIsDegenerate() {
        int[] rec1 = { 0, 0, 3, 3 };
        int[] rec2 = { 1, 1, 2, 1 };

        assertFalse(s.isRectangleOverlap(rec1, rec2));
    }

}
