package shop.processing;

import shop.model.Order;
import shop.model.OrderStatus;
import shop.model.Product;
import shop.model.exception.InvalidOrderException;
import shop.model.exception.UnsupportedProductTypeException;
import shop.model.validation.PriceValidator;

import java.math.BigDecimal;
import java.util.Objects;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

/**
 * Узагальнений процесор замовлень. {@code T extends Product} — обмеження: система обробляє лише Product та його підтипи.
 * Поведінка задається лямбда-виразами / посиланнями на методи:
 * <ul>
 *   <li>validator — Predicate: чи допустиме замовлення;</li>
 *   <li>pricing — Function: розрахунок підсумкової ціни (знижки, ПДВ);</li>
 *   <li>afterProcess — Consumer: дія після успішної обробки (аудит, лог).</li>
 * </ul>
 */
public class OrderProcessor<T extends Product> {

    private final Class<T> productType;
    private final Predicate<Order<T>> validator;
    private final Function<Order<T>, BigDecimal> pricing;
    private final Consumer<Order<? extends Product>> afterProcess;

    public OrderProcessor(Class<T> productType,
                          Predicate<Order<T>> validator,
                          Function<Order<T>, BigDecimal> pricing,
                          Consumer<Order<? extends Product>> afterProcess) {
        this.productType = Objects.requireNonNull(productType);
        this.validator = Objects.requireNonNull(validator);
        this.pricing = Objects.requireNonNull(pricing);
        this.afterProcess = Objects.requireNonNull(afterProcess);
    }

    public Class<T> getProductType() {
        return productType;
    }

    /** Чи підтримує цей процесор товар. */
    public boolean supports(Product product) {
        return productType.isInstance(product);
    }

    /**
     * Обробляє замовлення.
     *
     * @throws UnsupportedProductTypeException якщо тип товару не відповідає T (виняток, специфічний для узагальнень)
     * @throws InvalidOrderException           якщо замовлення не пройшло перевірку
     */
    public ProcessingResult process(Order<? extends Product> order)
            throws InvalidOrderException {
        Order<T> typed = checkedCast(order);

        if (!validator.test(typed)) {
            typed.setStatus(OrderStatus.FAILED);
            throw new InvalidOrderException("Замовлення " + typed.getId().substring(0, 8)
                    + " не пройшло перевірку для категорії " + typed.getProduct().category());
        }

        typed.setStatus(OrderStatus.PROCESSING);
        BigDecimal finalPrice = PriceValidator.requirePositive(pricing.apply(typed));
        typed.setStatus(OrderStatus.COMPLETED);
        afterProcess.accept(typed);
        return new ProcessingResult(typed.getId(), finalPrice, Thread.currentThread().getName());
    }

    /**
     * Через стирання типів Order&lt;Clothing&gt; та Order&lt;Electronics&gt; в runtime — той самий клас Order,
     * тому компілятор не захистить від «забруднення купи». Перевіряємо тип товару вручну через Class&lt;T&gt;.
     */
    @SuppressWarnings("unchecked")
    private Order<T> checkedCast(Order<? extends Product> order) throws UnsupportedProductTypeException {
        if (!productType.isInstance(order.getProduct())) {
            throw new UnsupportedProductTypeException(productType, order.getProduct().getClass());
        }
        return (Order<T>) order;
    }
}
