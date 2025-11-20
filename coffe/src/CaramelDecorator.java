public class CaramelDecorator extends BeverageDecorator {
    private AddAbstract caramel;

    public CaramelDecorator(Beverage beverage) {
        super(beverage);
        this.caramel = new Caramel();
    }

    @Override
    public double getCost() {
        return decoratedBeverage.getCost() + caramel.getPrice();
    }

    @Override
    public String getSize() {
        return "";
    }
}