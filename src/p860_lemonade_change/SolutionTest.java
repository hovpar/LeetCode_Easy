package p860_lemonade_change;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.stream.Stream;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class SolutionTest {

    private final Solution solution = new Solution();

    @ParameterizedTest(name = "{0}")
    @MethodSource("lemonadeChangeCases")
    void shouldCheckLemonadeChange(String testName, int[] bills, boolean expected) {

        assertEquals(expected, solution.lemonadeChange(bills));
    }

    private static Stream<Arguments> lemonadeChangeCases() {
        return Stream.of(

                // --- true: sufficient change is available ---

                Arguments.of("shouldReturnTrueForLeetCodeExampleOne", new int[] { 5, 5, 5, 10, 20 }, true),
                Arguments.of("shouldReturnTrueForSingleFive", new int[] { 5 }, true),
                Arguments.of("shouldReturnTrueForMultipleFives", new int[] { 5, 5, 5, 5 }, true),
                Arguments.of("shouldReturnTrueWhenGivingTenAndFive", new int[] { 5, 5, 10, 20 }, true),
                Arguments.of("shouldReturnTrueWhenGivingThreeFives", new int[] { 5, 5, 5, 20 }, true),
                Arguments.of("shouldReturnTrueForMultipleTenTransactions", new int[] { 5, 5, 10, 5, 5, 10 }, true),
                Arguments.of(
                        "shouldReturnTrueWhenPreservingFivesIsNecessary",
                        new int[] { 5, 5, 5, 10, 5, 5, 20, 10, 10 },
                        true),
                Arguments.of("shouldReturnTrueForLeetCodeExampleVariant", new int[] { 5, 5, 5, 5, 10, 20 }, true),
                Arguments.of("shouldReturnTrueForLongValidSequence", new int[] { 5, 5, 5, 10, 5, 10, 5, 20 }, true),

                // --- false: insufficient change ---

                Arguments.of("shouldReturnFalseForLeetCodeExampleTwo", new int[] { 5, 5, 10, 10, 20 }, false),
                Arguments.of("shouldReturnFalseWhenFirstBillIsTen", new int[] { 10 }, false),
                Arguments.of("shouldReturnFalseWhenFirstBillIsTwenty", new int[] { 20 }, false),
                Arguments.of("shouldReturnFalseWhenNoFiveIsAvailable", new int[] { 5, 10, 10 }, false),
                Arguments.of("shouldReturnFalseWhenThreeFivesAreUnavailable", new int[] { 5, 5, 20 }, false),
                Arguments.of("shouldReturnFalseWhenNoChangeIsAvailable", new int[] { 5, 5, 5, 5, 20, 20 }, false),
                Arguments
                        .of("shouldReturnFalseAfterSeveralValidTransactions", new int[] { 5, 5, 5, 10, 20, 20 }, false),
                Arguments.of("shouldReturnFalseWhenFiveIsNeededForTen", new int[] { 5, 10, 10 }, false),

                // --- edge cases ---

                Arguments.of("shouldReturnTrueForEmptyArray", new int[] {}, true),
                Arguments.of("shouldReturnTrueForOnlyFives", new int[] { 5, 5, 5, 5, 5 }, true),
                Arguments.of(
                        "shouldReturnTrueForRepeatedValidTransactions",
                        new int[] { 5, 5, 10, 5, 5, 10, 5, 5, 20 },
                        true));
    }

}
