/**
 * Модуль керування потоками: пул потоків, асинхронна обробка, синхронізована статистика.
 * Пакет shop.concurrency.internal (фабрика потоків) не експортується.
 */
module shop.concurrency {
    requires transitive shop.model;
    requires transitive shop.processing;
    requires transitive shop.storage;    // OrderRepository є частиною публічного API OrderExecutor

    exports shop.concurrency;
}
