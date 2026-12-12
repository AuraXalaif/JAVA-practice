import java.util.ArrayList;
import java.util.List;

public class Cart {
    private List<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
    }

    // Удаление первого найденного товара по ID (Самостоятельная работа)
    public boolean removeProductById(int id) {
        for (Product p : products) {
            if (p.getId() == id) {
                products.remove(p);
                return true;
            }
        }
        return false;
    }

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
            sb.append(p.toString()).append("\n");
        }
        sb.append(String.format("Загальна вартість: %.2f", getTotalPrice()));
        return sb.toString();
    }
}