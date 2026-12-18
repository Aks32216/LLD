package DeveloperAndInfra.RateLimiter;

public class RateLimiterDemo {
    public static void main(String[] args) {
        String userId = "user123";

        System.out.println("=== Fixed Window Demo ===");
        runFixedWindowDemo(userId);

        System.out.println("\n=== Token Bucket Demo ===");
        runTokenBucketDemo(userId);
    }

    private static void runFixedWindowDemo(String userId) {
        int maxRequests = 5;
        int windowSeconds = 10;

        RateLimitingStrategy fixedWindowStrategy = new FixedWindowStrategy(maxRequests, windowSeconds);
        RateLimiterService service = RateLimiterService.getInstance();
        service.setRateLimitingStrategy(fixedWindowStrategy);

        for (int i = 0; i < 10; i++) {
            service.handleRequest(userId);
        }
    }

    private static void runTokenBucketDemo(String userId) {
        int capacity = 5;
        int refillRate = 1;

        RateLimitingStrategy tokenBucketStrategy = new TokenBucketStrategy(capacity, refillRate);
        RateLimiterService service = RateLimiterService.getInstance();
        service.setRateLimitingStrategy(tokenBucketStrategy);

        for (int i = 0; i < 10; i++) {
            service.handleRequest(userId);
        }
    }
}
