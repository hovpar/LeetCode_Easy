package p868_binary_gap;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void shouldReturnLongestGap() {
        assertEquals(2, s.binaryGap(22)); // 10110
    }

    @Test
    void shouldHandleNoGaps() {
        assertEquals(0, s.binaryGap(8)); // 1000
    }

    @Test
    void shouldHandleTwoSetBits() {
        assertEquals(2, s.binaryGap(5)); // 101
    }

    @Test
    void shouldHandleAdjacentSetBits() {
        assertEquals(1, s.binaryGap(3)); // 11
    }

    @Test
    void shouldHandleSingleSetBit() {
        assertEquals(0, s.binaryGap(1)); // 1
    }

    @Test
    void shouldHandleConsecutiveSetBits() {
        assertEquals(1, s.binaryGap(15)); // 1111
    }

    @Test
    void shouldIgnoreLeadingZeros() {
        assertEquals(0, s.binaryGap(32)); // 100000
    }

    @Test
    void shouldIgnoreTrailingZeros() {
        assertEquals(2, s.binaryGap(20)); // 10100
    }

    @Test
    void shouldFindGapBetweenDistantSetBits() {
        assertEquals(3, s.binaryGap(9)); // 1001
    }

    @Test
    void shouldHandleMultipleEqualGaps() {
        assertEquals(2, s.binaryGap(42)); // 101010
    }

    @Test
    void shouldReturnMaximumInsteadOfLastGap() {
        assertEquals(5, s.binaryGap(529)); // 1000010001
    }

    @Test
    void shouldHandleLargeInput() {
        assertEquals(3, s.binaryGap(1_000_000_000));
    }
}
