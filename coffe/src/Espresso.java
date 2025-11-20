public class Espresso extends Beverage {
    public Espresso() {
        super("Экспрессо", 2.50, "Черное кофе");
    }

    @Override
    public double getCost() {
        return getBasePrice();
    }

    @Override
    public String getSize() {
        return "";
    }
}
