package logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;

/**
 * TestNG listener that adds structured test lifecycle logging and embeds each test's
 * captured SLF4J/Logback log trace directly into TestNG's HTML reports
 * ({@code target/surefire-reports/emailable-report.html} and {@code index.html}).
 *
 * <p>Cucumber's {@code runScenario} method is intentionally left to {@code stepdefs.Hooks}
 * so Cucumber owns scenario-level log attachment inside {@code target/cucumber-report.html}
 * without duplicate or cleared buffers.</p>
 */
public class TestLoggingListener implements ITestListener, ISuiteListener {

    private static final Logger log = LoggerFactory.getLogger(TestLoggingListener.class);
    private static final String MDC_TEST_KEY = "test";

    @Override
    public void onStart(ISuite suite) {
        log.info("=================================================================");
        log.info("SUITE START: {}", suite.getName());
        log.info("=================================================================");
    }

    @Override
    public void onFinish(ISuite suite) {
        log.info("=================================================================");
        log.info("SUITE END: {}", suite.getName());
        log.info("=================================================================");
    }

    @Override
    public void onTestStart(ITestResult result) {
        if (isCucumberScenario(result)) {
            return;
        }
        String label = testLabel(result);
        MDC.put(MDC_TEST_KEY, label);
        ThreadLogBuffer.start();
        log.info("=== TEST START: {} ===", label);
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        if (isCucumberScenario(result)) {
            return;
        }
        long elapsedMs = result.getEndMillis() - result.getStartMillis();
        log.info("=== TEST PASS: {} ({} ms) ===", testLabel(result), elapsedMs);
        flushToTestNgReport(result, "PASS", elapsedMs);
    }

    @Override
    public void onTestFailure(ITestResult result) {
        if (isCucumberScenario(result)) {
            return;
        }
        long elapsedMs = result.getEndMillis() - result.getStartMillis();
        Throwable error = result.getThrowable();
        if (error != null) {
            log.error("=== TEST FAIL: {} ({} ms) — {} ===",
                    testLabel(result), elapsedMs, error.getMessage(), error);
        } else {
            log.error("=== TEST FAIL: {} ({} ms) ===", testLabel(result), elapsedMs);
        }
        flushToTestNgReport(result, "FAIL", elapsedMs);
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        if (isCucumberScenario(result)) {
            return;
        }
        long elapsedMs = result.getEndMillis() - result.getStartMillis();
        String reason = (result.getThrowable() != null) ? result.getThrowable().getMessage() : "skipped";
        log.warn("=== TEST SKIP: {} ({} ms) — {} ===", testLabel(result), elapsedMs, reason);
        flushToTestNgReport(result, "SKIP", elapsedMs);
    }

    private void flushToTestNgReport(ITestResult result, String status, long elapsedMs) {
        try {
            String logs = ThreadLogBuffer.consume();
            if (!logs.isBlank()) {
                // Bind logs to this exact ITestResult so TestNG renders them under Reporter Output.
                Reporter.setCurrentTestResult(result);
                String borderColor = switch (status) {
                    case "PASS" -> "#2E7D5B";
                    case "FAIL" -> "#B91C1C";
                    default -> "#C77D20";
                };
                String html = "<div style='margin:6px 0;font-family:monospace;font-size:12px;'>"
                        + "<strong style='color:" + borderColor + ";'>Execution Logs [" + status + " | "
                        + elapsedMs + " ms] — " + escapeHtml(testLabel(result)) + "</strong>"
                        + "<pre style='background:#F8FAFC;border-left:4px solid " + borderColor
                        + ";padding:8px;margin:4px 0;white-space:pre-wrap;word-break:break-word;"
                        + "max-height:360px;overflow:auto;border:1px solid #E2E8F0;border-left-width:4px;'>"
                        + escapeHtml(logs)
                        + "</pre></div>";
                Reporter.log(html, false);
            }
        } finally {
            MDC.remove(MDC_TEST_KEY);
            ThreadLogBuffer.clear();
        }
    }

    private boolean isCucumberScenario(ITestResult result) {
        return result.getMethod() != null && "runScenario".equals(result.getMethod().getMethodName());
    }

    private String testLabel(ITestResult result) {
        String className = (result.getTestClass() != null)
                ? result.getTestClass().getRealClass().getSimpleName()
                : "UnknownClass";
        String methodName = (result.getMethod() != null)
                ? result.getMethod().getMethodName()
                : "unknownMethod";
        return className + "." + methodName;
    }

    private String escapeHtml(String raw) {
        return raw.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
