package shop.storage;

import org.junit.jupiter.api.Test;
import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.exception.InvalidOrderException;
import shop.storage.OrderRepositories;
import shop.storage.OrderRepository;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

import static org.junit.jupiter.api.Assertions.*;

class OrderRepositoryTest {

    private static Order<Electronics> electronicsOrder() throws InvalidOrderException {
        return new Order<>("A", Electronics.builder().id("e").name("TV").price(BigDecimal.TEN).brand("b").warrantyMonths(12).build(), 1);
    }

    private static Order<Clothing> clothingOrder() throws InvalidOrderException {
        return new Order<>("B", Clothing.builder().id("c").name("Hat").price(BigDecimal.ONE).size("M").color("red").build(), 2);
    }

    @Test
    void savedOrderCanBeFoundById() throws Exception {
        OrderRepository repo = OrderRepositories.inMemory();
        Order<Electronics> order = electronicsOrder();
        repo.save(order);
        assertSame(order, repo.findById(order.getId()).orElseThrow());
        assertTrue(repo.findById("missing").isEmpty());
    }

    @Test
    void findByProductTypeFiltersByType() throws Exception {
        OrderRepository repo = OrderRepositories.inMemory();
        repo.save(electronicsOrder());
        repo.save(electronicsOrder());
        repo.save(clothingOrder());
        assertEquals(2, repo.findByProductType(Electronics.class).size());
        assertEquals(1, repo.findByProductType(Clothing.class).size());
        assertEquals(3, repo.count());
    }

    @Test
    void concurrentSavesDoNotLoseOrders() throws Exception {
        OrderRepository repo = OrderRepositories.inMemory();
        ExecutorService pool = Executors.newFixedThreadPool(8);
        List<Future<?>> futures = new ArrayList<>();
        for (int i = 0; i < 500; i++) {
            futures.add(pool.submit(() -> {
                repo.save(clothingOrder());
                return null;
            }));
        }
        for (Future<?> f : futures) f.get();
        pool.shutdown();
        assertEquals(500, repo.count());
    }
}
