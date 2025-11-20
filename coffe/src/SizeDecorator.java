public class SizeDecorator extends Beverage {
    private Beverage beverage;
    private String size;

    public SizeDecorator(Beverage beverage, String size) {
        super(beverage.getName(), beverage.getBasePrice(), beverage.getDescription());
        this.beverage = beverage;
        this.size = size;
    }

    @Override
    public double getCost() {
        double baseCost = beverage.getCost();
        return switch (size.toLowerCase()) {
            case "small" -> baseCost * 0.7;  // -30%
            case "medium" -> baseCost;       // базовая цена
            case "large" -> baseCost * 1.3;  // +30%
            default -> baseCost;
        };
    }

    @Override
    public String getSize() {
        return size;
    }

    @Override
    public double getBasePrice() {
        return beverage.getBasePrice();
    }

    @Override
    public String getDescription() {
        return beverage.getDescription() + " [" + size + "]";
    }
}