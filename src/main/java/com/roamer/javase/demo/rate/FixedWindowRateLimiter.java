package com.roamer.javase.demo.rate;

import lombok.extern.slf4j.Slf4j;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.LongBinaryOperator;

/**
 * FixedWindowRateLimiter
 *
 * @author roamer
 * @since 2025-08-28
 */
@Slf4j
public class FixedWindowRateLimiter implements RateLimiter {

    /**
     * 窗口大小 ms
     */
    private final long windowSize;

    /**
     * 窗口内最大允许数量
     */
    private final int maxRequestCount;

    /**
     * 计数器
     */
    private int counter;

    /**
     * 当前窗口的开始时间
     */
    private long windowStart;

    public FixedWindowRateLimiter(long windowSize, int maxRequestCount) {
        this.windowSize = windowSize;
        this.maxRequestCount = maxRequestCount;
        this.counter = 0;
        this.windowStart = System.currentTimeMillis();
    }

    @Override
    public synchronized boolean tryAcquire() {
        long now = System.currentTimeMillis();
        // 对齐窗口到窗口开始时间
        long currentWindow = now - now % windowSize;
        // 到边界则进入下一个窗口
        if (currentWindow != windowStart) {
            windowStart = currentWindow;
            counter = 0;
        }
        return counter++ < maxRequestCount;
    }
}
