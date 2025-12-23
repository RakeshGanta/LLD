package rateLimiterJava.src.models;

/**
 * Token Bucket implementation for rate limiting.
 * Supports fractional token refill for precise rate control.
 */
public class TokenBucket {
    private final int capacity;
    private final double refillRatePerSecond;
    private double tokens;  // Using double for fractional refill
    private long lastRefillTimestampMs;

    public TokenBucket(int capacity, double refillRatePerSecond, long nowMs) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        if (refillRatePerSecond <= 0) {
            throw new IllegalArgumentException("Refill rate must be greater than 0");
        }
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;
        this.tokens = capacity; // Start with full bucket
        this.lastRefillTimestampMs = nowMs;
    }

    /**
     * Refills the bucket based on elapsed time since last refill.
     * Clamps tokens to capacity to prevent overflow.
     */
    private void refill(long nowMs) {
        long elapsedMs = nowMs - lastRefillTimestampMs;
        if (elapsedMs <= 0) {
            return; // No time has passed or clock went backwards
        }

        double elapsedSeconds = elapsedMs / 1000.0;
        double tokensToAdd = elapsedSeconds * refillRatePerSecond;
        
        // Add tokens and clamp to capacity
        tokens = Math.min(tokens + tokensToAdd, capacity);
        
        // CRITICAL: Update last refill timestamp
        lastRefillTimestampMs = nowMs;
    }

    /**
     * Attempts to consume the specified number of tokens.
     * Refills the bucket first, then checks if enough tokens are available.
     * Returns a RateLimitDecision with detailed information.
     */
    public RateLimitDecision tryConsume(int tokensToConsume, long nowMs) {
        refill(nowMs);
        
        if (tokens >= tokensToConsume) {
            tokens -= tokensToConsume;
            return RateLimitDecision.allowed(tokens, nowMs);
        }
        
        // Calculate retry time based on missing tokens
        double missing = tokensToConsume - tokens;
        double secondsToWait = missing / refillRatePerSecond;
        long retryAfterMs = (long) Math.ceil(secondsToWait * 1000);
        
        return RateLimitDecision.rejected(retryAfterMs, tokens, nowMs);
    }

    // Getters for testing/debugging
    public double getTokens() {
        return tokens;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRefillRatePerSecond() {
        return refillRatePerSecond;
    }
}