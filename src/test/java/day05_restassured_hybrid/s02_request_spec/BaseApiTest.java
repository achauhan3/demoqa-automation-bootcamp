package day05_restassured_hybrid.s02_request_spec;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import logging.RestAssuredLogFilter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.BeforeClass;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Reusable RequestSpecification
 * Sub-topic: Centralized @BeforeClass API Setup (Slide 66)
 * DemoQA Swagger: https://demoqa.com/swagger/
 *
 * <p>Child API test classes extend this base class and call {@code given().spec(reqSpec)}
 * to inherit the base URI, JSON content type, and structured SLF4J HTTP logging
 * (Console, {@code target/logs/automation.log}, and TestNG HTML reports) without duplication.
 */
public class BaseApiTest {

    protected final Logger log = LoggerFactory.getLogger(getClass());
    protected RequestSpecification reqSpec;

    @BeforeClass(alwaysRun = true)
    public void setupApi() {
        String baseUrl = ConfigReader.get("base.url");
        log.info("Initializing RestAssured RequestSpecification for baseUri={}", baseUrl);
        reqSpec = new RequestSpecBuilder()
                .setBaseUri(baseUrl)
                .setContentType(ContentType.JSON)
                .addFilter(new RestAssuredLogFilter())
                .build();
    }
}
