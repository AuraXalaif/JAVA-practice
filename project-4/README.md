# Практична робота 4: багатопотокова система управління замовленнями

Узагальнення (Generics), лямбда-вирази, посилання на методи, модулі Java (JPMS), багатопоточність,
Lombok `@Builder`, JavaFaker. Збірка: Maven (багатомодульний проєкт), Java 17+.

## Структура модулів

```
shop-model        (shop.model)        товари Product/Electronics/Clothing, Order<T extends Product>, винятки
shop-storage      (shop.storage)      сховище замовлень (інтерфейс + фабрика; реалізація прихована)
shop-processing   (shop.processing)   OrderProcessor<T extends Product>, лямбда-стратегії, запити stream API
shop-concurrency  (shop.concurrency)  OrderExecutor: пул потоків, CompletableFuture, синхронізована статистика
shop-app          (shop.app)          Main: JavaFaker + запуск усієї системи
```

Залежності (`requires`): `app → concurrency → processing → model`, `concurrency → storage → model`.

## Запуск

```
mvn test                                   # 21 тест
mvn -q install -DskipTests                 # один раз, щоб модулі побачили один одного
mvn -q -pl shop-app exec:java              # запуск програми
```
У VS Code: відкрити папку `project-4`, дочекатися завантаження Maven-проєкту, відкрити `shop-app/.../Main.java` → Run.

## Де виконано кожну вимогу завдання

| Вимога | Де в коді |
|---|---|
| Узагальнення (Generics) для різних типів товарів | `Order<T extends Product>`, `OrderProcessor<T extends Product>` |
| Обмеження `<T extends ...>` | `Order`, `OrderProcessor`, `OrderRepository.findByProductType`, `OrderQueries.filterByType/mostExpensive`, wildcard `Order<? extends Product>` |
| Винятки, специфічні для узагальнень | `UnsupportedProductTypeException`: через стирання типів тип товару перевіряється в runtime за `Class<T>` (`OrderProcessor.checkedCast`) |
| Лямбда-вирази | `Processors` (предикат валідації, функція ціни), `OrderQueries`, `Main` (фільтр, forEach) |
| Посилання на методи | `Processors::audit`, `Order::total`, `BigDecimal::add`, `TreeMap::new`, `System.out::println`, `CompletableFuture::join` у тестах |
| Lombok `@Builder` для Clothing/Electronics | `Electronics.builder()`, `Clothing.builder()` (+ `@Getter`, `@ToString`) |
| JavaFaker | `Main`: `randomElectronics()`, `randomClothing()`, імена клієнтів |
| Модулі: обробка, потоки, зберігання | `shop-processing`, `shop-concurrency`, `shop-storage` (+ `shop-model`, `shop-app`) |
| `exports` / `requires` | `module-info.java` у кожному модулі |
| Контроль доступу | `shop.storage.internal` та `shop.concurrency.internal` не експортуються; `shop.model.validation` експортується **лише** `shop.processing` (`exports ... to`) |
| Багатопоточність | `OrderExecutor` (FixedThreadPool з іменами потоків), `CompletableFuture`, `ConcurrentHashMap`, `AtomicInteger`, `ReentrantLock` у `ProcessingStats` |

## Перевірка контролю доступу (для демонстрації)

Додайте у `shop-app` будь-який клас з `import shop.storage.internal.InMemoryOrderRepository;` — компілятор видасть:
`package shop.storage.internal is not visible (declared in module shop.storage, which does not export it)`.
Те саме для `shop.concurrency.internal` та `shop.model.validation` (експортується лише для shop.processing).

## Що розповісти на захисті

* **Чому Generics?** Один клас `OrderProcessor<T>` працює з електронікою та одягом без дублювання коду, а компілятор не дає змішати типи.
* **Навіщо `T extends Product`?** Система приймає лише Product та підтипи; усередині можна викликати `getPrice()`, `category()`.
* **Навіщо `Class<T>` у процесорі?** Через type erasure `Order<Clothing>` і `Order<Electronics>` у runtime — один клас, тому тип перевіряємо вручну й кидаємо `UnsupportedProductTypeException`.
* **Чому `? extends Product` в аргументах?** Щоб один метод приймав `Order<Electronics>` та `Order<Clothing>` (принцип PECS: producer extends).
* **Як працює багатопоточність?** `OrderExecutor` ставить замовлення в пул із 4 потоків (`supplyAsync`), результат — `CompletableFuture`. Спільний стан захищений: лічильники атомарні, сума виручки — під `ReentrantLock`, сховище — `ConcurrentHashMap`.
* **Навіщо модулі?** Інкапсуляція: реалізація сховища й фабрика потоків недоступні ззовні, зовнішні модулі бачать лише експортований API.
* **Навіщо `requires transitive`?** Типи `Order`/`Product` та `OrderRepository` входять у публічний API, тож модулі-клієнти мають їх бачити автоматично.
* **Що таке `requires static lombok`?** Lombok потрібен лише під час компіляції (генерує білдери й геттери), у рантаймі модуль не потрібен.

## Якщо щось не збирається

* **Помилка Lombok на новій JDK** (наприклад, `IllegalAccessError`/`NoSuchFieldError`): у кореневому `pom.xml` у `<lombok.version>` вкажіть ту саму версію, що й у попередніх практичних (project-2).
* **`module not found: javafaker`**: у `shop-app/src/main/java/module-info.java` має бути `requires javafaker;` (ім'я автоматичного модуля = ім'я jar без версії). Якщо Maven/VS Code все ж не бачить модуль, можна видалити файл `shop-app/src/main/java/module-info.java` — застосунок запуститься на classpath, решта модулів не змінюється.
* **VS Code не бачить модулі**: `Ctrl+Shift+P` → `Java: Clean Java Language Server Workspace` → Restart.
