import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Товар магазину.
 * @Data генерує гетери, сетери, equals() і hashCode();
 * @AllArgsConstructor генерує конструктор Product(id, name, price, description, category).
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    private int id;
    private String name;
    private double price;
    private String description;
    private Category category;

    @Override
    public String toString() {
        return String.format("Товар{id=%d, назва='%s', ціна=%.2f, опис='%s', категорія='%s'}",
                id, name, price, description, category.getName());
    }
}
