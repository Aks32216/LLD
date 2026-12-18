package DeveloperAndInfra.RateLimiter;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class FixedWindowStrategy implements RateLimitingStrategy {
    private final int maxRequests;
    private final long windowSizeInMillis;
    private final Map<String, UserRequestInfo> userRequestMap = new ConcurrentHashMap<>();

    public FixedWindowStrategy(int maxRequests, long windowSizeInSeconds) {
        this.maxRequests = maxRequests;
        this.windowSizeInMillis = windowSizeInSeconds * 1000;
    }

    @Override
    public boolean allowRequest(String userId) {
        // TODO: Decide whether this request is allowed under the fixed window.
        // 1. Read the current time and find (or create) this user's window record.
        // 2. If the current window has expired (elapsed >= window size), reset it to start now.
        // 3. If the recorded count is below maxRequests, increment it and return true.
        // 4. Otherwise the limit is hit, so return false.
        long currentTime = System.currentTimeMillis();
        UserRequestInfo curUserInfo = userRequestMap.computeIfAbsent(
                userId, key -> new UserRequestInfo(currentTime)
        );
        synchronized (curUserInfo) {
            boolean isWindowExpired =
                    currentTime - curUserInfo.windowStart >= windowSizeInMillis;

            if (isWindowExpired) {
                curUserInfo.reset(currentTime);
            }

            if (curUserInfo.requestCount >= maxRequests) {
                return false;
            }

            curUserInfo.requestCount++;
            return true;
        }
    }

    private static class UserRequestInfo {
        long windowStart;
        int requestCount;

        UserRequestInfo(long startTime) {
            this.windowStart = startTime;
            this.requestCount = 0;
        }

        void reset(long newStart) {
            // TODO: Start a fresh window beginning at the given time.
            // Set the window start to the new time and set the request count back to zero.
            this.windowStart=newStart;
            this.requestCount=0;
        }
    }
}
