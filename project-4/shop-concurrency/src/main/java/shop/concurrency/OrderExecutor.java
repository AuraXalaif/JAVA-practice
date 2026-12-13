package shop.concurrency;

import shop.concurrency.internal.NamedThreadFactory;
import shop.model.Order;
import shop.model.Product;
import shop.model.exception.InvalidOrderException;
import shop.processing.OrderProcessor;
import shop.processing.ProcessingResult;
import shop.storage.OrderRepository;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/**
 * Багатопотокова обробка замовлень: пул потоків + CompletableFuture.
 * Для кожного замовлення підбирається процесор, що підтримує тип його товару.
 */
public final class OrderExecutor implements AutoCloseable {

    private final ExecutorService pool;
    private final OrderRepository repository;
    private final List<OrderProcessor<? extends Product>> processors = new CopyOnWriteArrayList<>();
    private final ProcessingStats stats = new ProcessingStats();

    public OrderExecutor(int threads, OrderRepository repository) {
        if (threads <= 0) {
            throw new IllegalArgumentException("Кількість потоків має бути додатною");
        }
        this.pool = Executors.newFixedThreadPool(threads, new NamedThreadFactory("order-worker"));
        this.repository = repository;
    }

    /** Реєструє процесор для певного типу товару. */
    public <T extends Product> OrderExecutor register(OrderProcessor<T> processor) {
        processors.add(processor);
        return this;
    }

    /** Ставить замовлення в чергу на асинхронну обробку. */
    public CompletableFuture<ProcessingResult> submit(Order<? extends Product> order) {
        repository.save(order);
        return CompletableFuture
                .supplyAsync(() -> handle(order), pool)
                .whenComplete((result, error) -> {
                    if (error == null) {
                        stats.recordSuccess(result.finalPrice());
                    } else {
                        stats.recordFailure();
                    }
                });
    }

    /** Відправляє всі замовлення й чекає завершення (помилки окремих замовлень не зупиняють решту). */
    public List<CompletableFuture<ProcessingResult>> submitAll(Collection<? extends Order<? extends Product>> orders) {
        List<CompletableFuture<ProcessingResult>> futures = new ArrayList<>();
        orders.forEach(order -> futures.add(submit(order)));       // лямбда-споживач
        CompletableFuture.allOf(futures.toArray(new CompletableFuture<?>[0]))
                .exceptionally(ex -> null)                          // чекаємо всі, навіть якщо частина впала
                .join();
        return futures;
    }

    public ProcessingStats stats() {
        return stats;
    }

    private ProcessingResult handle(Order<? extends Product> order) {
        OrderProcessor<? extends Product> processor = processors.stream()
                .filter(p -> p.supports(order.getProduct()))
                .findFirst()
                .orElseThrow(() -> new CompletionException(new InvalidOrderException(
                        "Немає процесора для товару " + order.getProduct().getClass().getSimpleName())));
        try {
            return processor.process(order);
        } catch (InvalidOrderException e) {
            throw new CompletionException(e);                       // перевірюваний виняток → у future
        }
    }

    @Override
    public void close() {
        pool.shutdown();
        try {
            if (!pool.awaitTermination(10, TimeUnit.SECONDS)) {
                pool.shutdownNow();
            }
        } catch (InterruptedException e) {
            pool.shutdownNow();
            Thread.currentThread().interrupt();
        }
    }
}
