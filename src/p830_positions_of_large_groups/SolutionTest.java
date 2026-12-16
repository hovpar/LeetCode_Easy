package p830_positions_of_large_groups;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

class SolutionTest {

    private final Solution s = new Solution();

    @Test
    void shouldReturnSingleGroup() {
        List<List<Integer>> expected = List.of(List.of(3, 6));

        assertEquals(expected, s.largeGroupPositions("abbxxxxzzy"));
    }

    @Test
    void shouldReturnEmptyList() {
        List<List<Integer>> expected = List.of();

        assertEquals(expected, s.largeGroupPositions("abc"));
    }

    @Test
    void shouldReturnMultipleGroups() {
        List<List<Integer>> expected = List.of(List.of(3, 5), List.of(6, 9), List.of(12, 14));

        assertEquals(expected, s.largeGroupPositions("abcdddeeeeaabbbcd"));
    }

    @Test
    void shouldReturnGroupAtBeginning() {
        List<List<Integer>> expected = List.of(List.of(0, 2));

        assertEquals(expected, s.largeGroupPositions("aaabc"));
    }

    @Test
    void shouldReturnGroupAtEnd() {
        List<List<Integer>> expected = List.of(List.of(2, 4));

        assertEquals(expected, s.largeGroupPositions("abccc"));
    }

    @Test
    void shouldReturnEntireStringAsGroup() {
        List<List<Integer>> expected = List.of(List.of(0, 4));

        assertEquals(expected, s.largeGroupPositions("aaaaa"));
    }

    @Test
    void shouldIgnoreGroupsOfExactlyTwoCharacters() {
        List<List<Integer>> expected = List.of();

        assertEquals(expected, s.largeGroupPositions("aabbcc"));
    }

    @Test
    void shouldReturnMultipleGroupsSeparatedBySingleCharacters() {
        List<List<Integer>> expected = List.of(List.of(0, 2), List.of(3, 5), List.of(6, 8), List.of(9, 11));

        assertEquals(expected, s.largeGroupPositions("aaabbbaaaccc"));
    }

    @Test
    void shouldHandleSingleCharacter() {
        List<List<Integer>> expected = List.of();

        assertEquals(expected, s.largeGroupPositions("a"));
    }

    @Test
    void shouldHandleEmptyString() {
        List<List<Integer>> expected = List.of();

        assertEquals(expected, s.largeGroupPositions(""));
    }

}
