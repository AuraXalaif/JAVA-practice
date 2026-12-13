package shop.storage.internal;

import shop.model.Order;
import shop.model.Product;
import shop.storage.OrderRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/** Потокобезпечна реалізація на ConcurrentHashMap. Недоступна за межами модуля shop.storage. */
public class InMemoryOrderRepository implements OrderRepository {

    private final Map<String, Order<? extends Product>> store = new ConcurrentHashMap<>();

    @Override
    public void save(Order<? extends Product> order) {
        store.put(order.getId(), order);
    }

    @Override
    public Optional<Order<? extends Product>> findById(String id) {
        return Optional.ofNullable(store.get(id));
    }

    @Override
    public List<Order<? extends Product>> findAll() {
        return new ArrayList<>(store.values());
    }

    @Override
    public <T extends Product> List<Order<T>> findByProductType(Class<T> type) {
        List<Order<T>> result = new ArrayList<>();
        for (Order<? extends Product> order : store.values()) {
            if (type.isInstance(order.getProduct())) {          // перевірка типу в runtime (стирання типів)
                @SuppressWarnings("unchecked")                   // безпечно: тип товару щойно перевірено
                Order<T> typed = (Order<T>) order;
                result.add(typed);
            }
        }
        return result;
    }

    @Override
    public int count() {
        return store.size();
    }
}
