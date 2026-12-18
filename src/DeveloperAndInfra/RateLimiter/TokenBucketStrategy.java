package DeveloperAndInfra.RateLimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class TokenBucketStrategy implements RateLimitingStrategy {
    private final int capacity;
    private final int refillRatePerSecond;
    private final Map<String, TokenBucket> userBuckets = new ConcurrentHashMap<>();

    public TokenBucketStrategy(int capacity, int refillRatePerSecond) {
        this.capacity = capacity;
        this.refillRatePerSecond = refillRatePerSecond;
    }

    @Override
    public boolean allowRequest(String userId) {
        // TODO: Decide whether this request is allowed under the token bucket.
        // 1. Read the current time and find (or create) this user's bucket.
        // 2. Refill the bucket based on elapsed time.
        // 3. If at least one token is available, consume one and return true.
        // 4. Otherwise return false.
        long currentTime=System.currentTimeMillis();
        TokenBucket curUserTokenBucket = userBuckets.computeIfAbsent(userId,key->new TokenBucket(capacity,refillRatePerSecond,currentTime));
        synchronized (curUserTokenBucket){
            curUserTokenBucket.refill(currentTime);
            if(curUserTokenBucket.tokens==0){
                return false;
            }
            curUserTokenBucket.tokens--;
            return true;
        }
    }

    private static class TokenBucket {
        int tokens;
        final int capacity;
        final int refillRatePerSecond;
        long lastRefillTimestamp;

        public TokenBucket(int capacity, int refillRatePerSecond, long currentTimeMillis) {
            this.capacity = capacity;
            this.refillRatePerSecond = refillRatePerSecond;
            this.tokens = capacity;
            this.lastRefillTimestamp = currentTimeMillis;
        }

        public void refill(long currentTime) {
            // TODO: Add tokens for the time that has passed since the last refill.
            // 1. Compute elapsed time since lastRefillTimestamp.
            // 2. Convert it to whole tokens using the refill rate (tokens per second).
            // 3. If at least one token is earned, add it (capped at capacity) and advance lastRefillTimestamp.
            if (tokens == capacity) {
                lastRefillTimestamp = currentTime;
                return;
            }
            long elapsedTimeInSeconds=(currentTime-lastRefillTimestamp);
            long totalTokens=(elapsedTimeInSeconds*refillRatePerSecond)/1000;
            if (totalTokens > 0) {
                this.tokens = (int) Math.min(
                        capacity,
                        this.tokens + totalTokens
                );

                long timeConsumed = (totalTokens * 1000) / refillRatePerSecond;

                lastRefillTimestamp += timeConsumed;
            }
        }
    }
}
