package stepdefs;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import logging.ThreadLogBuffer;
import java.nio.charset.StandardCharsets;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriverException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

/**
 * Day 4: Cucumber BDD &amp; CI/CD
 * Topic: Hooks &amp; Failure Screenshots
 * Sub-topic: Code Step 20 — Scenario Lifecycle, PNG Attachment &amp; Execution Log Attachment
 * Slide: 56
 * DemoQA URL: https://demoqa.com/
 *
 * <p>Always import {@code @Before} and {@code @After} from {@code io.cucumber.java},
 * NOT {@code org.testng.annotations}.</p>
 */
public class Hooks {

    private static final Logger log = LoggerFactory.getLogger(Hooks.class);
    private static final ThreadLocal<Long> START_TIME_MS = new ThreadLocal<>();

    @Before
    public void setUp(Scenario scenario) {
        MDC.put("test", scenario.getName());
        ThreadLogBuffer.start();
        START_TIME_MS.set(System.currentTimeMillis());
        log.info("=== SCENARIO START: '{}' | tags={} ===", scenario.getName(), scenario.getSourceTagNames());
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        long elapsedMs = System.currentTimeMillis() - (START_TIME_MS.get() != null ? START_TIME_MS.get() : System.currentTimeMillis());
        try {
            if (scenario.isFailed() && DriverFactory.getDriver() != null) {
                try {
                    byte[] png = ((TakesScreenshot) DriverFactory.getDriver())
                            .getScreenshotAs(OutputType.BYTES);
                    scenario.attach(png, "image/png", "Failure Screenshot");
                    log.info("Attached failure screenshot ({} bytes) to Cucumber report", png.length);
                } catch (WebDriverException e) {
                    log.warn("Could not capture failure screenshot for scenario '{}': {}",
                            scenario.getName(), e.getMessage());
                }
            }
            log.info("=== SCENARIO END: '{}' | status={} | duration={} ms ===",
                    scenario.getName(), scenario.getStatus(), elapsedMs);
        } finally {
            try {
                DriverFactory.quitDriver();
            } finally {
                String scenarioLogs = ThreadLogBuffer.consume();
                if (!scenarioLogs.isBlank()) {
                    scenario.attach(
                            scenarioLogs.getBytes(StandardCharsets.UTF_8),
                            "text/plain",
                            "Execution Logs"
                    );
                }
                START_TIME_MS.remove();
                MDC.remove("test");
            }
        }
    }
}
