package RateLimiter.factory;

import RateLimiter.Enums.RateLimitType;
import RateLimiter.Modal.RateLimitConfig;
import RateLimiter.limiter.FixedWindowRateLimiter;
import RateLimiter.limiter.RateLimiter;
import RateLimiter.limiter.SlidingWindowLogRateLimiter;
import RateLimiter.limiter.TokenBucketRateLimiter;

import static RateLimiter.Enums.RateLimitType.*;

public class RateLimiterFactory {
    public static RateLimiter createRateLimiter(RateLimitType algo, RateLimitConfig config) {
        return switch (algo) {
            case TOKEN_BUCKET -> new TokenBucketRateLimiter(config);
            case FIXED_WINDOW -> new FixedWindowRateLimiter(config);
            case SLIDING_WINDOW_LOG -> new SlidingWindowLogRateLimiter(config);
            default -> throw new IllegalArgumentException("Unknown algorithm: " + algo);
        };
    }
}
