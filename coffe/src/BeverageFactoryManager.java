import java.util.HashMap;
import java.util.Map;

public class BeverageFactoryManager {
    private Map<String, BeverageFactory> factories;

    public BeverageFactoryManager() {
        factories = new HashMap<>();
        initializeFactories();
    }
    private void initializeFactories() {
        addFactoryWithName(new EspressoFactory());
        addFactoryWithName(new LatteFactory());
    }
    private void addFactoryWithName(BeverageFactory factory) {
        Beverage sample = factory.createBeverage();
        String key = sample.getName();
        key.toLowerCase();
        key.replace(" ", "");
        factories.put(key, factory);
    }
    public Beverage createBeverage(String type) {
        BeverageFactory factory = factories.get(type.toLowerCase());
        if (factory != null) {
            return factory.createBeverage();
        }
        throw new IllegalArgumentException("Unknown beverage type: " + type);
    }

    public Map<String, BeverageFactory> getAvailableBeverages() {
        return new HashMap<>(factories);
    }
}