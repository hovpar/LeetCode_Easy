package p859_buddy_strings;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.params.provider.Arguments.arguments;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.stream.Stream;

import org.junit.jupiter.api.Named;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SolutionTest {

    @Target(ElementType.METHOD)
    @Retention(RetentionPolicy.RUNTIME)
    @ParameterizedTest(name = "{0}")
    @MethodSource("solvers")
    @interface TestEachSolver {
    }

    static Stream<Arguments> solvers() {
        return Stream.of(
                arguments(Named.of("brute force", new SolutionVariants.BruteForceSolver())),
                arguments(Named.of("mismatch tracking", new SolutionVariants.MismatchTrackingSolver())));
    }

    // --- true: a valid swap exists ---

    @TestEachSolver
    void shouldReturnTrueForAdjacentSwap(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("ab", "ba"));
    }

    @TestEachSolver
    void shouldReturnTrueForNonAdjacentSwap(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("abcd", "dbca"));
    }

    @TestEachSolver
    void shouldReturnTrueForSwapNearTheEnd(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("abcde", "abced"));
    }

    @TestEachSolver
    void shouldReturnTrueForSwapInMiddleOfWord(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("hello", "hlelo"));
    }

    @TestEachSolver
    void shouldReturnTrueForAlternatingPattern(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("abab", "abba"));
    }

    @TestEachSolver
    void shouldReturnTrueForDuplicateAtStart(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("aab", "aba"));
    }

    @TestEachSolver
    void shouldReturnTrueForRepeatedCharactersAndSwap(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("aabb", "abab"));
    }

    @TestEachSolver
    void shouldReturnTrueForTwoDifferentCharacters(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("xy", "yx"));
    }

    @TestEachSolver
    void shouldReturnTrueForLeetCodeExample(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("aaaaaaabc", "aaaaaaacb"));
    }

    // --- true: equal strings with duplicates ---

    @TestEachSolver
    void shouldReturnTrueForEqualStringWithDuplicate(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("aa", "aa"));
    }

    @TestEachSolver
    void shouldReturnTrueForDuplicateFarApart(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("abcb", "abcb"));
    }

    @TestEachSolver
    void shouldReturnTrueForLongEqualStringWithDuplicate(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("abcabc", "abcabc"));
    }

    @TestEachSolver
    void shouldReturnTrueForAllCharactersDuplicated(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("aabbcc", "aabbcc"));
    }

    @TestEachSolver
    void shouldReturnTrueForThreeIdenticalCharacters(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("aaa", "aaa"));
    }

    @TestEachSolver
    void shouldReturnTrueForLongEqualStringWithRepeatedCharacters(SolutionVariants.Solver solver) {
        assertTrue(solver.buddyStrings("aabbccddeeff", "aabbccddeeff"));
    }

    // --- false: equal strings without duplicates ---

    @TestEachSolver
    void shouldReturnFalseForEqualStringWithoutDuplicates(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("ab", "ab"));
    }

    @TestEachSolver
    void shouldReturnFalseForLongEqualStringWithoutDuplicates(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("abcdef", "abcdef"));
    }

    // --- false: too short to swap ---

    @TestEachSolver
    void shouldReturnFalseForSingleCharacterString(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("a", "a"));
    }

    @TestEachSolver
    void shouldReturnFalseForSingleCharacterMismatch(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("a", "b"));
    }

    // --- false: incorrect number of mismatches ---

    @TestEachSolver
    void shouldReturnFalseForSingleMismatch(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("abcde", "abcdf"));
    }

    @TestEachSolver
    void shouldReturnFalseForDisjointStrings(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("ab", "cd"));
    }

    @TestEachSolver
    void shouldReturnFalseForThreeMismatches(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("abc", "bcd"));
    }

    @TestEachSolver
    void shouldReturnFalseForFourMismatches(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("abcd", "badc"));
    }

    @TestEachSolver
    void shouldReturnFalseForReversedString(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("abcde", "edcba"));
    }

    @TestEachSolver
    void shouldReturnFalseForLeetCodeExampleTwo(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("abcaa", "abcbb"));
    }

    @TestEachSolver
    void shouldReturnFalseForOnlyOneMismatchWithDuplicates(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("aab", "abb"));
    }

    @TestEachSolver
    void shouldReturnFalseForMultipleMismatchesWithDuplicates(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("aabb", "bbaa"));
    }

    // --- false: different lengths ---

    @TestEachSolver
    void shouldReturnFalseForBothEmptyStrings(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("", ""));
    }

    @TestEachSolver
    void shouldReturnFalseForEmptyAgainstNonEmpty(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("", "aa"));
    }

    @TestEachSolver
    void shouldReturnFalseForNonEmptyAgainstEmpty(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("a", ""));
    }

    @TestEachSolver
    void shouldReturnFalseForShorterGoal(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("ab", "a"));
    }

    @TestEachSolver
    void shouldReturnFalseForLongerGoal(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("a", "ab"));
    }

    @TestEachSolver
    void shouldReturnFalseForRepeatedCharactersOfDifferentLength(SolutionVariants.Solver solver) {
        assertFalse(solver.buddyStrings("aaaaaaaa", "aaaaaaa"));
    }

}
