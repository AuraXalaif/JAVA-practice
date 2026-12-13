/** Точка входу. Залежить від усіх модулів системи та від JavaFaker (автоматичний модуль "javafaker"). */
module shop.app {
    requires shop.model;
    requires shop.storage;
    requires shop.processing;
    requires shop.concurrency;
    requires javafaker;
}
