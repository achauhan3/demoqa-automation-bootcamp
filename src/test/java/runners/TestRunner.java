package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import org.testng.annotations.DataProvider;

/**
 * Day 4: Cucumber BDD &amp; CI/CD
 * Topic: TestNG + Cucumber Runner
 * Sub-topic: Code Step 21 — Parallel Scenario Execution &amp; HTML Reporting
 * Slides: 57–58
 * DemoQA URL: https://demoqa.com/
 *
 * <p>Warning: {@code @DataProvider(parallel = true)} defaults to 10 threads.
 * Cap thread count on laptops/CI with {@code -Ddataproviderthreadcount=2}.</p>
 */
@CucumberOptions(
        features = "src/test/resources/features",
        glue = "stepdefs",
        plugin = {"pretty", "html:target/cucumber-report.html"},
        monochrome = true
)
public class TestRunner extends AbstractTestNGCucumberTests {

    @Override
    @DataProvider(parallel = true)
    public Object[][] scenarios() {
        return super.scenarios();
    }
}
