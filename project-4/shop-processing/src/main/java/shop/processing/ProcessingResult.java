package shop.processing;

import java.math.BigDecimal;

/** Результат обробки одного замовлення (record). */
public record ProcessingResult(String orderId, BigDecimal finalPrice, String thread) {
}
