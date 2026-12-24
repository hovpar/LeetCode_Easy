package p844_backspace_string_compare;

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
                arguments(Named.of("stack", new SolutionVariants.StackSolver())),
                arguments(Named.of("stringbuilder", new SolutionVariants.StringBuilderSolver())),
                arguments(Named.of("two pointer", new SolutionVariants.TwoPointerSolver())));
    }

    @TestEachSolver
    void shouldReturnTrueWhenBackspacesProduceSameString(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("ab#c", "ac#c"));
    }

    @TestEachSolver
    void shouldReturnTrueWhenBothStringsBecomeEmpty(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("ab##", "c#d#"));
    }

    @TestEachSolver
    void shouldReturnFalseWhenStringsAreDifferent(SolutionVariants.Solver solver) {
        assertFalse(solver.backspaceCompare("a#c", "b"));
    }

    @TestEachSolver
    void shouldHandleConsecutiveBackspaces(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("abc###", ""));
    }

    @TestEachSolver
    void shouldHandleBackspacesAtBeginning(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("##abc", "abc"));
    }

    @TestEachSolver
    void shouldHandleStringContainingOnlyBackspaces(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("####", "##"));
    }

    @TestEachSolver
    void shouldHandleEmptyStrings(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("", ""));
    }

    @TestEachSolver
    void shouldReturnFalseWhenOneStringBecomesEmpty(SolutionVariants.Solver solver) {
        assertFalse(solver.backspaceCompare("a#", "a"));
    }

    @TestEachSolver
    void shouldHandleMultipleBackspacesAndCharacters(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("bxj##tw", "bxo#j##tw"));
    }

    @TestEachSolver
    void shouldReturnTrueForIdenticalStringsWithoutBackspaces(SolutionVariants.Solver solver) {
        assertTrue(solver.backspaceCompare("hello", "hello"));
    }

}
