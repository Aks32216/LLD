package DeveloperAndInfra.RateLimiter;

public class RateLimiterService {
    private static RateLimiterService instance;
    private RateLimitingStrategy rateLimitingStrategy;

    private RateLimiterService() {}

    public static synchronized RateLimiterService getInstance() {
        if (instance == null) {
            instance = new RateLimiterService();
        }
        return instance;
    }

    public void setRateLimitingStrategy(RateLimitingStrategy rateLimitingStrategy) {
        this.rateLimitingStrategy = rateLimitingStrategy;
    }

    public void handleRequest(String userId) {
        // TODO: Run the request through the current strategy and print the result.
        // 1. Ask the strategy whether the request is allowed.
        // 2. If allowed, print: Request from user <userId> is allowed
        // 3. If rejected, print: Request from user <userId> is rejected: Rate limit exceeded
        if(!rateLimitingStrategy.allowRequest(userId)){
            System.out.println("Request from user "+userId+" is rejected: Rate limit exceeded");
            return;
        }
        System.out.println("Request from user "+userId+" is allowed");
    }
}
