package shop.model.exception;

/**
 * Виняток, специфічний для узагальнень: процесор {@code OrderProcessor<T>} отримав замовлення
 * на товар іншого типу (після стирання типів це можна перевірити лише в runtime через Class&lt;T&gt;).
 */
public class UnsupportedProductTypeException extends InvalidOrderException {
    private static final long serialVersionUID = 1L;

    private final Class<?> expected;
    private final Class<?> actual;

    public UnsupportedProductTypeException(Class<?> expected, Class<?> actual) {
        super("Процесор для " + expected.getSimpleName() + " не може обробити товар типу " + actual.getSimpleName());
        this.expected = expected;
        this.actual = actual;
    }

    public Class<?> getExpected() { return expected; }
    public Class<?> getActual() { return actual; }
}
