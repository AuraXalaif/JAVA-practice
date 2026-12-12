public class Visualizer {
    public static void triggerZeroDivisionCollapse() {
        System.out.println("\n[СИСТЕМА]: ВИЯВЛЕНО ДІЛЕННЯ НА НУЛЬ! ЗАПУСК КВАНТОВОГО КОЛАПСУ...");
        try {
            String[] zeroRain = {
                "        0        0        0        ",
                "   0       0         0        0    ",
                "  00000000000000000000000000000000 ",
                "  !!! 0 DETECTED: INFINITE LOOP !!!",
                "  0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0 0"
            };
            for (int frame = 0; frame < 15; frame++) {
                for (String line : zeroRain) System.out.println("  " + " ".repeat(frame % 5) + line);
                Thread.sleep(150);
            }
            System.err.println("\n Eror: колапс простору-часу.");
        } catch (InterruptedException ignored) {}
    }
}