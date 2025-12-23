package rateLimiterJava.src.models;

/**
 * Clock abstraction for testable time.
 * Allows injecting fake time in tests while using system time in production.
 */
public interface Clock {
    /**
     * Returns the current time in milliseconds.
     */
    long nowMs();
}
