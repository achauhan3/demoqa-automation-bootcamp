package factory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: Thread-Safe DriverFactory with ThreadLocal
 * Slide #(s): 43
 * Target URL: https://demoqa.com/
 *
 * <p>Stores one {@link WebDriver} instance per thread so parallel TestNG suites
 * ({@code parallel="methods"}) never share or overwrite each other's browser session.
 * Pass {@code -Dheadless=true} on the Maven command line for CI/headless execution.
 */
public final class DriverFactory {

    private static final ThreadLocal<WebDriver> tlDriver = new ThreadLocal<>();

    private DriverFactory() {
        // Utility class — prevent instantiation.
    }

    /**
     * Initializes a new Chrome-only {@link ChromeDriver} for the current thread.
     * Supports headless mode via {@code -Dheadless=true}.
     *
     * <p>Note: This bootcamp factory intentionally creates Chrome sessions only
     * (while {@code config.properties} keeps {@code browser=chrome} for the Day 1
     * {@code ConfigReaderDemo}). If a driver already exists on the current thread,
     * it is cleanly quit first to prevent orphaned browser processes.</p>
     */
    public static void initDriver() {
        if (getDriver() != null) {
            quitDriver();
        }

        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "false"));
        ChromeOptions options = new ChromeOptions();

        if (headless) {
            options.addArguments(
                    "--headless=new",
                    "--window-size=1920,1080",
                    "--no-sandbox",
                    "--disable-dev-shm-usage"
            );
        }

        WebDriver driver = new ChromeDriver(options);
        tlDriver.set(driver);

        if (!headless) {
            getDriver().manage().window().maximize();
        }
    }

    /**
     * Returns the {@link WebDriver} bound to the current thread, or {@code null}
     * if {@link #initDriver()} has not been called yet.
     */
    public static WebDriver getDriver() {
        return tlDriver.get();
    }

    /**
     * Safely quits the current thread's browser and clears the {@link ThreadLocal}
     * slot to prevent memory leaks across pooled worker threads.
     */
    public static void quitDriver() {
        WebDriver driver = tlDriver.get();
        if (driver != null) {
            try {
                driver.quit();
            } finally {
                tlDriver.remove();
            }
        }
    }
}
