package day03_testng_pom.s01_lifecycle;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

/**
 * Day 3 | Topic: TestNG Framework &amp; Page Object Model
 * Sub-topic: TestNG Annotation Execution Order (All 9 Lifecycle Annotations)
 * Slide #(s): 39
 * Target URL: https://demoqa.com/ (conceptual — no browser launched)
 *
 * <p>Run with two {@code @Test} methods so students can watch
 * {@code @BeforeMethod -> @Test -> @AfterMethod} repeat for every test method while
 * Suite/Test/Class hooks execute once.
 */
public class TestngLifecycleDemoTest {

    @BeforeSuite
    public void beforeSuite() {
        System.out.println("1. @BeforeSuite   — Report setup & global config (runs once)");
    }

    @BeforeTest
    public void beforeTest() {
        System.out.println("2. @BeforeTest    — <test> tag initialization in testng.xml (runs once)");
    }

    @BeforeClass
    public void beforeClass() {
        System.out.println("3. @BeforeClass   — Class-level fixture setup (runs once)");
    }

    @BeforeMethod
    public void beforeMethod() {
        System.out.println("4. @BeforeMethod  — Launch fresh isolated browser (before EACH @Test)");
    }

    @Test
    public void firstTest() {
        System.out.println("5. @Test          — Executing firstTest()");
        Assert.assertTrue(true, "Sample sanity check passed");
    }

    @Test
    public void secondTest() {
        System.out.println("5. @Test          — Executing secondTest()");
        Assert.assertEquals("DEMOQA", "DEMOQA", "Page title expectation");
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod() {
        System.out.println("6. @AfterMethod   — Quit browser & clean ThreadLocal (after EACH @Test)");
    }

    @AfterClass
    public void afterClass() {
        System.out.println("7. @AfterClass    — Class teardown & memory cleanup (runs once)");
    }

    @AfterTest
    public void afterTest() {
        System.out.println("8. @AfterTest     — <test> scope teardown (runs once)");
    }

    @AfterSuite
    public void afterSuite() {
        System.out.println("9. @AfterSuite    — Flush suite reports & metrics (runs once)");
    }
}
