package shop.model;

import lombok.Builder;
import lombok.Getter;
import lombok.ToString;

import java.math.BigDecimal;

/** Одяг. Об'єкти створюються через Lombok-білдер: {@code Clothing.builder()...build()}. */
@Getter
@ToString
public class Clothing extends Product {

    private final String size;
    private final String color;

    @Builder
    public Clothing(String id, String name, BigDecimal price, String size, String color) {
        super(id, name, price);
        this.size = size;
        this.color = color;
    }

    @Override
    public String category() {
        return "Clothing";
    }
}
