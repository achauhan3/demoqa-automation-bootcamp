package config;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

/**
 * Day 1 — Core Java & Selenium Setup
 * Topic: Externalized Configuration (Properties Loader)
 * Sub-topic: Loading config.properties once via static initializer
 * Slide(s): 13
 * Target URL: https://demoqa.com/ (configured via base.url)
 */
public final class ConfigReader {

    private static final String CONFIG_FILE = "config.properties";
    private static final Properties PROPS = new Properties();

    static {
        try (InputStream is = ConfigReader.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (is == null) {
                throw new RuntimeException("config.properties not found on classpath");
            }
            PROPS.load(is);
        } catch (IOException e) {
            throw new RuntimeException("Failed to load " + CONFIG_FILE, e);
        }
    }

    private ConfigReader() {
        // Utility class — prevent instantiation
    }

    /**
     * Returns the property value for the given key from config.properties,
     * or {@code null} if the key is not defined.
     *
     * @param key property name (e.g., "base.url", "browser")
     * @return configured value or null
     */
    public static String get(String key) {
        return PROPS.getProperty(key);
    }
}
