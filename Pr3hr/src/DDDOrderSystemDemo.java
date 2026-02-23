import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;

public class DDDOrderSystemDemo {
    private static Scanner scanner = new Scanner(System.in);
    private static List<Product> productCatalog = new ArrayList<>();
    private static List<Customer> customers = new ArrayList<>();
    private static List<Order> orders = new ArrayList<>();

    public static void main(String[] args) {
        printHeader("СИСТЕМА УПРАВЛІННЯ ЗАМОВЛЕННЯМИ - DDD");


        initializeProducts();

        System.out.println("✓ Систему ініціалізовано");
        System.out.println("✓ Каталог товарів завантажено: " + productCatalog.size() + " товарів");
        System.out.println();


        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Ваш вибір: ");

            switch (choice) {
                case 1 -> createCustomer();
                case 2 -> createOrder();
                case 3 -> viewProducts();
                case 4 -> viewOrders();
                case 5 -> manageOrder();
                case 6 -> {
                    System.out.println("\nДякуємо за використання системи!");
                    running = false;
                }
                default -> System.out.println("Невірний вибір! Спробуйте ще раз.\n");
            }
        }

        scanner.close();
        printFooter();
    }

    private static void initializeProducts() {

        Dimensions phoneDim = new Dimensions(15, 7, 0.8);
        ProductDetails phoneDetails = new ProductDetails(
                "iPhone 15 Pro",
                "Смартфон Apple з процесором A17 Pro",
                phoneDim
        );
        productCatalog.add(new Product(
                UUID.randomUUID(),
                phoneDetails,
                new Money("UAH", 45000),
                new Stock(50)
        ));


        Dimensions laptopDim = new Dimensions(35, 25, 2);
        ProductDetails laptopDetails = new ProductDetails(
                "MacBook Air M2",
                "Ноутбук Apple з чіпом M2",
                laptopDim
        );
        productCatalog.add(new Product(
                UUID.randomUUID(),
                laptopDetails,
                new Money("UAH", 55000),
                new Stock(30)
        ));


        Dimensions watchDim = new Dimensions(4, 3.5, 1);
        ProductDetails watchDetails = new ProductDetails(
                "Apple Watch Series 9",
                "Розумний годинник Apple",
                watchDim
        );
        productCatalog.add(new Product(
                UUID.randomUUID(),
                watchDetails,
                new Money("UAH", 18000),
                new Stock(100)
        ));
    }

    private static void createCustomer() {
        printHeader("СТВОРЕННЯ КЛІЄНТА");

        System.out.print("Ім'я та прізвище: ");
        String name = scanner.nextLine().trim();

        System.out.print("Email: ");
        String email = scanner.nextLine().trim();

        System.out.print("Країна: ");
        String country = scanner.nextLine().trim();

        System.out.print("Місто: ");
        String city = scanner.nextLine().trim();

        System.out.print("Вулиця та номер будинку: ");
        String street = scanner.nextLine().trim();

        System.out.print("Поштовий індекс: ");
        String postal = scanner.nextLine().trim();

        try {
            Address address = new Address(country, city, street, postal);
            Customer customer = new Customer(UUID.randomUUID(), name, email, address);
            customers.add(customer);

            System.out.println("\n✅ Клієнта створено успішно!");
            System.out.println("   ID: " + customer.getId());
            System.out.println("   Ім'я: " + customer.getName());
            System.out.println();
        } catch (Exception e) {
            System.out.println("\n❌ Помилка: " + e.getMessage() + "\n");
        }
    }

    private static void createOrder() {
        if (customers.isEmpty()) {
            System.out.println("\n❌ Спочатку створіть клієнта (опція 1)\n");
            return;
        }

        printHeader("СТВОРЕННЯ ЗАМОВЛЕННЯ");

        // Вибір клієнта
        System.out.println("Оберіть клієнта:");
        for (int i = 0; i < customers.size(); i++) {
            Customer c = customers.get(i);
            System.out.printf("%d. %s (%s)\n", i + 1, c.getName(), c.getEmail());
        }

        int customerIndex = readInt("Номер клієнта: ") - 1;
        if (customerIndex < 0 || customerIndex >= customers.size()) {
            System.out.println("❌ Невірний номер клієнта\n");
            return;
        }

        Customer customer = customers.get(customerIndex);
        Order order = new Order(UUID.randomUUID(), customer.getId(), customer.getAddress());


        boolean addingItems = true;
        while (addingItems) {
            viewProducts();

            int productNum = readInt("Номер товару (0 - завершити): ");
            if (productNum == 0) {
                break;
            }

            if (productNum < 1 || productNum > productCatalog.size()) {
                System.out.println("❌ Невірний номер товару\n");
                continue;
            }

            Product product = productCatalog.get(productNum - 1);
            int quantity = readInt("Кількість: ");

            try {
                if (product.isAvailableForOrder(quantity)) {
                    OrderItemDetails item = new OrderItemDetails(
                            product.getId(),
                            quantity,
                            product.getPrice()
                    );
                    order.addItem(item);
                    product.reserveStock(quantity);

                    System.out.println("✅ Товар додано до замовлення\n");
                } else {
                    System.out.println("❌ Недостатньо товару на складі\n");
                }
            } catch (Exception e) {
                System.out.println("❌ Помилка: " + e.getMessage() + "\n");
            }
        }

        if (order.getItems().isEmpty()) {
            System.out.println("❌ Замовлення порожнє, скасовано\n");
            return;
        }

        try {
            order.confirm();
            orders.add(order);
            customer.addOrder(order);

            System.out.println("\n✅ Замовлення створено!");
            System.out.println("   ID: " + order.getId());
            System.out.println("   Кількість товарів: " + order.getItems().size());
            System.out.println("   Загальна вартість: " + order.getTotalPrice().format());
            System.out.println("   Статус: " + order.getStatus());
            System.out.println();
        } catch (Exception e) {
            System.out.println("❌ Помилка: " + e.getMessage() + "\n");
        }
    }

    private static void viewProducts() {
        printHeader("КАТАЛОГ ТОВАРІВ");

        for (int i = 0; i < productCatalog.size(); i++) {
            Product p = productCatalog.get(i);
            System.out.printf("%d. %s\n", i + 1, p.getDetails().getName());
            System.out.printf("   Ціна: %s\n", p.getPrice().format());
            System.out.printf("   На складі: %d шт.\n", p.getStock().getQuantity());
            System.out.printf("   Габарити: %s\n\n", p.getDetails().getDimensions());
        }
    }

    private static void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("\n❌ Замовлень поки немає\n");
            return;
        }

        printHeader("СПИСОК ЗАМОВЛЕНЬ");

        for (int i = 0; i < orders.size(); i++) {
            Order o = orders.get(i);
            System.out.printf("%d. Замовлення %s\n", i + 1, o.getId());
            System.out.printf("   Статус: %s\n", o.getStatus());
            System.out.printf("   Товарів: %d\n", o.getItems().size());
            System.out.printf("   Сума: %s\n\n", o.getTotalPrice().format());
        }
    }

    private static void manageOrder() {
        if (orders.isEmpty()) {
            System.out.println("\n❌ Замовлень поки немає\n");
            return;
        }

        viewOrders();

        int orderNum = readInt("Номер замовлення: ");
        if (orderNum < 1 || orderNum > orders.size()) {
            System.out.println("❌ Невірний номер замовлення\n");
            return;
        }

        Order order = orders.get(orderNum - 1);

        printHeader("УПРАВЛІННЯ ЗАМОВЛЕННЯМ");
        System.out.println("Поточний статус: " + order.getStatus());
        System.out.println("\n1. Відправити");
        System.out.println("2. Доставити");
        System.out.println("3. Скасувати");
        System.out.println("0. Назад");

        int action = readInt("\nДія: ");

        try {
            switch (action) {
                case 1 -> {
                    order.ship();
                    System.out.println("✅ Замовлення відправлено\n");
                }
                case 2 -> {
                    order.deliver();
                    System.out.println("✅ Замовлення доставлено\n");
                }
                case 3 -> {
                    order.cancel();
                    System.out.println("✅ Замовлення скасовано\n");
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Помилка: " + e.getMessage() + "\n");
        }
    }

    private static void printMainMenu() {
        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║         ГОЛОВНЕ МЕНЮ                   ║");
        System.out.println("╠════════════════════════════════════════╣");
        System.out.println("║ 1. Створити клієнта                    ║");
        System.out.println("║ 2. Створити замовлення                 ║");
        System.out.println("║ 3. Переглянути товари                  ║");
        System.out.println("║ 4. Переглянути замовлення              ║");
        System.out.println("║ 5. Управління замовленням              ║");
        System.out.println("║ 6. Вихід                               ║");
        System.out.println("╚════════════════════════════════════════╝");
        System.out.println();
    }

    private static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine().trim();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Будь ласка, введіть число!");
            }
        }
    }

    private static void printHeader(String title) {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("  " + title);
        System.out.println("=".repeat(70) + "\n");
    }

    private static void printFooter() {
        System.out.println("\n" + "=".repeat(70));
        System.out.println("  РОБОТА ЗАВЕРШЕНА");
        System.out.println("=".repeat(70) + "\n");
    }
}