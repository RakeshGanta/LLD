package rateLimiterJava.src;

import rateLimiterJava.src.models.BucketConfig;
import rateLimiterJava.src.models.Clock;
import rateLimiterJava.src.models.RateLimitDecision;
import rateLimiterJava.src.models.SystemClock;
import rateLimiterJava.src.services.ConfigProvider;
import rateLimiterJava.src.services.DefaultConfigProvider;
import rateLimiterJava.src.services.InMemoryRateLimiter;
import rateLimiterJava.src.services.RateLimiter;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== Token Bucket Rate Limiter v2 Demo ===\n");

        // Demo 1: Basic rate limiting with detailed decisions
        demo1BasicRateLimiting();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 2: Multiple policies (free vs pro users)
        demo2MultiplePolicies();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 3: Refill behavior over time
        demo3RefillBehavior();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 4: Retry logic demonstration (NEW in v2)
        demo4RetryLogic();

        System.out.println("\n" + "=".repeat(50) + "\n");

        // Demo 5: Validation demonstration (NEW in v2)
        demo5Validation();
    }

    /**
     * Demo 1: Basic rate limiting with detailed decisions
     * - Capacity: 5 tokens
     * - Refill rate: 1 token/second
     * - Shows immediate burst and rejection with retry information
     */
    private static void demo1BasicRateLimiting() throws InterruptedException {
        System.out.println("Demo 1: Basic Rate Limiting (capacity=5, refill=1/sec)");
        System.out.println("-".repeat(50));

        BucketConfig config = new BucketConfig(5, 1.0);
        ConfigProvider configProvider = new DefaultConfigProvider(config);
        Clock clock = new SystemClock();
        RateLimiter rateLimiter = new InMemoryRateLimiter(configProvider, clock);

        String userId = "user123";

        // Try 5 immediate requests - should all succeed
        System.out.println("Making 5 immediate requests:");
        for (int i = 1; i <= 5; i++) {
            RateLimitDecision decision = rateLimiter.allow(userId);
            System.out.println("  Request " + i + ": " + decision);
        }

        // 6th request should be rejected with retry info
        System.out.println("\nMaking 6th request (should be rejected):");
        RateLimitDecision decision = rateLimiter.allow(userId);
        System.out.println("  Request 6: " + decision);

        // Wait ~1 second for refill
        System.out.println("\nWaiting 1 second for token refill...");
        Thread.sleep(1000);

        // Should allow 1 more request after refill
        System.out.println("Making request after refill:");
        decision = rateLimiter.allow(userId);
        System.out.println("  Request 7: " + decision);
    }

    /**
     * Demo 2: Multiple policies for different user types
     */
    private static void demo2MultiplePolicies() {
        System.out.println("Demo 2: Multiple Policies (Free vs Pro Users)");
        System.out.println("-".repeat(50));

        // Custom config provider that distinguishes user types
        ConfigProvider configProvider = new ConfigProvider() {
            private final Map<String, BucketConfig> configs = new HashMap<>();

            {
                configs.put("free_user", BucketConfig.freeUserPolicy());
                configs.put("pro_user", BucketConfig.proUserPolicy());
            }

            @Override
            public BucketConfig getConfig(String key) {
                return configs.getOrDefault(key, BucketConfig.defaultPolicy());
            }
        };

        Clock clock = new SystemClock();
        RateLimiter rateLimiter = new InMemoryRateLimiter(configProvider, clock);

        // Free user: capacity=5, refill=1/sec
        System.out.println("\nFree User (capacity=5, refill=1/sec):");
        testUser(rateLimiter, "free_user", 7);

        // Pro user: capacity=20, refill=5/sec
        System.out.println("\nPro User (capacity=20, refill=5/sec):");
        testUser(rateLimiter, "pro_user", 22);
    }

    /**
     * Demo 3: Refill behavior over time
     */
    private static void demo3RefillBehavior() throws InterruptedException {
        System.out.println("Demo 3: Refill Behavior Over Time");
        System.out.println("-".repeat(50));

        BucketConfig config = new BucketConfig(10, 2.0); // 2 tokens per second
        ConfigProvider configProvider = new DefaultConfigProvider(config);
        Clock clock = new SystemClock();
        RateLimiter rateLimiter = new InMemoryRateLimiter(configProvider, clock);

        String userId = "user456";

        // Consume all 10 tokens
        System.out.println("Consuming all 10 tokens:");
        int successCount = 0;
        for (int i = 1; i <= 12; i++) {
            RateLimitDecision decision = rateLimiter.allow(userId);
            if (decision.isAllowed()) successCount++;
        }
        System.out.println("  " + successCount + " requests allowed, " + (12 - successCount) + " rejected");

        // Wait 2.5 seconds (should refill 5 tokens at 2/sec)
        System.out.println("\nWaiting 2.5 seconds (should refill ~5 tokens at 2/sec)...");
        Thread.sleep(2500);

        // Try 6 requests - 5 should succeed, 1 should fail
        System.out.println("Making 6 requests after refill:");
        successCount = 0;
        for (int i = 1; i <= 6; i++) {
            RateLimitDecision decision = rateLimiter.allow(userId);
            System.out.println("  Request " + i + ": " + decision);
            if (decision.isAllowed()) successCount++;
        }
        System.out.println("  Total: " + successCount + " allowed, " + (6 - successCount) + " rejected");
    }

    /**
     * Demo 4: Retry logic demonstration (NEW in v2)
     * Shows how clients can use retryAfterMs to implement smart retry logic
     */
    private static void demo4RetryLogic() throws InterruptedException {
        System.out.println("Demo 4: Retry Logic (NEW in v2)");
        System.out.println("-".repeat(50));

        BucketConfig config = new BucketConfig(3, 2.0); // 3 tokens, 2/sec refill
        ConfigProvider configProvider = new DefaultConfigProvider(config);
        Clock clock = new SystemClock();
        RateLimiter rateLimiter = new InMemoryRateLimiter(configProvider, clock);

        String userId = "user789";

        // Exhaust all tokens
        System.out.println("Exhausting all 3 tokens:");
        for (int i = 1; i <= 3; i++) {
            RateLimitDecision decision = rateLimiter.allow(userId);
            System.out.println("  Request " + i + ": " + decision);
        }

        // Try one more - should be rejected with retry info
        System.out.println("\nAttempting request when bucket is empty:");
        RateLimitDecision decision = rateLimiter.allow(userId);
        System.out.println("  " + decision);
        
        if (!decision.isAllowed()) {
            long retryAfter = decision.getRetryAfterMs();
            System.out.println("  Client should retry after: " + retryAfter + "ms");
            
            // Smart retry: wait for the suggested time
            System.out.println("\nWaiting " + retryAfter + "ms as suggested...");
            Thread.sleep(retryAfter);
            
            System.out.println("Retrying after waiting:");
            decision = rateLimiter.allow(userId);
            System.out.println("  " + decision);
        }
    }

    /**
     * Demo 5: Validation demonstration (NEW in v2)
     * Shows strong validation for invalid inputs
     */
    private static void demo5Validation() {
        System.out.println("Demo 5: Validation (NEW in v2)");
        System.out.println("-".repeat(50));

        BucketConfig config = new BucketConfig(10, 2.0);
        ConfigProvider configProvider = new DefaultConfigProvider(config);
        Clock clock = new SystemClock();
        RateLimiter rateLimiter = new InMemoryRateLimiter(configProvider, clock);

        // Test 1: Null key
        System.out.println("\nTest 1: Null key");
        try {
            rateLimiter.allow(null);
            System.out.println("  ✗ Should have thrown exception");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ Caught exception: " + e.getMessage());
        }

        // Test 2: Empty key
        System.out.println("\nTest 2: Empty key");
        try {
            rateLimiter.allow("");
            System.out.println("  ✗ Should have thrown exception");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ Caught exception: " + e.getMessage());
        }

        // Test 3: Blank key (whitespace only)
        System.out.println("\nTest 3: Blank key (whitespace only)");
        try {
            rateLimiter.allow("   ");
            System.out.println("  ✗ Should have thrown exception");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ Caught exception: " + e.getMessage());
        }

        // Test 4: Invalid config (null config provider)
        System.out.println("\nTest 4: Null config from provider");
        ConfigProvider nullConfigProvider = key -> null;
        RateLimiter limiterWithNullConfig = new InMemoryRateLimiter(nullConfigProvider, clock);
        try {
            limiterWithNullConfig.allow("user123");
            System.out.println("  ✗ Should have thrown exception");
        } catch (IllegalArgumentException e) {
            System.out.println("  ✓ Caught exception: " + e.getMessage());
        }

        System.out.println("\nAll validation tests passed!");
    }

    private static void testUser(RateLimiter rateLimiter, String userId, int requestCount) {
        int allowed = 0;
        int rejected = 0;
        for (int i = 1; i <= requestCount; i++) {
            RateLimitDecision decision = rateLimiter.allow(userId);
            if (decision.isAllowed()) {
                allowed++;
            } else {
                rejected++;
            }
        }
        System.out.println("  Made " + requestCount + " requests: " + allowed + " allowed, " + rejected + " rejected");
    }
}
