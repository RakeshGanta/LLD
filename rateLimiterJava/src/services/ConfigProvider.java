package rateLimiterJava.src.services;

import rateLimiterJava.src.models.BucketConfig;

/**
 * Provider for bucket configurations based on key.
 * Allows different rate limiting policies for different users/keys.
 */
public interface ConfigProvider {
    /**
     * Returns the bucket configuration for the given key.
     * 
     * @param key The identifier (e.g., userId, API key)
     * @return BucketConfig for this key
     */
    BucketConfig getConfig(String key);
}
