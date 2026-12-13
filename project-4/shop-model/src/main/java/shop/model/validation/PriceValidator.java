package shop.model.validation;

import java.math.BigDecimal;

/**
 * Внутрішній валідатор цін. Пакет shop.model.validation експортується ТІЛЬКИ модулю shop.processing
 * (див. module-info.java), тому решта модулів цей клас не бачить.
 */
public final class PriceValidator {

    private PriceValidator() {}

    public static BigDecimal requirePositive(BigDecimal price) {
        if (price == null || price.signum() <= 0) {
            throw new IllegalArgumentException("Ціна має бути додатною, отримано: " + price);
        }
        return price;
    }
}
