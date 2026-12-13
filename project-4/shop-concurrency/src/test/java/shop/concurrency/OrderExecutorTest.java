package shop.concurrency;

import org.junit.jupiter.api.Test;
import shop.concurrency.OrderExecutor;
import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.OrderStatus;
import shop.model.Product;
import shop.model.exception.InvalidOrderException;
import shop.processing.ProcessingResult;
import shop.processing.Processors;
import shop.storage.OrderRepositories;
import shop.storage.OrderRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CompletionException;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;

class OrderExecutorTest {

    private static Order<Clothing> shirtOrder(int qty) throws InvalidOrderException {
        return new Order<>("A", Clothing.builder().id("c").name("Shirt").price(new BigDecimal("10")).size("M").color("red").build(), qty);
    }

    private static Order<Electronics> tvOrder(int qty) throws InvalidOrderException {
        return new Order<>("B", Electronics.builder().id("e").name("TV").price(new BigDecimal("100")).brand("b").warrantyMonths(12).build(), qty);
    }

    @Test
    void processesManyOrdersInParallelWithoutLosingAnything() throws Exception {
        OrderRepository repo = OrderRepositories.inMemory();
        List<Order<? extends Product>> orders = new ArrayList<>();
        for (int i = 0; i < 200; i++) {
            orders.add(i % 2 == 0 ? shirtOrder(1) : tvOrder(1));
        }
        try (OrderExecutor executor = new OrderExecutor(4, repo)) {
            executor.register(Processors.electronics()).register(Processors.clothing());
            List<CompletableFuture<ProcessingResult>> futures = executor.submitAll(orders);

            assertEquals(200, executor.stats().succeeded());
            assertEquals(0, executor.stats().failed());
            // 100 * 10 + 100 * (100 * 1.20) = 13000.00
            assertEquals(0, new BigDecimal("13000.00").compareTo(executor.stats().revenue()));
            assertEquals(200, repo.count());
            Set<String> threads = futures.stream().map(CompletableFuture::join)
                    .map(ProcessingResult::thread).collect(Collectors.toSet());
            assertTrue(threads.stream().allMatch(t -> t.startsWith("order-worker-")));
        }
        assertTrue(orders.stream().allMatch(o -> o.getStatus() == OrderStatus.COMPLETED));
    }

    @Test
    void failedOrderIsCountedAndDoesNotStopOthers() throws Exception {
        OrderRepository repo = OrderRepositories.inMemory();
        List<Order<? extends Product>> orders = List.of(tvOrder(1), tvOrder(15), shirtOrder(2));
        try (OrderExecutor executor = new OrderExecutor(2, repo)) {
            executor.register(Processors.electronics()).register(Processors.clothing());
            List<CompletableFuture<ProcessingResult>> futures = executor.submitAll(orders);
            assertEquals(2, executor.stats().succeeded());
            assertEquals(1, executor.stats().failed());
            CompletionException ex = assertThrows(CompletionException.class, () -> futures.get(1).join());
            assertInstanceOf(InvalidOrderException.class, ex.getCause());
        }
    }

    @Test
    void orderWithoutRegisteredProcessorFails() throws Exception {
        try (OrderExecutor executor = new OrderExecutor(1, OrderRepositories.inMemory())) {
            executor.register(Processors.electronics());               // для одягу процесора немає
            CompletableFuture<ProcessingResult> f = executor.submit(shirtOrder(1));
            assertThrows(CompletionException.class, f::join);
        }
    }

    @Test
    void zeroThreadsIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> new OrderExecutor(0, OrderRepositories.inMemory()));
    }
}
