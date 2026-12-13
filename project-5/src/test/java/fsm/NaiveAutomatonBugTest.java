package fsm;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Завдання 3*: тести, що документують помилку початкової реалізації за діаграмою (NaiveTestAutomaton)
 * і доводять, що TestAutomaton її виправляє.
 */
class NaiveAutomatonBugTest {

    /** Простіші приклади з умови працюють і в початковій реалізації. */
    @ParameterizedTest
    @MethodSource("simpleCases")
    void naiveAutomatonWorksOnSimpleCases(String input, State expected) {
        assertEquals(expected, NaiveTestAutomaton.run(input));
    }

    static Stream<Arguments> simpleCases() {
        return Stream.of(
                Arguments.of("abcTESTabc", State.F),
                Arguments.of("abcTES", State.THREE),
                Arguments.of("TEST", State.F),
                Arguments.of("", State.S));
    }

    /** Рядки, що МІСТЯТЬ "TEST", але початковий автомат до F не доходить. */
    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TETEST", "TTTTEST", "xTTEST", "abcTTESTabc", "TTESTT"})
    void naiveAutomatonMissesWordTest(String input) {
        assertTrue(input.contains("TEST"), "перевірка тестових даних");
        assertNotEquals(State.F, NaiveTestAutomaton.run(input));   // помилка початкової реалізації
        assertEquals(State.F, TestAutomaton.run(input));            // виправлена реалізація
    }

    /** У якому саме стані «застряг» початковий автомат. */
    @ParameterizedTest
    @MethodSource("naiveFinalStates")
    void naiveAutomatonGetsStuck(String input, State naiveState) {
        assertEquals(naiveState, NaiveTestAutomaton.run(input));
    }

    static Stream<Arguments> naiveFinalStates() {
        return Stream.of(
                Arguments.of("TTEST", State.ONE),
                Arguments.of("TETEST", State.ONE),
                Arguments.of("TTTTEST", State.ONE),
                Arguments.of("abcTTESTabc", State.S),
                Arguments.of("TTESTT", State.S));
    }

    /** Початковий автомат ніколи не дає хибного F (помилка лише в пропуску слова), а помилок у нього багато. */
    @Test
    void naiveAutomatonOnlyMissesAndNeverFalselyAccepts() {
        char[] alphabet = {'T', 'E', 'S', 'x'};
        int[] misses = {0};
        for (int length = 0; length <= 7; length++) {
            collect("", length, alphabet, misses);
        }
        assertTrue(misses[0] > 0);
        assertEquals(56, misses[0]);   // 1 (довжина 5) + 8 (довжина 6) + 47 (довжина 7)
    }

    private static void collect(String prefix, int length, char[] alphabet, int[] misses) {
        if (prefix.length() == length) {
            boolean naive = NaiveTestAutomaton.run(prefix) == State.F;
            boolean fixed = TestAutomaton.run(prefix) == State.F;
            if (naive) {
                assertTrue(fixed, "хибне F: " + prefix);
            }
            if (fixed && !naive) {
                misses[0]++;
            }
            return;
        }
        for (char c : alphabet) {
            collect(prefix + c, length, alphabet, misses);
        }
    }
}
