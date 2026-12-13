package shop.storage;

import shop.model.Order;
import shop.model.Product;

import java.util.List;
import java.util.Optional;

/** Сховище замовлень. Методи безпечні для виклику з кількох потоків. */
public interface OrderRepository {

    void save(Order<? extends Product> order);

    Optional<Order<? extends Product>> findById(String id);

    List<Order<? extends Product>> findAll();

    /** Узагальнений метод: повертає замовлення лише на товари типу T (або його підтипів). */
    <T extends Product> List<Order<T>> findByProductType(Class<T> type);

    int count();
}
