package stepdefs;

import factory.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Day 4: Cucumber BDD &amp; CI/CD
 * Topic: Hooks &amp; Failure Screenshots
 * Sub-topic: Code Step 20 — Scenario Lifecycle &amp; PNG Byte Attachment
 * Slide: 56
 * DemoQA URL: https://demoqa.com/
 *
 * <p>Always import {@code @Before} and {@code @After} from {@code io.cucumber.java},
 * NOT {@code org.testng.annotations}.</p>
 */
public class Hooks {

    @Before
    public void setUp() {
        DriverFactory.initDriver();
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            if (scenario.isFailed() && DriverFactory.getDriver() != null) {
                byte[] png = ((TakesScreenshot) DriverFactory.getDriver())
                        .getScreenshotAs(OutputType.BYTES);
                scenario.attach(png, "image/png", "Failure Screenshot");
            }
        } finally {
            DriverFactory.quitDriver();
        }
    }
}
