public abstract class AddAbstract {
    private final String name;
    private final double price;


    public AddAbstract(String name, double price){
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getName(){
        return name;
    }

}
