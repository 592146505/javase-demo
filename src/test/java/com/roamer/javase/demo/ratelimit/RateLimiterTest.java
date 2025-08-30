package com.roamer.javase.demo.ratelimit;


import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.util.Random;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Slf4j
public class RateLimiterTest {

    @Test
    public void fixedLimiterTest() throws InterruptedException {

        RateLimiter rateLimiter = new FixedWindowRateLimiter(300, 3);
        ExecutorService executorService = new ThreadPoolExecutor(10, 10, 0, TimeUnit.MILLISECONDS, new SynchronousQueue<>());

        for (int i = 0; i < 10; i++) {
            executorService.submit(() -> {
                while (!rateLimiter.tryAcquire()) {
                }
                log.info("拿到许可了");
            });
        }
        executorService.shutdown();

        Thread.sleep(5000);
    }

    @Test
    public void slidingWindowRateLimiter() throws InterruptedException {
        RateLimiter rateLimiter = new SlidingWindowRateLimiter(300, 2);
        ExecutorService executorService = new ThreadPoolExecutor(10, 10, 0, TimeUnit.MILLISECONDS, new SynchronousQueue<>());
        for (int i = 0; i < 10; i++) {
            executorService.submit(() -> {
                try {
                    Thread.sleep(new Random().nextInt(300));
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                while (!rateLimiter.tryAcquire()) {

                }

                log.info("拿到许可了");
            });
        }
        executorService.shutdown();

        Thread.sleep(5000);
    }

    @Test
    public void leakyBucketReteLimiter() throws InterruptedException {
        RateLimiter rateLimiter = new LeakyBucketRateLimiter(5, 2);
        ExecutorService executorService = new ThreadPoolExecutor(10, 10, 0, TimeUnit.MILLISECONDS, new SynchronousQueue<>());
        for (int i = 0; i < 10; i++) {
            executorService.submit(() -> {
//                try {
//                    Thread.sleep(new Random().nextInt(300));
//                } catch (InterruptedException e) {
//                    throw new RuntimeException(e);
//                }
                while (!rateLimiter.tryAcquire()) {

                }

                log.info("拿到许可了");
            });
        }
        executorService.shutdown();

        Thread.sleep(5000);
    }

    @Test
    public void tokenBucketRateLimiter() throws InterruptedException {
        RateLimiter rateLimiter = new TokenBucketRateLimiter(2, 1);
        ExecutorService executorService = new ThreadPoolExecutor(10, 10, 0, TimeUnit.MILLISECONDS, new SynchronousQueue<>());
        for (int i = 0; i < 10; i++) {
            executorService.submit(() -> {
                while (!rateLimiter.tryAcquire()) {

                }

                log.info("拿到许可了");
            });
        }
        executorService.shutdown();

        Thread.sleep(5000);
    }

}