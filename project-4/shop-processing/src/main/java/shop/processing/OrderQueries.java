package shop.processing;

import shop.model.Order;
import shop.model.Product;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.TreeMap;
import java.util.stream.Collectors;

/** Запити до списків замовлень: stream API, лямбди, посилання на методи, wildcard-узагальнення. */
public final class OrderQueries {

    private OrderQueries() {}

    /** Фільтрація за типом товару (T extends Product). */
    public static <T extends Product> List<Order<T>> filterByType(
            Collection<? extends Order<? extends Product>> orders, Class<T> type) {
        return orders.stream()
                .filter(o -> type.isInstance(o.getProduct()))      // лямбда
                .map(o -> OrderQueries.<T>castOrder(o))
                .collect(Collectors.toList());
    }

    /** Загальна виручка: посилання на методи Order::total та BigDecimal::add. */
    public static BigDecimal totalRevenue(Collection<? extends Order<? extends Product>> orders) {
        return orders.stream()
                .map(Order::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    /** Виручка за категоріями. */
    public static Map<String, BigDecimal> revenueByCategory(Collection<? extends Order<? extends Product>> orders) {
        return orders.stream().collect(Collectors.groupingBy(
                o -> o.getProduct().category(),
                TreeMap::new,
                Collectors.mapping(Order::total, Collectors.reducing(BigDecimal.ZERO, BigDecimal::add))));
    }

    /** Найдорожче замовлення зі списку. */
    public static <T extends Product> Optional<Order<T>> mostExpensive(List<Order<T>> orders) {
        return orders.stream().max(Comparator.comparing(Order::total));
    }

    @SuppressWarnings("unchecked")
    private static <T extends Product> Order<T> castOrder(Order<? extends Product> order) {
        return (Order<T>) order;   // тип товару вже перевірено у filter
    }
}
