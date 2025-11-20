public abstract class Beverage {
    private String name;
    private double basePrice;
    private String description;
    protected String size = "Medium";

    public Beverage(String name, double basePrice, String description) {
        this.name = name;
        this.basePrice = basePrice;
        this.description = description;
        this.size = "Medium";
    }

    public double getCost() {

        double cost = switch (size.toLowerCase()) {
            case "Small" -> basePrice - 0.5;
            case "Medium" -> basePrice;
            case "Large" -> basePrice + 0.5;
            default -> basePrice;
        };

        return cost;
    }

    public void setSize(String size) {
        if (size != null && !size.trim().isEmpty()) {
            this.size = size;
        }
    }

    public String getSize() {
        return size;
    }

    public double getBasePrice() {
        return basePrice;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return String.format("%s [%s] - $%.2f", name, size, getCost());
    }
}
