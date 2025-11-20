public class MilkDecorator extends BeverageDecorator {
    private AddAbstract milk;

    public MilkDecorator(Beverage beverage) {
        super(beverage);
        this.milk = new Milk();
    }

    @Override
    public double getCost() {
        return decoratedBeverage.getCost() + milk.getPrice();
    }

    @Override
    public String getSize() {
        return "";
    }
}