package shop.model;

import shop.model.exception.InvalidOrderException;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

/**
 * Замовлення на товар типу T. Узагальнення обмежене: T має бути Product або його підтипом.
 * Статус зберігається в AtomicReference, тому безпечний для багатопотокового доступу.
 */
public final class Order<T extends Product> {

    private final String id = UUID.randomUUID().toString();
    private final String customer;
    private final T product;
    private final int quantity;
    private final Instant createdAt = Instant.now();
    private final AtomicReference<OrderStatus> status = new AtomicReference<>(OrderStatus.NEW);

    public Order(String customer, T product, int quantity) throws InvalidOrderException {
        if (customer == null || customer.isBlank()) {
            throw new InvalidOrderException("Ім'я клієнта не може бути порожнім");
        }
        if (quantity <= 0) {
            throw new InvalidOrderException("Кількість має бути більшою за нуль, отримано: " + quantity);
        }
        this.customer = customer;
        this.product = Objects.requireNonNull(product, "product");
        this.quantity = quantity;
    }

    public String getId() { return id; }
    public String getCustomer() { return customer; }
    public T getProduct() { return product; }
    public int getQuantity() { return quantity; }
    public Instant getCreatedAt() { return createdAt; }
    public OrderStatus getStatus() { return status.get(); }
    public void setStatus(OrderStatus newStatus) { status.set(Objects.requireNonNull(newStatus)); }

    /** Повна вартість замовлення без знижок. */
    public BigDecimal total() {
        return product.getPrice().multiply(BigDecimal.valueOf(quantity));
    }

    @Override
    public String toString() {
        return "Order{" + id.substring(0, 8) + ", " + customer + ", " + product.getName()
                + " x" + quantity + ", " + status.get() + "}";
    }
}
