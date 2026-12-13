package shop.storage;

import shop.storage.internal.InMemoryOrderRepository;

/** Єдина точка створення сховища (фабрика). Реалізація прихована в неекспортованому пакеті. */
public final class OrderRepositories {

    private OrderRepositories() {}

    public static OrderRepository inMemory() {
        return new InMemoryOrderRepository();
    }
}
