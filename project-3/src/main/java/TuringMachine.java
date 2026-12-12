public class TuringMachine {
    public static boolean executeParityCheck(int value) {
        char[] tape = Integer.toBinaryString(Math.abs(value)).toCharArray();
        int head = 0;
        String state = "q0";
        while (!state.equals("qHalt") && head < tape.length) {
            char symbol = tape[head++];
            if (state.equals("q0")) { state = (symbol == '1') ? "q1" : "q0"; }
            else if (state.equals("q1")) { state = (symbol == '1') ? "q0" : "q1"; }
        }
        return state.equals("q0");
    }
}