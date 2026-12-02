package p796_rotate_string;

import static org.junit.Assert.assertFalse;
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
                arguments(Named.of("built-in substring search", new SolutionVariants.BuiltInSubstringSearchSolver())),
                arguments(Named.of("Knuth-Morris-Pratt", new SolutionVariants.KnuthMorrisPrattSolver())));
    }

    @TestEachSolver
    void shouldReturnTrueWhenStringsAreIdentical(SolutionVariants.Solver solver) {
        assertTrue(solver.rotateString("abcde", "abcde"));
    }

    @TestEachSolver
    void shouldReturnTrueForSingleCharacterStrings(SolutionVariants.Solver solver) {
        assertTrue(solver.rotateString("a", "a"));
    }

    @TestEachSolver
    void shouldReturnFalseForDifferentSingleCharacters(SolutionVariants.Solver solver) {
        assertFalse(solver.rotateString("a", "b"));
    }

    @TestEachSolver
    void shouldReturnTrueWhenRotatedByOnePosition(SolutionVariants.Solver solver) {
        assertTrue(solver.rotateString("abcde", "bcdea"));
    }

    @TestEachSolver
    void shouldReturnTrueWhenRotatedByLastPosition(SolutionVariants.Solver solver) {
        assertTrue(solver.rotateString("abcde", "eabcd"));
    }

    @TestEachSolver
    void shouldReturnTrueWhenAllCharactersAreIdentical(SolutionVariants.Solver solver) {
        assertTrue(solver.rotateString("aaaa", "aaaa"));
    }

    @TestEachSolver
    void shouldHandleRepeatedCharacters(SolutionVariants.Solver solver) {
        assertTrue(solver.rotateString("aab", "aba"));
    }

    @TestEachSolver
    void shouldReturnFalseWhenRepeatedCharactersAreNotAValidRotation(SolutionVariants.Solver solver) {
        assertFalse(solver.rotateString("aab", "abb"));
    }

    @TestEachSolver
    void shouldReturnFalseWhenStringsHaveDifferentLengths(SolutionVariants.Solver solver) {
        assertFalse(solver.rotateString("abc", "ab"));
    }

    @TestEachSolver
    void shouldReturnTrueForEmptyStrings(SolutionVariants.Solver solver) {
        assertTrue(solver.rotateString("", ""));
    }

    @TestEachSolver
    void shouldReturnFalseWhenStringsContainSameCharactersInDifferentOrder(SolutionVariants.Solver solver) {
        assertFalse(solver.rotateString("abc", "acb"));
    }

}
