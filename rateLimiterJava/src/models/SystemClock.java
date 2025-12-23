package rateLimiterJava.src.models;

/**
 * Production implementation of Clock using system time.
 */
public class SystemClock implements Clock {
    @Override
    public long nowMs() {
        return System.currentTimeMillis();
    }
}
