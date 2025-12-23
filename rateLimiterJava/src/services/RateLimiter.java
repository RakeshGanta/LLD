package rateLimiterJava.src.services;

import rateLimiterJava.src.models.RateLimitDecision;

/**
 * Rate limiter interface.
 * Determines whether a request should be allowed based on the key.
 */
public interface RateLimiter {
    /**
     * Checks if a request should be allowed for the given key.
     * 
     * @param key The identifier (e.g., userId, API key)
     * @return RateLimitDecision containing detailed information about the decision
     * @throws IllegalArgumentException if key is null or empty, or if config is invalid
     */
    RateLimitDecision allow(String key);
}
