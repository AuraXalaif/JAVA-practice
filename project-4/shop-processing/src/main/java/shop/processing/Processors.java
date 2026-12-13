package shop.processing;

import shop.model.Clothing;
import shop.model.Electronics;
import shop.model.Order;
import shop.model.Product;

import java.math.BigDecimal;
import java.math.RoundingMode;

/** Готові процесори для електроніки та одягу, налаштовані лямбда-виразами та посиланнями на методи. */
public final class Processors {

    private static final BigDecimal VAT = new BigDecimal("1.20");
    private static final BigDecimal BULK_DISCOUNT = new BigDecimal("0.90");

    private Processors() {}

    /** Електроніка: максимум 10 штук у замовленні, ціна з ПДВ 20%. */
    public static OrderProcessor<Electronics> electronics() {
        return new OrderProcessor<>(
                Electronics.class,
                order -> order.getQuantity() <= 10,                                   // лямбда-предикат
                order -> order.total().multiply(VAT).setScale(2, RoundingMode.HALF_UP), // лямбда-функція
                Processors::audit);                                                    // посилання на метод
    }

    /** Одяг: знижка 10% від 3 штук. */
    public static OrderProcessor<Clothing> clothing() {
        return new OrderProcessor<>(
                Clothing.class,
                order -> order.getQuantity() <= 50,
                order -> order.getQuantity() >= 3
                        ? order.total().multiply(BULK_DISCOUNT).setScale(2, RoundingMode.HALF_UP)
                        : order.total(),
                Processors::audit);
    }

    private static void audit(Order<? extends Product> order) {
        System.out.printf("   [audit] %s -> %s (%s)%n",
                order.getId().substring(0, 8), order.getStatus(), Thread.currentThread().getName());
    }
}
