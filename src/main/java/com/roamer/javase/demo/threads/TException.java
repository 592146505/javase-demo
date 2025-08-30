package com.roamer.javase.demo.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * TException
 *
 * @author roamer
 * @date 2024-11-22
 */
public class TException {

    static ExecutorService executorService =  new ThreadPoolExecutor(1, 1, 0L, java.util.concurrent.TimeUnit.MILLISECONDS, new java.util.concurrent.LinkedBlockingQueue<>(1),new ThreadPoolExecutor.CallerRunsPolicy());
    public static void execute(Runnable runnable)
    {
        executorService.execute(runnable);
    }
}
