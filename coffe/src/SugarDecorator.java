public class SugarDecorator extends BeverageDecorator {
    private AddAbstract sugar;

    public SugarDecorator(Beverage beverage) {
        super(beverage);
        this.sugar = new Sugar();
    }

    @Override
    public double getCost() {
        return decoratedBeverage.getCost() + sugar.getPrice();
    }

    @Override
    public String getSize() {
        return "";
    }
}