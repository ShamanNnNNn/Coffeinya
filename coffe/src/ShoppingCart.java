import java.util.ArrayList;
import java.util.List;

public class ShoppingCart {
    private List<BeverageOrder> orders;
    private double totalCost;

    public ShoppingCart() {
        this.orders = new ArrayList<>();
        this.totalCost = 0.0;
    }

    public void addOrder(BeverageOrder order) {
        orders.add(order);
        recalculateTotal();
        System.out.println("Заказ добавлен в корзину!");
    }

    public boolean removeOrder(int index) {
        if (index >= 0 && index < orders.size()) {
            BeverageOrder removed = orders.remove(index);
            recalculateTotal();
            System.out.println("Заказ удален: " + removed.getBeverage().getName());
            return true;
        }
        return false;
    }

    public void clearCart() {
        orders.clear();
        totalCost = 0.0;
        System.out.println("Корзина очищена!");
    }

    public boolean updateQuantity(int index, int newQuantity) {
        if (index >= 0 && index < orders.size() && newQuantity > 0) {
            orders.get(index).setQuantity(newQuantity);
            recalculateTotal();
            return true;
        }
        return false;
    }

    private void recalculateTotal() {
        totalCost = orders.stream()
                .mapToDouble(BeverageOrder::getTotalCost)
                .sum();
    }

    public double getTotalCost() {
        return totalCost;
    }

    public int getOrderCount() {
        return orders.size();
    }

    public List<BeverageOrder> getOrders() {
        return new ArrayList<>(orders);
    }

    public boolean isEmpty() {
        return orders.isEmpty();
    }

    public void displayCart() {
        if (isEmpty()) {
            System.out.println("Корзина пуста");
            return;
        }

        System.out.println("\nКорзина");
        for (int i = 0; i < orders.size(); i++) {
            System.out.println((i + 1) + ". " + orders.get(i).toDetailedString());
            System.out.println();
        }
        System.out.printf("Общая стоимость: $%.2f%n", totalCost);
    }

    public String getCartSummary() {
        if (isEmpty()) {
            return "Корзина пуста";
        }
        return String.format("Заказов: %d | Общая стоимость: $%.2f",
                orders.size(), totalCost);
    }
}