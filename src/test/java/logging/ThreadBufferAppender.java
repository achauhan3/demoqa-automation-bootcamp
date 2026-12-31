package logging;

import ch.qos.logback.classic.PatternLayout;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;

/**
 * Custom Logback appender that mirrors formatted log events into {@link ThreadLogBuffer}
 * so Cucumber ({@code target/cucumber-report.html}) and TestNG
 * ({@code target/surefire-reports/emailable-report.html} / {@code index.html})
 * automatically include full structured execution logs inside their HTML reports.
 */
public class ThreadBufferAppender extends AppenderBase<ILoggingEvent> {

    private String pattern = "%d{HH:mm:ss.SSS} [%thread] %-5level %logger{24} - %msg%n";
    private PatternLayout layout;

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    @Override
    public void start() {
        layout = new PatternLayout();
        layout.setContext(getContext());
        layout.setPattern(pattern);
        layout.start();
        super.start();
    }

    @Override
    protected void append(ILoggingEvent eventObject) {
        if (!isStarted() || !ThreadLogBuffer.isActive()) {
            return;
        }
        ThreadLogBuffer.append(layout.doLayout(eventObject));
    }

    @Override
    public void stop() {
        if (layout != null) {
            layout.stop();
        }
        super.stop();
    }
}
