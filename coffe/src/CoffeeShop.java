import java.util.List;
import java.util.Scanner;

public class CoffeeShop {
    private MenuRepository menuRepo;
    private Scanner scanner;
    private ShoppingCart cart;

    public CoffeeShop() {
        this.menuRepo = MenuRepository.getInstance();
        this.scanner = new Scanner(System.in);
        this.cart = new ShoppingCart();
    }

    public void start() {
        System.out.println("=== ☕ ДОБРО ПОЖАЛОВАТЬ В КОФЕЙНЮ! ===\n");

        while (true) {
            showMainMenu();
            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1:
                    createOrder();
                    break;
                case 2:
                    showMenu();
                    break;
                case 3:
                    manageCart();
                    break;
                case 4:
                    System.out.println("До свидания! 👋");
                    return;
                default:
                    System.out.println("❌ Неверный выбор, попробуйте снова.");
            }
        }
    }

    private void showMainMenu() {
        System.out.println("\n=== ГЛАВНОЕ МЕНЮ ===");
        System.out.println("1. Создать заказ");
        System.out.println("2. Показать меню");
        System.out.println("3. Корзина (" + cart.getOrderCount() + ")");
        System.out.println("4. Выйти");
    }

    private void manageCart() {
        if (cart.isEmpty()) {
            System.out.println("Корзина пуста!");
            return;
        }

        while (true) {
            System.out.println("\n Корзина");
            cart.displayCart();

            System.out.println("1. Удалить заказ");
            System.out.println("2. Очистить корзину");
            System.out.println("3. Назад");

            int choice = getIntInput("Выберите действие: ");

            switch (choice) {
                case 1:
                    removeOrder();
                    break;
                case 2:
                    cart.clearCart();
                    break;
                case 3:
                    return;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private void updateOrderQuantity() {
        int index = getIntInput("Номер заказа для изменения: ") - 1;
        if (index >= 0 && index < cart.getOrders().size()) {
            int newQuantity = getIntInput("Новое количество: ");
            if (cart.updateQuantity(index, newQuantity)) {
                System.out.println("Количество обновлено!");
            } else {
                System.out.println("Ошибка обновления количества.");
            }
        } else {
            System.out.println("Неверный номер заказа.");
        }
    }

    private void removeOrder() {
        int index = getIntInput("Номер заказа для удаления: ") - 1;
        if (!cart.removeOrder(index)) {
            System.out.println("Неверный номер заказа.");
        }
    }

    private void showMenu() {
        System.out.println("\n Коффэ");
        List<String> availableBeverages = menuRepo.getAvailableBeverages();

        for (int i = 0; i < availableBeverages.size(); i++) {
            String beverageName = availableBeverages.get(i);
            Beverage sample = menuRepo.createBeverage(beverageName);
            System.out.printf("%d. %s - $%.2f%n",
                    i + 1,
                    sample.getName(),
                    sample.getCost());
            System.out.println("   📝 " + sample.getDescription());
        }
    }

    private void createOrder() {
        System.out.println("\nЗаказать");

        Beverage beverage = selectBeverage();
        if (beverage == null) return;

        BeverageOrder.Builder builder = new BeverageOrder.Builder(beverage);

        selectSize(builder);
        selectAdditives(builder);
        selectTakeaway(builder);

        BeverageOrder order = builder.build();

        System.out.println("\n Предпросмотр");
        System.out.println(order.toDetailedString());

        System.out.print("\nДобавить этот заказ в корзину? (1-Да, 2-Нет): ");
        int confirm = getIntInput("");

        if (confirm == 1) {
            cart.addOrder(order);
        } else {
            System.out.println("Заказ отменен.");
        }
    }

    private Beverage selectBeverage() {
        System.out.println("\n Выберите");
        List<String> availableBeverages = menuRepo.getAvailableBeverages();

        for (int i = 0; i < availableBeverages.size(); i++) {
            String beverageName = availableBeverages.get(i);
            Beverage sample = menuRepo.createBeverage(beverageName);
            System.out.printf("%d. %s - $%.2f%n",
                    i + 1,
                    sample.getName(),
                    sample.getCost());
        }

        System.out.println("0. Назад");

        int choice = getIntInput("Ваш выбор: ");
        if (choice == 0) return null;

        if (choice < 1 || choice > availableBeverages.size()) {
            System.out.println("Неверный выбор напитка.");
            return selectBeverage();
        }

        String selectedBeverage = availableBeverages.get(choice - 1);
        Beverage beverage = menuRepo.createBeverage(selectedBeverage);
        System.out.println("Выбран: " + beverage.getName());
        return beverage;
    }

    private void selectSize(BeverageOrder.Builder builder) {
        System.out.println("\n--- Выберите размер ---");
        System.out.println("1. Small (-$0.50)");
        System.out.println("2. Medium (базовая цена)");
        System.out.println("3. Large (+$0.50)");
        System.out.println("4. Оставить Medium (по умолчанию)");

        int choice = getIntInput("Ваш выбор: ");

        switch (choice) {
            case 1:
                builder.size("Small");
                System.out.println("Выбран размер: Small");
                break;
            case 2:
                builder.size("Medium");
                System.out.println("Выбран размер: Medium");
                break;
            case 3:
                builder.size("Large");
                System.out.println("Выбран размер: Large");
                break;
            default:
                System.out.println("Установлен размер по умолчанию: Medium");
        }
    }

    private void selectAdditives(BeverageOrder.Builder builder) {
        System.out.println("\nДобавки");

        while (true) {
            System.out.println("1. Молоко (+$0.50)");
            System.out.println("2. Сахар (+$0.20)");
            System.out.println("3. Карамель (+$0.70)");
            System.out.println("4. Завершить выбор добавок");

            int choice = getIntInput("Выберите добавку: ");

            switch (choice) {
                case 1:
                    builder.addMilk();
                    System.out.println("Добавлено молоко");
                    break;
                case 2:
                    builder.addSugar();
                    System.out.println("Добавлен сахар");
                    break;
                case 3:
                    builder.addCaramel();
                    System.out.println("Добавлена карамель");
                    break;
                case 4:
                    return;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private void selectTakeaway(BeverageOrder.Builder builder) {
        System.out.println("\nУпаковка");
        System.out.println("1. В зале");
        System.out.println("2. Навынос (+$0.50)");

        int choice = getIntInput("Ваш выбор: ");

        if (choice == 2) {
            builder.takeaway(true);
            System.out.println("Упаковка: навынос");
        } else {
            System.out.println("Упаковка: в зале");
        }
    }

    private int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите число.");
            }
        }
    }

    public static void main(String[] args) {
        CoffeeShop shop = new CoffeeShop();
        shop.start();
    }
}