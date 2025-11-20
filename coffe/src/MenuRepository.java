import java.util.*;

public class MenuRepository {
    private static MenuRepository instance;
    private Map<String, BeverageFactory> menu;
    private BeverageFactoryManager factoryManager;
    private Map<String, List<String>> beverageAliases;

    private MenuRepository() {
        factoryManager = new BeverageFactoryManager();
        menu = new LinkedHashMap<>();
        beverageAliases = new HashMap<>();
        initializeMenu();
        initializeAliases();
        printMenuDebug();
    }

    public static synchronized MenuRepository getInstance() {
        if (instance == null) {
            instance = new MenuRepository();
        }
        return instance;
    }

    private void initializeMenu() {
        try {
            Map<String, BeverageFactory> factories = factoryManager.getAvailableBeverages();

            for (String key : factories.keySet()) {
                menu.put(key, factories.get(key));
            }
        } catch (Exception e) {
            System.err.println("ERROR initializing menu: " + e.getMessage());
            e.printStackTrace();
        }
    }

    private void initializeAliases() {
        // Алиасы для поиска напитков
        beverageAliases.put("espresso", Arrays.asList("экспрессо", "эспрессо", "espresso", "ekspresso", "expresso", "эспрессо"));
        beverageAliases.put("latte", Arrays.asList("латте", "latte", "латтемакиато", "lattemacchiato"));
        beverageAliases.put("cappuccino", Arrays.asList("капучино", "cappuccino", "капуччино", "cappuchino"));
        beverageAliases.put("tea", Arrays.asList("чай", "tea", "чёрныйчай", "blacktea", "зелёныйчай", "greentea"));
        beverageAliases.put("hotchocolate", Arrays.asList("горячийшоколад", "hotchocolate", "какао", "cocoa", "шоколад"));
        beverageAliases.put("americano", Arrays.asList("американо", "americano", "американко"));
        beverageAliases.put("macchiato", Arrays.asList("макиато", "macchiato", "маккиато"));
    }

    public Beverage createBeverage(String type) {

        if (type == null || type.trim().isEmpty()) {
            throw new IllegalArgumentException("Beverage type cannot be null or empty");
        }

        String searchType = normalizeString(type);

        BeverageFactory factory = menu.get(searchType);
        if (factory != null) {
            return factory.createBeverage();
        }

        factory = findBeverageByAliases(searchType);
        if (factory != null) {
            return factory.createBeverage();
        }

        factory = findBeverageByPartialMatch(searchType);
        if (factory != null) {
            return factory.createBeverage();
        }

        factory = findBeverageCaseInsensitive(searchType);
        if (factory != null) {
            return factory.createBeverage();
        }

        List<String> similar = findSimilarBeverages(type);
        String errorMessage = String.format(
                "Beverage '%s' not found. Available beverages: %s",
                type,
                getAvailableBeverages()
        );

        if (!similar.isEmpty()) {
            errorMessage += String.format("\nDid you mean: %s?", similar);
        }

        throw new IllegalArgumentException(errorMessage);
    }

    private String normalizeString(String input) {
        return input.toLowerCase()
                .replace(" ", "")
                .replace("-", "")
                .replace("_", "")
                .trim();
    }

    private BeverageFactory findBeverageByAliases(String searchType) {
        for (Map.Entry<String, List<String>> entry : beverageAliases.entrySet()) {
            if (entry.getValue().contains(searchType)) {
                BeverageFactory factory = menu.get(entry.getKey());
                if (factory != null) {
                    return factory;
                }
            }
        }
        return null;
    }

    private BeverageFactory findBeverageByPartialMatch(String searchType) {
        for (String key : menu.keySet()) {
            if (key.contains(searchType) || searchType.contains(key)) {
                return menu.get(key);
            }
        }

        for (Map.Entry<String, List<String>> entry : beverageAliases.entrySet()) {
            for (String alias : entry.getValue()) {
                if (alias.contains(searchType) || searchType.contains(alias)) {
                    BeverageFactory factory = menu.get(entry.getKey());
                    if (factory != null) {
                        return factory;
                    }
                }
            }
        }

        return null;
    }

    private BeverageFactory findBeverageCaseInsensitive(String searchType) {
        for (String key : menu.keySet()) {
            if (key.equalsIgnoreCase(searchType)) {
                return menu.get(key);
            }
        }
        return null;
    }

