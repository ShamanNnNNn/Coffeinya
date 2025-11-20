public abstract class BeverageDecorator extends Beverage {
    protected Beverage decoratedBeverage;

    public BeverageDecorator(Beverage beverage) {
        super(beverage.getName(), beverage.getBasePrice(), beverage.getDescription());
        this.decoratedBeverage = beverage;
    }

    @Override
    public abstract double getCost();

}
