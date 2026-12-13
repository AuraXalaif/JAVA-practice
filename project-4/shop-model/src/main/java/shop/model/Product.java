package shop.model;

import lombok.Getter;
import shop.model.validation.PriceValidator;

import java.math.BigDecimal;
import java.util.Objects;

/** Базовий тип товару. Усі узагальнення системи обмежені цим типом: {@code <T extends Product>}. */
@Getter
public abstract class Product {

    private final String id;
    private final String name;
    private final BigDecimal price;

    protected Product(String id, String name, BigDecimal price) {
        this.id = Objects.requireNonNull(id, "id не може бути null");
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Назва товару не може бути порожньою");
        }
        this.name = name;
        this.price = PriceValidator.requirePositive(price);
    }

    /** Категорія товару (для звітів). */
    public abstract String category();
}
