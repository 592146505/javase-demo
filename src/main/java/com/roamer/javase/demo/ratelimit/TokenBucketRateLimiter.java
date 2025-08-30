package com.roamer.javase.demo.ratelimit;

/**
 * TokenBucketRateLimiter
 *
 * @author roamer
 * @since 2025-08-28
 */
public class TokenBucketRateLimiter implements RateLimiter {

    private final int tokenCapacity;
    private final int tokenFillRatePerSeconds;
    private int currentTokens;
    private long lastFillTime;

    public TokenBucketRateLimiter(int tokenCapacity, int tokenFillRatePerSeconds) {
        this.tokenCapacity = tokenCapacity;
        this.tokenFillRatePerSeconds = tokenFillRatePerSeconds;
        this.currentTokens = tokenCapacity;
        this.lastFillTime = System.currentTimeMillis();
    }

    @Override
    public synchronized boolean tryAcquire() {
        long now = System.currentTimeMillis();

        // 需要填充的令牌数 = (当前时间ms- 最后填充时间ms) / 1000 * 每秒需要填充速率
        long timePassed = now - lastFillTime;
        long addTokens = (timePassed / 1000) * tokenFillRatePerSeconds;

        // 令牌大于0才填充！！！
        if (addTokens > 0) {
            // 更新令牌数
            this.currentTokens = (int) Math.min(tokenCapacity, currentTokens + addTokens);
            this.lastFillTime = now;
        }


        if (currentTokens > 0) {
            currentTokens--;
            return true;
        }
        return false;
    }
}
