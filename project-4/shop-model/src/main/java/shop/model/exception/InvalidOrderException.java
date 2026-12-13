package shop.model.exception;

/** Некоректне замовлення (перевірюваний виняток). */
public class InvalidOrderException extends Exception {
    private static final long serialVersionUID = 1L;
    public InvalidOrderException(String message) {
        super(message);
    }

    public InvalidOrderException(String message, Throwable cause) {
        super(message, cause);
    }
}
