/**
 * Модуль зберігання замовлень.
 * Експортується лише API (інтерфейс + фабрика). Реалізація лежить у пакеті shop.storage.internal,
 * який НЕ експортується, тому інші модулі не можуть створити або побачити її напряму.
 */
module shop.storage {
    requires transitive shop.model;       // типи Order/Product є частиною публічного API

    exports shop.storage;
}
