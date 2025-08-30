package com.roamer.javase.demo.ratelimit;

/**
 * RateLimiter
 *
 * @author roamer
 * @since 2025-08-28
 */
public interface RateLimiter {

    boolean tryAcquire();
}
