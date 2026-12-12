import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InputParsingTest {

    @Test
    void validNumberIsParsed() throws InvalidInputException {
        assertEquals(3.5, Main.parseNumber("3.5"), 1e-9);
        assertEquals(-2.0, Main.parseNumber("  -2  "), 1e-9);
    }

    @Test
    void commaIsAcceptedAsDecimalSeparator() throws InvalidInputException {
        assertEquals(1.5, Main.parseNumber("1,5"), 1e-9);
    }

    @Test
    void stringInsteadOfNumberThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> Main.parseNumber("abc"));
        assertThrows(InvalidInputException.class, () -> Main.parseNumber("12abc"));
    }

    @Test
    void emptyInputThrowsInvalidInputException() {
        assertThrows(InvalidInputException.class, () -> Main.parseNumber(""));
        assertThrows(InvalidInputException.class, () -> Main.parseNumber(null));
    }
}
