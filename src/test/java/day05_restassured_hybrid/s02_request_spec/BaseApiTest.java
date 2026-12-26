package day05_restassured_hybrid.s02_request_spec;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.LogDetail;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.BeforeClass;

/**
 * Day 5 — RestAssured API &amp; Hybrid Testing
 * Topic: Reusable RequestSpecification
 * Sub-topic: Centralized @BeforeClass API Setup (Slide 66)
 * DemoQA Swagger: https://demoqa.com/swagger/
 *
 * <p>Child API test classes extend this base class and call {@code given().spec(reqSpec)}
 * to inherit the base URI, JSON content type, and URI request logging without duplication.
 */
public class BaseApiTest {

    protected RequestSpecification reqSpec;

    @BeforeClass(alwaysRun = true)
    public void setupApi() {
        reqSpec = new RequestSpecBuilder()
                .setBaseUri(ConfigReader.get("base.url"))
                .setContentType(ContentType.JSON)
                .log(LogDetail.URI)
                .build();
    }
}
