package com.example.paymentgateway.common.ratelimit;

public interface RateLimiter {

    RateLimitResult check(String key, int maxRequestAllowed, long windowSeconds);

}
//mention configuration for it in application.yml
