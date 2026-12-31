package logging;

/**
 * Thread-scoped log buffer backing HTML report log attachments.
 *
 * <p>Parallel TestNG tests and Cucumber scenarios each run on their own thread.
 * Calling {@link #start()} before a test/scenario and {@link #consume()} in teardown
 * guarantees logs from concurrent threads never mix and no {@link ThreadLocal} memory leaks.</p>
 */
public final class ThreadLogBuffer {

    private static final int MAX_BUFFER_CHARS = 200_000;
    private static final ThreadLocal<StringBuilder> BUFFER = new ThreadLocal<>();

    private ThreadLogBuffer() {
        // Utility class
    }

    /** Starts (or resets) log capture for the current thread. */
    public static void start() {
        BUFFER.set(new StringBuilder());
    }

    /** Returns {@code true} if log capture is currently active on this thread. */
    public static boolean isActive() {
        return BUFFER.get() != null;
    }

    /** Appends a single formatted log line if capture is active on this thread. */
    public static void append(String line) {
        StringBuilder sb = BUFFER.get();
        if (sb == null || line == null) {
            return;
        }
        if (sb.length() < MAX_BUFFER_CHARS) {
            sb.append(line);
            if (!line.endsWith("\n")) {
                sb.append('\n');
            }
        } else if (sb.indexOf("[log buffer truncated]") == -1) {
            sb.append("... [log buffer truncated]\n");
        }
    }

    /** Returns all captured log lines for the current thread and clears the buffer. */
    public static String consume() {
        StringBuilder sb = BUFFER.get();
        BUFFER.remove();
        return (sb == null) ? "" : sb.toString();
    }

    /** Clears the current thread's buffer without returning its contents. */
    public static void clear() {
        BUFFER.remove();
    }
}
