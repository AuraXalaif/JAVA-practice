import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Базові дані (категорії)
        Category electronics = new Category(1, "Електроніка");
        Category clothing = new Category(2, "Одяг");
        Category books = new Category(3, "Книги");

        // Розширений каталог товарів
        List<Product> catalog = new ArrayList<>();
        catalog.add(new Product(1, "Ноутбук ASUS", 28999.00, "15.6'' IPS, Intel i5, 16GB RAM", electronics));
        catalog.add(new Product(2, "Смартфон Samsung", 15499.00, "128GB, AMOLED display", electronics));
        catalog.add(new Product(3, "Бездротові навушники", 3200.00, "Bluetooth 5.2, ANC", electronics));
        catalog.add(new Product(4, "Механічна клавіатура", 2700.00, "RGB підсвічування, Red switches", electronics));
        catalog.add(new Product(5, "Худі Oversize", 1450.00, "100% бавовна, чорний колір", clothing));
        catalog.add(new Product(6, "Кросівки", 3800.00, "Спортивне взуття для бігу", clothing));
        catalog.add(new Product(7, "Книга 'Чистий код'", 850.00, "Роберт Мартін, керівництво з розробки", books));
        catalog.add(new Product(8, "Міський рюкзак", 1600.00, "Водонепроникний, місткість 20L", clothing));

        Cart cart = new Cart();
        List<Order> orderHistory = new ArrayList<>(); // Хранилище истории заказов (Самостоятельная работа)
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\nВиберіть опцію:");
            System.out.println("1 - Переглянути список товарів");
            System.out.println("2 - Пошук товарів (за назвою або категорією)");
            System.out.println("3 - Додати товар до кошика");
            System.out.println("4 - Видалити товар з кошика");
            System.out.println("5 - Переглянути кошик");
            System.out.println("6 - Зробити замовлення");
            System.out.println("7 - Переглянути історію замовлень");
            System.out.println("0 - Вийти");
            System.out.print("Ваш вибір: ");

            if (!scanner.hasNextInt()) {
                System.out.println("Помилка вводу. Введіть число.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // Очистка буфера

            switch (choice) {
                case 1:
                    System.out.println("\n--- Каталог товарів ---");
                    for (Product p : catalog) {
                        System.out.println(p);
                    }
                    break;

                case 2: // Поиск (Самостоятельная работа)
                    System.out.print("Введіть текст для пошуку: ");
                    String query = scanner.nextLine().toLowerCase();
                    boolean found = false;
                    System.out.println("\n--- Результати пошуку ---");
                    for (Product p : catalog) {
                        if (p.getName().toLowerCase().contains(query) ||
                            p.getCategory().getName().toLowerCase().contains(query)) {
                            System.out.println(p);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("Товарів за вашим запитом не знайдено.");
                    }
                    break;

                case 3:
                    System.out.print("Введіть ID товару для додавання до кошика: ");
                    int addId = scanner.nextInt();
                    Product selected = null;
                    for (Product p : catalog) {
                        if (p.getId() == addId) {
                            selected = p;
                            break;
                        }
                    }
                    if (selected != null) {
                        cart.addProduct(selected);
                        System.out.println("Товар '" + selected.getName() + "' додано до кошика.");
                    } else {
                        System.out.println("Товар з таким ID не знайдено.");
                    }
                    break;

                case 4: // Удаление из корзины (Самостоятельная работа)
                    System.out.print("Введіть ID товару для видалення з кошика: ");
                    int removeId = scanner.nextInt();
                    if (cart.removeProductById(removeId)) {
                        System.out.println("Товар успішно видалено з кошика.");
                    } else {
                        System.out.println("Товар з таким ID відсутній у кошику.");
                    }
                    break;

                case 5:
                    System.out.println("\n--- Стан кошика ---");
                    System.out.println(cart);
                    break;

                case 6:
                    if (cart.getProducts().isEmpty()) {
                        System.out.println("Кошик порожній. Додайте товари перед оформленням.");
                    } else {
                        Order order = new Order(cart);
                        orderHistory.add(order);
                        System.out.println("\nЗамовлення успішно оформлено!");
                        System.out.println(order);
                        cart.clear();
                    }
                    break;

                case 7: // История заказов (Самостоятельная работа)
                    System.out.println("\n--- Історія замовлень ---");
                    if (orderHistory.isEmpty()) {
                        System.out.println("Історія замовлень порожня.");
                    } else {
                        for (Order o : orderHistory) {
                            System.out.println(o);
                            System.out.println("-------------------------");
                        }
                    }
                    break;

                case 0:
                    System.out.println("Дякуємо, що використовували наш магазин!");
                    scanner.close();
                    return;

                default:
                    System.out.println("Невідома опція. Спробуйте ще раз.");
                    break;
            }
        }
    }
}