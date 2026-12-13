package fsm;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/** Функціональні тести виправленого автомата TestAutomaton (параметризовані). */
class TestAutomatonTest {

    // ---------- кінцевий стан для різних рядків ----------
    static Stream<Arguments> finalStates() {
        return Stream.of(
                // приклади з умови завдання
                Arguments.of("abcTESTabc", State.F),
                Arguments.of("abcTES", State.THREE),
                // порожній рядок і рядки без слова
                Arguments.of("", State.S),
                Arguments.of("abc", State.S),
                Arguments.of("TEXT", State.ONE),     // остання T може бути початком слова
                // проміжні стани
                Arguments.of("T", State.ONE),
                Arguments.of("TE", State.TWO),
                Arguments.of("TES", State.THREE),
                Arguments.of("abcT", State.ONE),
                Arguments.of("xTE", State.TWO),
                // слово знайдено
                Arguments.of("TEST", State.F),
                Arguments.of("xxxTEST", State.F),
                Arguments.of("TESTxxx", State.F),
                Arguments.of(" TEST ", State.F),
                Arguments.of("TEST123", State.F),
                // F – поглинаючий стан
                Arguments.of("TESTTEST", State.F),
                Arguments.of("TESTEST", State.F),
                // регістр враховується
                Arguments.of("test", State.S),
                Arguments.of("TeSt", State.S),
                // слово розбите іншими символами – не знайдено
                Arguments.of("TEEST", State.ONE),
                Arguments.of("T E S T", State.ONE),
                Arguments.of("TSET", State.ONE)
        );
    }

    @ParameterizedTest
    @MethodSource("finalStates")
    void returnsExpectedFinalState(String input, State expected) {
        assertEquals(expected, TestAutomaton.run(input));
    }

    // ---------- рядки зі словом TEST: автомат має дійти до F ----------
    @ParameterizedTest
    @ValueSource(strings = {
            "TEST", "abcTESTabc", "TESTEST", "TESTT", "ETEST", "xTEST",
            "TEXTEST", "TEETEST", "TESSTEST"
    })
    void acceptsStringsContainingTest(String input) {
        assertTrue(input.contains("TEST"), "перевірка тестових даних");
        assertEquals(State.F, TestAutomaton.run(input));
        assertTrue(TestAutomaton.contains(input));
    }

    // ---------- рядки без слова TEST: F недосяжний ----------
    @ParameterizedTest
    @ValueSource(strings = {"", "T", "TE", "TES", "abc", "TEXT", "test", "TeSt", "TSET", "ESTT", "TES T", "TEEST", "TESX"})
    void rejectsStringsWithoutTest(String input) {
        assertFalse(input.contains("TEST"), "перевірка тестових даних");
        assertTrue(TestAutomaton.run(input) != State.F);
        assertFalse(TestAutomaton.contains(input));
    }

    // ---------- завдання 3*: рядки, де початок слова збігається з "хибним" символом T ----------
    @ParameterizedTest
    @ValueSource(strings = {"TTEST", "TETEST", "TTTTEST", "xTTEST", "abcTTESTabc", "TTESTT", "TTEETEST", "TESTTEST"})
    void acceptsStringsWhereMismatchedSymbolStartsNewMatch(String input) {
        assertTrue(input.contains("TEST"), "перевірка тестових даних");
        assertEquals(State.F, TestAutomaton.run(input));
    }

    // ---------- після F автомат не виходить зі стану, що б не йшло далі ----------
    @ParameterizedTest
    @ValueSource(strings = {"a", "T", "E", "S", "TEST", "xyz", "TTEST", "!"})
    void finalStateIsAbsorbing(String suffix) {
        assertEquals(State.F, TestAutomaton.run("TEST" + suffix));
    }

    // ---------- кордони та помилкові дані ----------
    @Test
    void nullInputIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> TestAutomaton.run(null));
    }

    @Test
    void stateLabelsMatchTheTask() {
        assertEquals("S", State.S.toString());
        assertEquals("1", State.ONE.toString());
        assertEquals("2", State.TWO.toString());
        assertEquals("3", State.THREE.toString());
        assertEquals("F", State.F.toString());
    }

    // ---------- вичерпна перевірка: автомат ≡ String.contains("TEST") для всіх коротких рядків ----------
    @Test
    void agreesWithStringContainsForAllShortStrings() {
        char[] alphabet = {'T', 'E', 'S', 'x'};
        int checked = 0;
        for (int length = 0; length <= 8; length++) {
            checked += checkAll("", length, alphabet);
        }
        assertEquals(87381, checked);   // 4^0 + 4^1 + ... + 4^8
    }

    private static int checkAll(String prefix, int length, char[] alphabet) {
        if (prefix.length() == length) {
            assertEquals(prefix.contains("TEST"), TestAutomaton.contains(prefix), "рядок: " + prefix);
            return 1;
        }
        int count = 0;
        for (char c : alphabet) {
            count += checkAll(prefix + c, length, alphabet);
        }
        return count;
    }
}
