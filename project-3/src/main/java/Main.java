import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("==========================================================");
        System.out.println("   🌌 ІНСТАЛЯЦІЯ АСТРОІНЖЕНЕРНОЇ ФІЗИКИ (NEXUS) 🌌   ");
        System.out.println("==========================================================");

        while (true) {
            System.out.println("\n----------------------------------------------------------");
            System.out.println("Базові:    [+, -, *, /, sqrt]");
            System.out.println("Фізика:    [schwarzschild, higgs, dilation, hawking, planck, mass, heisenberg]");
            System.out.println("Орбіта:    [escape, period, visviva]");
            System.out.println("Топологія: [mobius, 3dwave, tesseract, sphere]");
            System.out.println("Логіка:    [turing]");
            System.out.println("Nexus Eng: [warp, zeropoint, shkadov]");
            System.out.println("Системні:  [exit]");
            System.out.print("Команда: ");

            String op = scanner.nextLine().trim().toLowerCase();

            if (op.equals("exit") || op.equals("quit")) {
                System.out.println("\n[SYSTEM]: Завершення роботи ядра. До зустрічі в континуумі!");
                break;
            }

            try {
                switch (op) {
                    // --- ОРБІТАЛЬНА МЕХАНІКА ---
                    case "escape" -> {
                        System.out.print("Введіть масу планети (кг) та її радіус (м) через Enter:\n");
                        double v = OrbitalMechanics.calculateEscapeVelocity(readNumber(scanner), readNumber(scanner));
                        System.out.println("Друга космічна швидкість: " + formatSci(v) + " м/с");
                    }
                    case "period" -> {
                        System.out.print("Введіть масу центрального тіла (кг) та велику піввісь орбіти (м) через Enter:\n");
                        double p = OrbitalMechanics.calculateOrbitalPeriod(readNumber(scanner), readNumber(scanner));
                        System.out.println("Орбітальний період: " + formatSci(p) + " с");
                    }
                    case "visviva" -> {
                        System.out.print("Введіть масу зорі/планети (кг), поточний радіус (м) та велику піввісь (м) через Enter:\n");
                        double v = OrbitalMechanics.calculateVisVivaVelocity(readNumber(scanner), readNumber(scanner), readNumber(scanner));
                        System.out.println("Поточна орбітальна швидкість: " + formatSci(v) + " м/с");
                    }

                    // --- БАЗОВА МАТЕМАТИКА ---
                    case "+", "-", "*", "/" -> {
                        System.out.print("Введіть перше число: ");
                        double a = readNumber(scanner);
                        System.out.print("Введіть друге число: ");
                        double b = readNumber(scanner);
                        switch (op) {
                            case "+" -> System.out.println("Результат: " + formatSci(Calculator.add(a, b)));
                            case "-" -> System.out.println("Результат: " + formatSci(Calculator.subtract(a, b)));
                            case "*" -> System.out.println("Результат: " + formatSci(Calculator.multiply(a, b)));
                            case "/" -> System.out.println("Результат: " + formatSci(Calculator.divide(a, b)));
                        }
                    }
                    case "sqrt" -> {
                        System.out.print("Введіть число: ");
                        System.out.println("Результат: " + formatSci(Calculator.squareRoot(readNumber(scanner))));
                    }

                    // --- КВАНТОВА ФІЗИКА ---
                    case "schwarzschild" -> {
                        System.out.print("Введіть масу (кг): ");
                        double r = QuantumPhysics.calculateSchwarzschildRadius(readNumber(scanner));
                        System.out.println("Радіус Шварцшильда: " + formatSci(r) + " м");
                    }
                    case "higgs" -> {
                        System.out.print("Введіть поле Фіггса (phi) та константу (lambda) через Enter:\n");
                        double pot = QuantumPhysics.calculateHiggsPotential(readNumber(scanner), readNumber(scanner));
                        System.out.println("Потенціал Гіггса: " + formatSci(pot));
                    }
                    case "dilation" -> {
                        System.out.print("Введіть базовий час (с), масу (кг) та радіус (м) через Enter:\n");
                        double t = QuantumPhysics.calculateTimeDilation(readNumber(scanner), readNumber(scanner), readNumber(scanner));
                        System.out.println("Уповільнений час: " + formatSci(t) + " с");
                    }
                    case "hawking" -> {
                        System.out.print("Введіть масу чорної діри (кг): ");
                        double temp = QuantumPhysics.calculateHawkingTemperature(readNumber(scanner));
                        System.out.println("Температура Хокінга: " + formatSci(temp) + " К");
                    }
                    case "planck" -> {
                        System.out.print("Введіть довжину (м): ");
                        System.out.println(QuantumPhysics.checkPlanckLimit(readNumber(scanner)));
                    }
                    case "mass" -> {
                        System.out.print("Введіть масу спокою (кг) та швидкість (м/с) через Enter:\n");
                        double m = QuantumPhysics.calculateRelativisticMass(readNumber(scanner), readNumber(scanner));
                        System.out.println("Релятивістська маса: " + formatSci(m) + " кг");
                    }
                    case "heisenberg" -> {
                        System.out.print("Введіть точність вимірювання координати Δx (м): ");
                        double dp = QuantumPhysics.calculateHeisenbergUncertainty(readNumber(scanner));
                        System.out.println("Мінімальна невизначеність імпульсу Δp: " + formatSci(dp) + " кг·м/с");
                    }

                    // --- ТОПОЛОГІЯ ТА ГЕОМЕТРІЯ ---
                    case "mobius" -> {
                        System.out.print("Введіть координати u та v через Enter:\n");
                        double shift = Topology.calculateMobiusTemporalShift(readNumber(scanner), readNumber(scanner));
                        System.out.println("Зсув: " + formatSci(shift));
                    }
                    case "sphere" -> {
                        System.out.print("Введіть три кути трикутника через Enter:\n");
                        double excess = Topology.calculateSphericalExcess(readNumber(scanner), readNumber(scanner), readNumber(scanner));
                        System.out.println("Сферичний надлишок: " + formatSci(excess) + " градусів");
                    }
                    case "3dwave", "tesseract" -> {
                        HyperGeometry.showWindow(op);
                        System.out.println("[ВІЗУАЛІЗАЦІЯ]: Вікно відкрито.");
                    }

                    // --- ЛОГІКА ТЬЮРИНГА ---
                    case "turing" -> {
                        System.out.print("Введіть число для перевірки стрічки: ");
                        boolean accept = TuringMachine.executeParityCheck((int) readNumber(scanner));
                        System.out.println("Стан парності: " + (accept ? "ACCEPT (Парне)" : "REJECT (Непарне)"));
                    }

                    // --- NEXUS ENGINEERING (ХАРД-САЙНС) ---
                    case "warp" -> {
                        System.out.print("Введіть множник швидкості світла (напр. 2.0) та радіус бульбашки (м) через Enter:\n");
                        double energy = NexusEngineering.calculateWarpEnergyRequirements(readNumber(scanner), readNumber(scanner));
                        System.out.println("Потрібно негативної енергії: " + formatSci(energy) + " Дж");
                    }
                    case "zeropoint" -> {
                        System.out.print("Введіть напруженість поля утримання та об'єм вакууму через Enter:\n");
                        double energy = NexusEngineering.extractZeroPointEnergy(readNumber(scanner), readNumber(scanner));
                        System.out.println("Витягнуто енергії вакууму: " + formatSci(energy) + " Дж");
                    }
                    case "shkadov" -> {
                        System.out.print("Введіть світність зорі (Вт) та відсоток покриття дзеркалами (1-99) через Enter:\n");
                        double thrust = NexusEngineering.calculateStellarEngineThrust(readNumber(scanner), readNumber(scanner));
                        System.out.println("Зоряний рушій Шкадова активний. Тяга: " + formatSci(thrust) + " Н");
                    }

                    default -> throw new InvalidInputException("Невідома операція континууму!");
                }
            } catch (ArithmeticException e) {
                System.err.println("[АРИФМЕТИЧНА ПОМИЛКА]: " + e.getMessage());
            } catch (InvalidInputException e) {
                System.err.println("[НЕКОРЕКТНІ ДАНІ]: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("[ПОМИЛКА]: " + e.getMessage());
            } finally {
                System.out.println("[SYSTEM]: Обробку запиту завершено.");
            }
        }
        scanner.close();
    }

    // --- БЕЗПЕЧНЕ ЧИТАННЯ ЧИСЕЛ ---
    private static double readNumber(Scanner scanner) {
        while (true) {
            try {
                return parseNumber(scanner.nextLine());
            } catch (InvalidInputException e) {
                System.out.print("[ПОМИЛКА]: " + e.getMessage() + " Введіть число: ");
            }
        }
    }

    // Перетворює рядок на число; для некоректного вводу (літери, порожній рядок) кидає InvalidInputException
    static double parseNumber(String text) throws InvalidInputException {
        if (text == null || text.trim().isEmpty()) {
            throw new InvalidInputException("Порожній ввід.");
        }
        try {
            return Double.parseDouble(text.trim().replace(',', '.'));
        } catch (NumberFormatException e) {
            throw new InvalidInputException("Невірний формат: \"" + text.trim() + "\" не є числом.");
        }
    }

    // --- НАУКОВЕ ФОРМАТУВАННЯ ВИВОДУ ---
    private static String formatSci(double value) {
        if (Double.isNaN(value) || Double.isInfinite(value)) {
            return String.valueOf(value);
        }
        if (Math.abs(value) >= 1e4 || (Math.abs(value) < 1e-3 && value != 0)) {
            return String.format("%.4e", value);
        }
        return String.format("%.4f", value);
    }
}