/**
 * Модуль предметної області: товари, замовлення, винятки.
 * Експортує лише публічні пакети; валідатор доступний тільки модулю shop.processing (кваліфікований export).
 */
module shop.model {
    requires static lombok;               // Lombok потрібен лише під час компіляції

    exports shop.model;
    exports shop.model.exception;
    exports shop.model.validation to shop.processing;   // обмежений доступ: бачить тільки shop.processing
}
