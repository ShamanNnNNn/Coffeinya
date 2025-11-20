import java.util.ArrayList;
import java.util.List;

public class BeverageOrder {
    private Beverage beverage;
    private List<AddAbstract> additives;
    private String size;
    private boolean takeaway;
    private int quantity;

    private BeverageOrder(Builder builder) {
        this.beverage = builder.getBaseBeverage();
        this.additives = new ArrayList<>(builder.getAdditives());
        this.size = builder.getSize();
        this.takeaway = builder.isTakeaway();
        this.quantity = builder.getQuantity();
    }

    public Beverage getBeverage() {
        return beverage;
    }

    public List<AddAbstract> getAdditives() {
        return new ArrayList<>(additives);
    }

    public String getSize() {
        return size;
    }

    public boolean isTakeaway() {
        return takeaway;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        }
    }

    public double getTotalCost() {
        double total = beverage.getCost();

        for (AddAbstract additive : additives) {
            total += additive.getPrice();
        }

        if (takeaway) {
            total += 0.5;
        }

        return total * quantity;
    }

    public double getUnitCost() {
        double total = beverage.getCost();

        for (AddAbstract additive : additives) {
            total += additive.getPrice();
        }

        if (takeaway) {
            total += 0.5;
        }

        return total;
    }

    public static class Builder {
        private Beverage baseBeverage;
        private List<AddAbstract> additives = new ArrayList<>();
        private String size = "Medium";
        private boolean takeaway = false;
        private int quantity = 1;

        public Builder(Beverage baseBeverage) {
            this.baseBeverage = baseBeverage;
        }

        public Builder addAdditive(AddAbstract additive) {
            this.additives.add(additive);
            return this;
        }

        public Builder addMilk() {
            return addAdditive(new Milk());
        }
        public Builder addSugar() {
            return addAdditive(new Sugar());
        }
        public Builder addCaramel() {
            return addAdditive(new Caramel());
        }

        public Builder takeaway(boolean takeaway) {
            this.takeaway = takeaway;
            return this;
        }

        public Builder size(String size) {
            if (size != null && !size.trim().isEmpty()) {
                this.size = size;
            }
            return this;
        }

        public Builder quantity(int quantity) {
            if (quantity > 0) {
                this.quantity = quantity;
            }
            return this;
        }

        public BeverageOrder build() {
            applySizeToBeverage();
            return new BeverageOrder(this);
        }

        private void applySizeToBeverage() {
            this.baseBeverage = new SizedBeverage(baseBeverage, this.size);
        }

        public Beverage getBaseBeverage() {
            return baseBeverage;
        }

        public List<AddAbstract> getAdditives() {
            return new ArrayList<>(additives);
        }

        public String getSize() {
            return size;
        }

        public boolean isTakeaway() {
            return takeaway;
        }

        public int getQuantity() {
            return quantity;
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(beverage.getName()).append(" [").append(size).append("]");

        if (!additives.isEmpty()) {
            sb.append(" with ");
            for (int i = 0; i < additives.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(additives.get(i).getName());
            }
        }

        if (takeaway) {
            sb.append(" To Go");
        }

        if (quantity > 1) {
            sb.append(" ×").append(quantity);
        }

        sb.append(" - $").append(String.format("%.2f", getTotalCost()));

        return sb.toString();
    }

    public String toDetailedString() {
        StringBuilder sb = new StringBuilder();
        sb.append("• ").append(beverage.getName()).append(" [").append(size).append("]");

        if (!additives.isEmpty()) {
            sb.append("\n  Добавки: ");
            for (int i = 0; i < additives.size(); i++) {
                if (i > 0) sb.append(", ");
                sb.append(additives.get(i).getName());
            }
        }

        sb.append("\n  Навынос: ").append(takeaway ? "Да" : "Нет");
        sb.append("\n  Количество: ").append(quantity);
        sb.append("\n  Стоимость за единицу: ").append(String.format("%.2f", getUnitCost()));
        sb.append("\n  Итого: ").append(String.format("%.2f", getTotalCost()));

        return sb.toString();
    }

    public boolean hasAdditives() {
        return !additives.isEmpty();
    }

    public int getAdditiveCount() {
        return additives.size();
    }

    public String getOrderSummary() {
        return String.format(
                "Order: %s %s | Additives: %d | Takeaway: %s | Qty: %d | Total: $%.2f",
                beverage.getName(),
                size,
                additives.size(),
                takeaway ? "Yes" : "No",
                quantity,
                getTotalCost()
        );
    }

    public boolean hasMilk() {
        return additives.stream()
                .anyMatch(additive -> additive instanceof Milk);
    }

    public int getMilkCount() {
        return (int) additives.stream()
                .filter(additive -> additive instanceof Milk)
                .count();
    }
}