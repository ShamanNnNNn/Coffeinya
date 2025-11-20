import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class AppConfig  {
/*    private static AppConfig instance;
    private Properties properties;

    private AppConfig() {
        properties = new Properties();
        loadConfiguration();
    }

    public static synchronized AppConfig getInstance() {
        if (instance == null) {
            instance = new AppConfig();
        }
        return instance;
    }

    private void loadConfiguration() {
        try {
            properties.load(new FileInputStream("coffeeshop.properties"));
        } catch (IOException e) {
            setDefaultProperties();
        }
    }

    private void setDefaultProperties() {
        properties.setProperty("shop.name", "Coffee Shop");
        properties.setProperty("currency", "USD");
        properties.setProperty("max.order.items", "10");
        properties.setProperty("notification.enabled", "true");
    }

    public String getShopName() {
        return properties.getProperty("shop.name");
    }

    public double getTaxRate() {
        return Double.parseDouble(properties.getProperty("tax.rate"));
    }

    public String getCurrency() {
        return properties.getProperty("currency");
    }

    public int getMaxOrderItems() {
        return Integer.parseInt(properties.getProperty("max.order.items"));
    }

    public boolean isNotificationEnabled() {
        return Boolean.parseBoolean(properties.getProperty("notification.enabled"));
    }

    // Запрещаем клонирование
    @Override
    protected Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Singleton cannot be cloned");
    }*/
}