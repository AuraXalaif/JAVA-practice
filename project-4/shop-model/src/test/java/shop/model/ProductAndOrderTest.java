package shop.model;

import org.junit.jupiter.api.Test;
import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.OrderStatus;
import shop.model.exception.InvalidOrderException;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class ProductAndOrderTest {

    private static Electronics laptop() {
        return Electronics.builder().id("e1").name("Laptop").price(new BigDecimal("1000"))
                .brand("Acme").warrantyMonths(24).build();
    }

    @Test
    void builderCreatesElectronics() {
        Electronics e = laptop();
        assertEquals("Laptop", e.getName());
        assertEquals("Acme", e.getBrand());
        assertEquals(24, e.getWarrantyMonths());
        assertEquals("Electronics", e.category());
    }

    @Test
    void builderCreatesClothing() {
        Clothing c = Clothing.builder().id("c1").name("Shirt").price(new BigDecimal("25.50"))
                .size("M").color("red").build();
        assertEquals("M", c.getSize());
        assertEquals("Clothing", c.category());
    }

    @Test
    void nonPositivePriceIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                Clothing.builder().id("c").name("x").price(BigDecimal.ZERO).size("S").color("b").build());
    }

    @Test
    void blankNameIsRejected() {
        assertThrows(IllegalArgumentException.class, () ->
                Electronics.builder().id("e").name(" ").price(BigDecimal.TEN).brand("b").warrantyMonths(1).build());
    }

    @Test
    void orderTotalIsPriceTimesQuantity() throws InvalidOrderException {
        Order<Electronics> order = new Order<>("Ivan", laptop(), 3);
        assertEquals(new BigDecimal("3000"), order.total());
        assertEquals(OrderStatus.NEW, order.getStatus());
    }

    @Test
    void zeroQuantityThrowsInvalidOrderException() {
        assertThrows(InvalidOrderException.class, () -> new Order<>("Ivan", laptop(), 0));
    }

    @Test
    void blankCustomerThrowsInvalidOrderException() {
        assertThrows(InvalidOrderException.class, () -> new Order<>(" ", laptop(), 1));
    }
}
