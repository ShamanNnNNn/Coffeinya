public class SizedBeverage extends Beverage {
    private Beverage decoratedBeverage;
    private String size;

    public SizedBeverage(Beverage beverage, String size) {
        super(beverage.getName(), beverage.getBasePrice(), beverage.getDescription());
        this.decoratedBeverage = beverage;
        this.size = size;
    }

    @Override
    public double getCost() {
        double basePrice = decoratedBeverage.getBasePrice();
        double cost = basePrice;

        switch (this.size.toLowerCase()) {
            case "small":
                cost = basePrice - 0.5;
                break;
            case "medium":
                cost = basePrice;
                break;
            case "large":
                cost = basePrice + 0.5;
                break;
        }

        return cost;
    }

    @Override
    public String getSize() {
        return this.size;
    }

    @Override
    public void setSize(String size) {
        this.size = size;
    }

    @Override
    public String getName() {
        return decoratedBeverage.getName();
    }

    @Override
    public String getDescription() {
        return decoratedBeverage.getDescription();
    }

    @Override
    public double getBasePrice() {
        return decoratedBeverage.getBasePrice();
    }
}