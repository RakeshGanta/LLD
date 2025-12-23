package rateLimiterJava.src.services;

import rateLimiterJava.src.models.BucketConfig;
import rateLimiterJava.src.models.Clock;
import rateLimiterJava.src.models.RateLimitDecision;
import rateLimiterJava.src.models.TokenBucket;

import java.util.HashMap;
import java.util.Map;

/**
 * In-memory rate limiter using token bucket algorithm.
 * Stores a separate bucket for each key (userId, API key, etc.)
 */
public class InMemoryRateLimiter implements RateLimiter {
    private final Map<String, TokenBucket> buckets;
    private final ConfigProvider configProvider;
    private final Clock clock;

    public InMemoryRateLimiter(ConfigProvider configProvider, Clock clock) {
        this.buckets = new HashMap<>();
        this.configProvider = configProvider;
        this.clock = clock;
    }

    @Override
    public RateLimitDecision allow(String key) {
        // Validation: key must not be null or blank
        if (key == null || key.trim().isEmpty()) {
            throw new IllegalArgumentException("Key cannot be null or empty");
        }

        long nowMs = clock.nowMs();
        
        // Get or create bucket for this key
        TokenBucket bucket = buckets.get(key);
        if (bucket == null) {
            BucketConfig config = configProvider.getConfig(key);
            
            // Validation: config must not be null
            if (config == null) {
                throw new IllegalArgumentException("BucketConfig cannot be null for key: " + key);
            }
            
            // TokenBucket constructor will validate capacity and refillRate
            try {
                bucket = new TokenBucket(
                    config.getCapacity(),
                    config.getRefillRatePerSecond(),
                    nowMs
                );
                buckets.put(key, bucket);
            } catch (IllegalArgumentException e) {
                // Re-throw with more context
                throw new IllegalArgumentException("Invalid bucket configuration for key '" + key + "': " + e.getMessage(), e);
            }
        }

        // Delegate to TokenBucket for business logic
        return bucket.tryConsume(1, nowMs);
    }

    // For testing/debugging
    public int getBucketCount() {
        return buckets.size();
    }
}