    public List<String> getAvailableBeverages() {
        return new ArrayList<>(menu.keySet());
    }


    public Beverage getBeverageSample(String type) {
        return createBeverage(type);
    }

    public Map<String, String> getMenuWithDescriptions() {
        Map<String, String> menuWithDesc = new LinkedHashMap<>();
        for (String key : menu.keySet()) {
            Beverage sample = menu.get(key).createBeverage();
            menuWithDesc.put(key, sample.getDescription() + " - $" + sample.getCost());
        }
        return menuWithDesc;
    }

    public Map<String, Double> getMenuWithPrices() {
        Map<String, Double> menuWithPrices = new LinkedHashMap<>();
        for (String key : menu.keySet()) {
            Beverage sample = menu.get(key).createBeverage();
            menuWithPrices.put(key, sample.getCost());
        }
        return menuWithPrices;
    }

    public boolean isBeverageAvailable(String type) {
        try {
            createBeverage(type);
            return true;
        } catch (IllegalArgumentException e) {
            return false;
        }
    }

    public List<String> findSimilarBeverages(String type) {
        if (type == null || type.trim().isEmpty()) {
            return Collections.emptyList();
        }

        String searchType = normalizeString(type);
        List<String> similar = new ArrayList<>();

        for (String beverage : getAvailableBeverages()) {
            if (beverage.toLowerCase().contains(searchType) ||
                    searchType.contains(beverage.toLowerCase())) {
                similar.add(beverage);
            }
        }

        for (Map.Entry<String, List<String>> entry : beverageAliases.entrySet()) {
            for (String alias : entry.getValue()) {
                if (alias.contains(searchType) || searchType.contains(alias)) {
                    if (!similar.contains(entry.getKey())) {
                        similar.add(entry.getKey());
                    }
                }
            }
        }

        return similar;
    }

    public void printMenu() {
        System.out.println("Меню");
        Map<String, String> menuWithDesc = getMenuWithDescriptions();
        int index = 1;
        for (Map.Entry<String, String> entry : menuWithDesc.entrySet()) {
            System.out.printf("%d. %s: %s%n", index++, entry.getKey(), entry.getValue());
        }
    }

    public void printDetailedMenu() {
        System.out.println("=== 🍽️ ПОДРОБНОЕ МЕНЮ ===");
        for (String key : menu.keySet()) {
            Beverage sample = menu.get(key).createBeverage();
            System.out.printf("• %s (%s)%n", sample.getName(), key);
            System.out.printf("  %s%n", sample.getDescription());
            System.out.printf("  Базовая цена: $%.2f%n", sample.getCost());
            System.out.printf("  Алиасы: %s%n", String.join(", ",
                    beverageAliases.getOrDefault(key, Collections.singletonList("нет"))));
            System.out.println();
        }
    }

    public void printMenuDebug() {

        for (String key : menu.keySet()) {
            Beverage sample = menu.get(key).createBeverage();
        }
    }

    public int getMenuSize() {
        return menu.size();
    }

    public double getAveragePrice() {
        double total = 0;
        for (String key : menu.keySet()) {
            Beverage sample = menu.get(key).createBeverage();
            total += sample.getCost();
        }
        return menu.isEmpty() ? 0 : total / menu.size();
    }

    public String getMostExpensiveBeverage() {
        String mostExpensive = null;
        double maxPrice = 0;

        for (String key : menu.keySet()) {
            Beverage sample = menu.get(key).createBeverage();
            if (sample.getCost() > maxPrice) {
                maxPrice = sample.getCost();
                mostExpensive = key;
            }
        }

        return mostExpensive != null ?
                String.format("%s - $%.2f", mostExpensive, maxPrice) : "No beverages";
    }

    public String getCheapestBeverage() {
        String cheapest = null;
        double minPrice = Double.MAX_VALUE;

        for (String key : menu.keySet()) {
            Beverage sample = menu.get(key).createBeverage();
            if (sample.getCost() < minPrice) {
                minPrice = sample.getCost();
                cheapest = key;
            }
        }

        return cheapest != null ?
                String.format("%s - $%.2f", cheapest, minPrice) : "No beverages";
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton cannot be cloned");
    }

    public static void resetInstance() {
        instance = null;
    }
}