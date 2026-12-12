import java.util.ArrayList;
import java.util.List;

public class Order {
    private static int idCounter = 1;
    private int id;
    private List<Product> products;
    private double totalPrice;
    private String status;

    public Order(Cart cart) {
        this.id = idCounter++;
        this.products = new ArrayList<>(cart.getProducts());
        this.totalPrice = cart.getTotalPrice();
        this.status = "Нове";
    }

    public int getId() { return id; }
    public List<Product> getProducts() { return products; }
    public double getTotalPrice() { return totalPrice; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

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