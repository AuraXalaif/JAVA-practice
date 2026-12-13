package fsm;

/**
 * Скінченний автомат, що розпізнає наявність слова "TEST" (регістр враховується) у вхідному рядку.
 * <p>
 * Автомат читає рядок по одному символу й змінює стан за таблицею переходів:
 * <pre>
 *   S --T--> 1 --E--> 2 --S--> 3 --T--> F --*--> F
 * </pre>
 * При неспівпадінні символу автомат повертається не завжди в S: якщо поточний символ є 'T',
 * він може бути початком нового входження слова, тому перехід іде в стан 1 (як у алгоритмі Кнута-Морріса-Пратта).
 * Це виправлення помилки з завдання 3*.
 * Кінцевий стан F поглинаючий: після знаходження "TEST" автомат з нього не виходить.
 */
public final class TestAutomaton {

    private TestAutomaton() {}

    /** Повертає кінцевий стан автомата після обробки всього рядка. F – слово "TEST" було знайдено. */
    public static State run(String input) {
        if (input == null) {
            throw new IllegalArgumentException("Вхідний рядок не може бути null");
        }
        State state = State.S;
        for (int i = 0; i < input.length() && state != State.F; i++) {
            state = next(state, input.charAt(i));
        }
        return state;
    }

    /** true, якщо рядок містить слово "TEST". */
    public static boolean contains(String input) {
        return run(input) == State.F;
    }

    /** Функція переходів автомата. */
    static State next(State state, char c) {
        return switch (state) {
            case S -> c == 'T' ? State.ONE : State.S;
            case ONE -> c == 'E' ? State.TWO : restart(c);
            case TWO -> c == 'S' ? State.THREE : restart(c);
            case THREE -> c == 'T' ? State.F : restart(c);
            case F -> State.F;
        };
    }

    /** Неспівпадіння: якщо символ 'T' – він може починати нове входження "TEST", інакше повертаємось у S. */
    private static State restart(char c) {
        return c == 'T' ? State.ONE : State.S;
    }
}
