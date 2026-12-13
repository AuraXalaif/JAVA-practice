package fsm;

import java.util.Scanner;

/** Консольний запуск: вводьте рядки, програма виводить кінцевий стан автомата. Вихід – команда "exit". */
public class Main {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Автомат для пошуку слова \"TEST\". Введіть рядок (exit – вихід):");
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                if (line.equals("exit")) {
                    break;
                }
                State result = TestAutomaton.run(line);
                System.out.println("\"" + line + "\" -> " + result
                        + (result == State.F ? "   (слово TEST знайдено)" : "   (слово TEST не знайдено)"));
            }
        }
    }
}
