package fsm;

/**
 * Початкова реалізація «один в один» за діаграмою з умови завдання.
 * УВАГА: містить помилку – при неспівпадінні символу автомат завжди повертається в S,
 * навіть якщо цей символ сам є 'T', тобто початком нового входження слова. Через це, наприклад,
 * рядок "TTEST" містить "TEST", але автомат не доходить до стану F (завдання 3*).
 * Залишена для документування помилки й тестів; для роботи використовуйте {@link TestAutomaton}.
 */
public final class NaiveTestAutomaton {

    private NaiveTestAutomaton() {}

    public static State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }
        State state = State.S;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            state = switch (state) {
                case S -> c == 'T' ? State.ONE : State.S;
                case ONE -> c == 'E' ? State.TWO : State.S;        // !E -> S  (символ 'T' втрачається)
                case TWO -> c == 'S' ? State.THREE : State.S;      // !S -> S
                case THREE -> c == 'T' ? State.F : State.S;        // !T -> S
                case F -> State.F;                                  // * -> F
            };
        }
        return state;
    }
}
