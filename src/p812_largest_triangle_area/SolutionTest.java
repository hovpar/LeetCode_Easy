package p812_largest_triangle_area;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

    private static final double DELTA = 1e-9;

    static Stream<Arguments> solvers() {
        return Stream.of(
                arguments(Named.of("Heron's formula", new SolutionVariants.HeronsFormulaSolver())),
                arguments(Named.of("cross product", new SolutionVariants.CrossProductSolver())));
    }

    @TestEachSolver
    void shouldReturnLargestRectTriangleArea(SolutionVariants.Solver solver) {
        int[][] points = { { 0, 0 }, { 0, 1 }, { 1, 0 }, { 0, 2 }, { 2, 0 } };

        assertEquals(2.0, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldHandleNonRectTriangle(SolutionVariants.Solver solver) {
        int[][] points = { { 4, 6 }, { 6, 5 }, { 3, 1 } };

        assertEquals(5.5, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldReturnRectTriangleArea(SolutionVariants.Solver solver) {
        int[][] points = { { 1, 0 }, { 0, 0 }, { 0, 1 } };

        assertEquals(0.5, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldHandleEquilateralTriangle(SolutionVariants.Solver solver) {
        int[][] points = { { 0, 0 }, { 2, 0 }, { 1, 2 } };

        assertEquals(2.0, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldHandleIsoscelesTriangle(SolutionVariants.Solver solver) {
        int[][] points = { { 0, 0 }, { 4, 0 }, { 2, 3 } };

        assertEquals(6.0, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldReturnZeroForCollinearPoints(SolutionVariants.Solver solver) {
        int[][] points = { { 0, 0 }, { 1, 0 }, { 2, 0 } };

        assertEquals(0.0, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldFindLargestAreaAmongMultipleTriangles(SolutionVariants.Solver solver) {
        int[][] points = { { 0, 0 }, { 4, 0 }, { 0, 3 }, { 1, 1 } };

        assertEquals(6.0, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldHandleNegativeCoordinates(SolutionVariants.Solver solver) {
        int[][] points = { { -1, -1 }, { 2, -1 }, { -1, 3 } };

        assertEquals(6.0, solver.largestTriangleArea(points), DELTA);
    }

    @TestEachSolver
    void shouldHandleTriangleWithDifferentSideLengths(SolutionVariants.Solver solver) {
        int[][] points = { { 0, 0 }, { 3, 0 }, { 0, 4 } };

        assertEquals(6.0, solver.largestTriangleArea(points), DELTA);
    }
}
