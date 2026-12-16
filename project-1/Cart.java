import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

/** Кошик покупця. */
@NoArgsConstructor
public class Cart {
    private final List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    /** Видаляє перший знайдений товар за ID (самостійна робота). */
    public boolean removeProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                return true;
            }
        }
        return false;
    }

    /** Повертає копію списку, щоб кошик не можна було змінити ззовні (гетер написано вручну). */
    public List<Product> getProducts() {
        return new ArrayList<>(products);
    }

    public double getTotalPrice() {
        double total = 0;
        for (Product p : products) {
            total += p.getPrice();
        }
        return total;
    }

    public void clear() {
        products.clear();
    }

    @Override
    public String toString() {
        if (products.isEmpty()) {
            return "Кошик порожній.";
        }
        StringBuilder sb = new StringBuilder("Кошик містить:\n");
        for (Product p : products) {
            sb.append(p).append("\n");
        }
        sb.append(String.format("Загальна вартість: %.2f", getTotalPrice()));
        return sb.toString();
    }
}
