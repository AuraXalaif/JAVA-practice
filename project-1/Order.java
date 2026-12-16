import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

/**
 * Замовлення.
 * @Getter генерує гетери для всіх полів, @Setter — сетер лише для статусу
 * (id, товари й сума після оформлення не змінюються).
 */
@Getter
public class Order {
    private static int idCounter = 1;

    private final int id;
    private final List<Product> products;
    private final double totalPrice;
    @Setter
    private String status;

    public Order(Cart cart) {
        this.id = idCounter++;
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Замовлення #").append(id).append(":\n");
        for (Product p : products) {
            sb.append(" - ").append(p.getName()).append(" (").append(p.getPrice()).append(" грн)\n");
        }
        sb.append(String.format("Загальна вартість: %.2f\n", totalPrice));
        sb.append("Статус: ").append(status);
        return sb.toString();
    }
}
