package shop.app;

import com.github.javafaker.Faker;
import shop.concurrency.OrderExecutor;
import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.OrderStatus;
import shop.model.Product;
import shop.model.exception.InvalidOrderException;
import shop.model.exception.UnsupportedProductTypeException;
import shop.processing.OrderQueries;
import shop.processing.ProcessingResult;
import shop.processing.Processors;
import shop.storage.OrderRepositories;
import shop.storage.OrderRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;

public class Main {

    private static final Faker FAKER = new Faker();

    public static void main(String[] args) throws Exception {
        OrderRepository repository = OrderRepositories.inMemory();

        // --- 1. Генеруємо замовлення за допомогою JavaFaker ---
        List<Order<? extends Product>> orders = new ArrayList<>();
        for (int i = 0; i < 12; i++) {
            orders.add(i % 2 == 0
                    ? order(randomElectronics(), FAKER.number().numberBetween(1, 6))
                    : order(randomClothing(), FAKER.number().numberBetween(1, 8)));
        }
        // навмисно некоректне замовлення: 15 одиниць електроніки (ліміт процесора — 10)
        orders.add(order(randomElectronics(), 15));

        System.out.println("=== Згенеровано замовлень: " + orders.size() + " ===");
        orders.forEach(System.out::println);                       // посилання на метод

        // --- 2. Багатопотокова обробка ---
        System.out.println("\n=== Обробка у 4 потоках ===");
        try (OrderExecutor executor = new OrderExecutor(4, repository)) {
            executor.register(Processors.electronics())
                    .register(Processors.clothing());

            List<CompletableFuture<ProcessingResult>> futures = executor.submitAll(orders);

            System.out.println("\n=== Результати ===");
            for (int i = 0; i < futures.size(); i++) {
                try {
                    ProcessingResult r = futures.get(i).join();
                    System.out.printf("#%02d OK    %s  ціна=%s  потік=%s%n", i + 1, r.orderId().substring(0, 8), r.finalPrice(), r.thread());
                } catch (CompletionException e) {
                    System.out.printf("#%02d ПОМИЛКА: %s%n", i + 1, e.getCause().getMessage());
                }
            }
            System.out.println("\nСтатистика: " + executor.stats());
        }

        // --- 3. Запити (stream API, лямбди, посилання на методи) ---
        System.out.println("\n=== Звіти ===");
        List<Order<? extends Product>> stored = repository.findAll();
        System.out.println("У сховищі замовлень: " + repository.count());
        System.out.println("Сума всіх замовлень (без ПДВ і знижок): " + OrderQueries.totalRevenue(stored));
        OrderQueries.revenueByCategory(stored)
                .forEach((category, sum) -> System.out.println("  " + category + ": " + sum));

        List<Order<Electronics>> electronics = repository.findByProductType(Electronics.class);
        System.out.println("Замовлень на електроніку: " + electronics.size());
        List<Order<Electronics>> completedElectronics = electronics.stream()
                .filter(o -> o.getStatus() == OrderStatus.COMPLETED)          // лямбда-фільтр
                .toList();
        OrderQueries.mostExpensive(completedElectronics)
                .ifPresent(o -> System.out.println("Найдорожче виконане (електроніка): " + o));
        System.out.println("Замовлень на одяг: " + OrderQueries.filterByType(stored, Clothing.class).size());

        // --- 4. Винятки, специфічні для узагальнень ---
        System.out.println("\n=== Обробка винятків ===");
        try {
            Order<Clothing> shirt = order(randomClothing(), 1);
            Processors.electronics().process(shirt);                // процесор для Electronics отримав одяг
        } catch (UnsupportedProductTypeException e) {
            System.out.println("UnsupportedProductTypeException: " + e.getMessage());
        } catch (InvalidOrderException e) {
            System.out.println("InvalidOrderException: " + e.getMessage());
        }

        try {
            order(randomClothing(), 0);                             // кількість 0
        } catch (InvalidOrderException e) {
            System.out.println("InvalidOrderException: " + e.getMessage());
        }
    }

    private static <T extends Product> Order<T> order(T product, int quantity) throws InvalidOrderException {
        return new Order<>(FAKER.name().fullName(), product, quantity);
    }

    /** Lombok @Builder + дані з JavaFaker. */
    private static Electronics randomElectronics() {
        return Electronics.builder()
                .id(UUID.randomUUID().toString())
                .name(FAKER.commerce().productName())
                .price(randomPrice(50, 2000))
                .brand(FAKER.company().name())
                .warrantyMonths(FAKER.number().numberBetween(6, 36))
                .build();
    }

    private static Clothing randomClothing() {
        return Clothing.builder()
                .id(UUID.randomUUID().toString())
                .name(FAKER.commerce().productName())
                .price(randomPrice(10, 300))
                .size(FAKER.options().option("S", "M", "L", "XL"))
                .color(FAKER.color().name())
                .build();
    }

    private static BigDecimal randomPrice(int min, int max) {
        return new BigDecimal(FAKER.commerce().price(min, max).replace(',', '.'));
    }
}
