package shop.processing;

import org.junit.jupiter.api.Test;
import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.OrderStatus;
import shop.model.exception.InvalidOrderException;
import shop.model.exception.UnsupportedProductTypeException;
import shop.processing.OrderProcessor;
import shop.processing.OrderQueries;
import shop.processing.ProcessingResult;
import shop.processing.Processors;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderProcessorTest {

    private static Electronics tv(String price) {
        return Electronics.builder().id("e").name("TV").price(new BigDecimal(price)).brand("b").warrantyMonths(12).build();
    }

    private static Clothing shirt(String price) {
        return Clothing.builder().id("c").name("Shirt").price(new BigDecimal(price)).size("M").color("red").build();
    }

    @Test
    void electronicsGetVat() throws Exception {
        Order<Electronics> order = new Order<>("A", tv("100"), 2);          // 200 * 1.20 = 240.00
        ProcessingResult result = Processors.electronics().process(order);
        assertEquals(new BigDecimal("240.00"), result.finalPrice());
        assertEquals(OrderStatus.COMPLETED, order.getStatus());
    }

    @Test
    void clothingBulkDiscountFromThreeItems() throws Exception {
        Order<Clothing> order = new Order<>("A", shirt("100"), 3);          // 300 * 0.90 = 270.00
        assertEquals(new BigDecimal("270.00"), Processors.clothing().process(order).finalPrice());
    }

    @Test
    void clothingWithoutDiscountForSmallOrder() throws Exception {
        Order<Clothing> order = new Order<>("A", shirt("100"), 2);
        assertEquals(new BigDecimal("200"), Processors.clothing().process(order).finalPrice());
    }

    @Test
    void tooManyElectronicsFailsValidation() throws Exception {
        Order<Electronics> order = new Order<>("A", tv("100"), 11);
        assertThrows(InvalidOrderException.class, () -> Processors.electronics().process(order));
        assertEquals(OrderStatus.FAILED, order.getStatus());
    }

    @Test
    void processorRejectsWrongProductType() throws Exception {
        Order<Clothing> order = new Order<>("A", shirt("50"), 1);
        UnsupportedProductTypeException ex = assertThrows(UnsupportedProductTypeException.class,
                () -> Processors.electronics().process(order));
        assertEquals(Electronics.class, ex.getExpected());
        assertEquals(Clothing.class, ex.getActual());
    }

    @Test
    void customProcessorWorksWithLambdas() throws Exception {
        OrderProcessor<Electronics> free = new OrderProcessor<>(Electronics.class,
                o -> true, o -> BigDecimal.ONE, o -> { });
        assertEquals(BigDecimal.ONE, free.process(new Order<>("A", tv("999"), 1)).finalPrice());
    }

    @Test
    void queriesWorkOnMixedOrders() throws Exception {
        List<Order<? extends shop.model.Product>> orders = List.of(
                new Order<>("A", tv("100"), 1),
                new Order<>("B", tv("300"), 1),
                new Order<>("C", shirt("50"), 2));
        assertEquals(new BigDecimal("500"), OrderQueries.totalRevenue(orders));
        assertEquals(2, OrderQueries.filterByType(orders, Electronics.class).size());
        assertEquals(new BigDecimal("400"), OrderQueries.revenueByCategory(orders).get("Electronics"));
        List<Order<Electronics>> electronics = OrderQueries.filterByType(orders, Electronics.class);
        assertEquals(new BigDecimal("300"), OrderQueries.mostExpensive(electronics).orElseThrow().total());
    }
}
