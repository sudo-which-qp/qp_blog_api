package dev.godsendjoseph.qp_blog_api.logging;

import ch.qos.logback.classic.pattern.ThrowableHandlingConverter;
import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.classic.spi.IThrowableProxy;
import ch.qos.logback.classic.spi.StackTraceElementProxy;
import ch.qos.logback.classic.spi.ThrowableProxyUtil;

/**
 * Replaces Logback's full stack trace with the part you actually need:
 * the root cause (class + message on one line) and the first frame in your own code.
 *
 * Set LOG_FULL_TRACE=true in the environment to get the normal full trace back.
 */
public class RootCauseConverter extends ThrowableHandlingConverter {

    private static final String APP_PACKAGE = "dev.godsendjoseph.qp_blog_api";
    private static final int MAX_MESSAGE_LENGTH = 500;

    @Override
    public String convert(ILoggingEvent event) {
        IThrowableProxy proxy = event.getThrowableProxy();
        if (proxy == null) {
            return "";
        }

        // Escape hatch for hard bugs: full stack trace, same as Logback's default
        if ("true".equalsIgnoreCase(System.getenv("LOG_FULL_TRACE"))) {
            return "\n" + ThrowableProxyUtil.asString(proxy);
        }

        // Spring wraps errors in layers (BeanCreationException -> ... -> real cause).
        // The innermost cause is the real error.
        IThrowableProxy root = proxy;
        while (root.getCause() != null) {
            root = root.getCause();
        }

        StringBuilder out = new StringBuilder();
        out.append("\n    caused by: ")
                .append(root.getClassName())
                .append(": ")
                .append(oneLine(root.getMessage()));

        String location = findAppFrame(proxy);
        if (location != null) {
            out.append("\n    at ").append(location);
        }
        return out.toString();
    }

    // First stack frame inside your own package, searching from the outermost exception inwards.
    // Returns null when the error happens entirely inside the framework (e.g. at startup).
    private String findAppFrame(IThrowableProxy proxy) {
        for (IThrowableProxy current = proxy; current != null; current = current.getCause()) {
            StackTraceElementProxy[] frames = current.getStackTraceElementProxyArray();
            if (frames == null) {
                continue;
            }
            for (StackTraceElementProxy frame : frames) {
                String line = frame.getStackTraceElement().toString();
                if (line.startsWith(APP_PACKAGE)) {
                    return line;
                }
            }
        }
        return null;
    }

    // Some messages span several lines (Postgres errors do). Keep them on one line.
    private String oneLine(String message) {
        if (message == null) {
            return "";
        }
        String collapsed = message.replaceAll("\\s*\\R\\s*", " | ").trim();
        return collapsed.length() > MAX_MESSAGE_LENGTH
                ? collapsed.substring(0, MAX_MESSAGE_LENGTH) + "..."
                : collapsed;
    }
}