package rateLimiterJava.src.models;

/**
 * Result object returned by the rate limiter.
 * Provides detailed information about the rate limiting decision.
 */
public class RateLimitDecision {
    private final boolean allowed;
    private final long retryAfterMs;
    private final double tokensRemaining;
    private final long evaluatedAtMs;

    public RateLimitDecision(boolean allowed, long retryAfterMs, double tokensRemaining, long evaluatedAtMs) {
        this.allowed = allowed;
        this.retryAfterMs = retryAfterMs;
        this.tokensRemaining = tokensRemaining;
        this.evaluatedAtMs = evaluatedAtMs;
    }

    public boolean isAllowed() {
        return allowed;
    }

    public long getRetryAfterMs() {
        return retryAfterMs;
    }

    public double getTokensRemaining() {
        return tokensRemaining;
    }

    public long getEvaluatedAtMs() {
        return evaluatedAtMs;
    }

    @Override
    public String toString() {
        if (allowed) {
            return String.format("ALLOWED (tokens remaining: %.2f)", tokensRemaining);
        } else {
            return String.format("REJECTED (retry after: %dms, tokens: %.2f)", retryAfterMs, tokensRemaining);
        }
    }

    // Factory methods for cleaner creation
    public static RateLimitDecision allowed(double tokensRemaining, long evaluatedAtMs) {
        return new RateLimitDecision(true, 0, tokensRemaining, evaluatedAtMs);
    }

    public static RateLimitDecision rejected(long retryAfterMs, double tokensRemaining, long evaluatedAtMs) {
        return new RateLimitDecision(false, retryAfterMs, tokensRemaining, evaluatedAtMs);
    }
}
