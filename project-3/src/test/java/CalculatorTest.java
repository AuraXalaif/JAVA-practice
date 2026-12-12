import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void addSubtractMultiplyWork() {
        assertEquals(5.0, Calculator.add(2, 3), 1e-9);
        assertEquals(-1.0, Calculator.subtract(2, 3), 1e-9);
        assertEquals(6.0, Calculator.multiply(2, 3), 1e-9);
    }

    @Test
    void divideWorksForNormalValues() {
        assertEquals(2.5, Calculator.divide(5, 2), 1e-9);
    }

    @Test
    void divideByZeroThrowsArithmeticException() {
        ArithmeticException ex = assertThrows(ArithmeticException.class, () -> Calculator.divide(10, 0));
        assertTrue(ex.getMessage().contains("нуль"));
    }

    @Test
    void squareRootOfPositiveNumber() throws InvalidInputException {
        assertEquals(4.0, Calculator.squareRoot(16), 1e-9);
    }

    @Test
    void squareRootOfNegativeThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> Calculator.squareRoot(-4));
    }
}
