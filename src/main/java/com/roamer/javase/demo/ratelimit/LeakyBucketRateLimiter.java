package com.roamer.javase.demo.ratelimit;

/**
 * LeakyBucketRateLimiter
 *
 * @author roamer
 * @since 2025-08-28
 */
public class LeakyBucketRateLimiter implements RateLimiter {

    private final int capacity;
    private final int leak_rate_pre_seconds;
    private long current_water_level;
    private long last_leak_time;

    public LeakyBucketRateLimiter(int capacity, int leakRatePerSeconds) {
        this.capacity = capacity;
        this.leak_rate_pre_seconds = leakRatePerSeconds;
        this.current_water_level = 0;
        this.last_leak_time = System.currentTimeMillis();
    }

    @Override
    public synchronized boolean tryAcquire() {
        long now = System.currentTimeMillis();

        // 当前过去了几秒钟 * 每秒钟速率 = 可减少的量
        long time_elapsed = (now - last_leak_time) / 1000;
        long leaked_amount = time_elapsed * leak_rate_pre_seconds;

        // 更新当前水位 和 时间
        current_water_level = Math.max(0, current_water_level - leaked_amount);

        // 当前水位小于容量，则可以加水
        if (current_water_level < capacity) {
            current_water_level++;
            last_leak_time = now;
            return true;
        }
        return false;
    }
}
