package RateLimiter.limiter;

import RateLimiter.Enums.RateLimitType;
import RateLimiter.Modal.RateLimitConfig;

public abstract class RateLimiter {
    protected final RateLimitConfig config;
    protected final RateLimitType type;

    protected RateLimiter(RateLimitConfig config, RateLimitType type) {
        this.config = config;
        this.type = type;
    }

    public abstract boolean allowRequest(String userId);
}
