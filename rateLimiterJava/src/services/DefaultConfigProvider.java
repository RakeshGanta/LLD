package rateLimiterJava.src.services;

import rateLimiterJava.src.models.BucketConfig;

/**
 * Simple config provider that returns the same default policy for all keys.
 */
public class DefaultConfigProvider implements ConfigProvider {
    private final BucketConfig defaultConfig;

    public DefaultConfigProvider(BucketConfig defaultConfig) {
        this.defaultConfig = defaultConfig;
    }

    @Override
    public BucketConfig getConfig(String key) {
        return defaultConfig;
    }
}
