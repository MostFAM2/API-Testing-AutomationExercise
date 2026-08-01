package utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

/**
 * Utility class to read properties files.
 */
public class PropertiesReader {

    private static Properties configProps = new Properties();
    private static Properties envProps = new Properties();

    static {
        try {
            // Load API config
            configProps.load(new FileInputStream("src/main/resources/config.properties"));
            // Load Environment config
            envProps.load(new FileInputStream("src/main/resources/environment.properties"));
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Failed to load properties files.");
        }
    }

    /** Get value from config.properties */
    public static String getConfigProperty(String key) {
        return configProps.getProperty(key);
    }

    /** Get value from environment.properties */
    public static String getEnvProperty(String key) {
        return envProps.getProperty(key);
    }

    /** Build full URL: base URL + endpoint */
    public static String getFullUrl(String endpointKey) {
        return configProps.getProperty("base.url") + configProps.getProperty(endpointKey);
    }
}