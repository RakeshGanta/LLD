package rateLimiterJava.src.models;

/**
 * Configuration for a token bucket.
 * Defines capacity and refill rate for rate limiting policies.
 */
public class BucketConfig {
    private final int capacity;
    private final double refillRatePerSecond;

    public BucketConfig(int capacity, double refillRatePerSecond) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0");
        }
        if (refillRatePerSecond <= 0) {
            throw new IllegalArgumentException("Refill rate must be greater than 0");
        }
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getRefillRatePerSecond() {
        return refillRatePerSecond;
    }

    // Predefined policies for different user types
    public static BucketConfig freeUserPolicy() {
        return new BucketConfig(5, 1.0);
    }

    public static BucketConfig proUserPolicy() {
        return new BucketConfig(20, 5.0);
    }

    public static BucketConfig defaultPolicy() {
        return new BucketConfig(10, 2.0);
    }
}
