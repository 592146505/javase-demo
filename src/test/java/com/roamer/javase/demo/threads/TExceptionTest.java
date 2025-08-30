package com.roamer.javase.demo.threads;

import lombok.extern.slf4j.Slf4j;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

@Slf4j
public class TExceptionTest {

    @Test
    public void execute() throws InterruptedException {
        int count = 3;
        Thread thread = Thread.currentThread();
        CountDownLatch countDownLatch = new CountDownLatch(count);
        for (int i = 0; i < count; i++) {
            TException.execute(() -> {
                try {
                    if (thread == Thread.currentThread()) {
                        Thread.sleep(1000);
                    }
                    log.info("{}: hello", Thread.currentThread().getName());
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                countDownLatch.countDown();
                throw new RuntimeException("test");
            });
        }
        countDownLatch.await();
        log.info("{}: hello1", Thread.currentThread().getName());
    }


    @Test
    public void execute1() throws InterruptedException {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(5, 5,
                10, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(1),
                new Juc.CustomizeThreadFactory("completable"), new ThreadPoolExecutor.CallerRunsPolicy());
        for (int i = 0; i < 10; i++) {
            executor.execute(() -> {
                for (int j = 0; j < 1000; j++) {
                    log.info("{}: hello", Thread.currentThread().getName());
                }
            });
        }
        log.info("{}: hello1", Thread.currentThread().getName());
    }


    @Test
    public void completableFuture() throws ExecutionException, InterruptedException {
        ThreadPoolExecutor executor = new ThreadPoolExecutor(5, 5,
                10, TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(1),
                new Juc.CustomizeThreadFactory("completable"), new ThreadPoolExecutor.CallerRunsPolicy());
        CompletableFuture<OrderDetail.Order> orderFuture = CompletableFuture.supplyAsync(() -> {
            try {
                log.info("订单信息查询开始");
                Thread.sleep(500);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            log.info("订单信息查询结束");
            return new OrderDetail.Order();
        }, executor);
        CompletableFuture<OrderDetail.User> userFuture = CompletableFuture.supplyAsync(() -> {
            try {
                log.info("用户信息查询开始");
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
//            if (new Random().nextInt(10) < 5){
//                throw new RuntimeException("用户信息查询异常");
//            }
            log.info("用户信息查询结束");
            return new OrderDetail.User();
        }, executor);
        CompletableFuture<List<OrderDetail.Product>> productFuture = CompletableFuture.supplyAsync(() -> {
            try {
                log.info("商品信息查询开始");
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            log.info("商品信息查询结束");
            return new ArrayList<>();
        }, executor);

        CompletableFuture<OrderDetail> orderDetailFuture = CompletableFuture.allOf(orderFuture, userFuture, productFuture)
                .thenApplyAsync(v -> {
                    log.info("组装订单信息开始");
                    OrderDetail orderDetail = new OrderDetail();
                    orderDetail.setOrder(orderFuture.join());
                    orderDetail.setUser(userFuture.join());
                    orderDetail.setProducts(productFuture.join());
                    log.info("组装订单信息结束");
                    return orderDetail;
                }, executor);

        CompletableFuture<OrderDetail> result = orderDetailFuture.handle((orderDetail, throwable) -> {
            if (throwable != null) {
                log.error("组装订单信息失败", throwable);
                return null;
            }
            return orderDetail;
        });
        Thread.sleep(10000);
        log.info("{}", result.get());
    }
}