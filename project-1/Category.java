import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Категорія товару.
 * @Data генерує гетери, сетери, equals() і hashCode();
 * @AllArgsConstructor / @NoArgsConstructor генерують конструктори.
 * toString() перевизначено вручну, щоб виводилась лише назва.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Category {
    private int id;
    private String name;

    @Override
    public String toString() {
        return name;
    }
}
