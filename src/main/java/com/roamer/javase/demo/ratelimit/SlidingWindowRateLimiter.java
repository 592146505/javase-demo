package com.roamer.javase.demo.ratelimit;

/**
 * SlidingWindowRateLimiter
 *
 * @author roamer
 * @since 2025-08-28
 */
public class SlidingWindowRateLimiter implements RateLimiter {

    private final long[] timestamps;

    private int size;

    /**
     * 窗口大小 单位毫秒
     */
    private final long windowSizeInMs;

    /**
     * 窗口内最大请求数
     */
    private final int maxRequestCount;


    public SlidingWindowRateLimiter(long windowSizeInMs, int maxRequestCount) {
        this.windowSizeInMs = windowSizeInMs;
        this.maxRequestCount = maxRequestCount;
        this.timestamps = new long[maxRequestCount];
        this.size = 0;
    }

    @Override
    public synchronized boolean tryAcquire() {
        long now = System.currentTimeMillis();
        // 第一个元素如果<=当前时间-窗口大小，则弹出过期的
        while (size != 0 && timestamps[0] <= now - windowSizeInMs) {
            for (int i = 0; i < size - 1; i++) {
                timestamps[i] = timestamps[i + 1];
            }
            timestamps[size - 1] = 0;
            size--;
        }
        // 如果当前数量小于最大请求书，则压入尾部
        if (size < maxRequestCount) {
            timestamps[size] = now;
            size++;
            return true;
        }
        return false;
    }
}
