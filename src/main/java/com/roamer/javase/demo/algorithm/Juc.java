package com.roamer.javase.demo.algorithm;

import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * @author roamer
 * @version v1.0
 * @date 2020/3/24 17:45
 */
public class Juc {

    public static void main(String[] args) throws InterruptedException {
//        downLatchTest();
        cyclicBarrierTest();
    }

    static void cyclicBarrierTest() throws InterruptedException {
        CyclicBarrier cyclicBarrier = new CyclicBarrier(3);
        ExecutorService executorService = new ThreadPoolExecutor(3, 3, 10, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1), new CustomizeThreadFactory("cyclic"));
        for (int i = 0; i < 3; i++) {
            int finalI = i;
            executorService.execute(() -> {
                try {
                    Thread.sleep(finalI *1000);
                    System.out.printf("[%s]执行完毕，前面有[%s]个已到达 \n", Thread.currentThread().getName(), cyclicBarrier.getNumberWaiting());
                    cyclicBarrier.await();
                } catch (InterruptedException | BrokenBarrierException e) {
                    e.printStackTrace();
                }

            });
        }
        executorService.shutdown();
        System.out.println("执行完毕");
    }

    static void downLatchTest() throws InterruptedException {
        CountDownLatch downLatch = new CountDownLatch(3);
        ExecutorService executorService = new ThreadPoolExecutor(1, 2, 10, TimeUnit.SECONDS, new ArrayBlockingQueue<>(1), new CustomizeThreadFactory("down"));
        for (int i = 0; i < 3; i++) {
            executorService.execute(() -> {
                downLatch.countDown();
                System.out.printf("[%s]执行完毕，剩余：%s \n", Thread.currentThread().getName(), downLatch.getCount());

            });
        }
        executorService.shutdown();
        downLatch.await();
        System.out.println("执行完毕");
    }

    static class CustomizeThreadFactory implements ThreadFactory {
        private static final AtomicInteger POOL_NUMBER = new AtomicInteger(1);
        private final AtomicInteger threadNumber = new AtomicInteger(0);
        private final ThreadGroup group;
        private final String name;

        public CustomizeThreadFactory(String namePrefix) {
            if (namePrefix == null || "".equals(namePrefix)) {
                throw new IllegalArgumentException("namePrefix Cannot be null or empty!");
            }
            SecurityManager s = System.getSecurityManager();
            group = (s != null) ? s.getThreadGroup() :
                    Thread.currentThread().getThreadGroup();
            this.name = namePrefix +
                    "-" +
                    POOL_NUMBER.getAndIncrement() +
                    "-";
        }

        @Override
        public Thread newThread(Runnable r) {
            Thread t = new Thread(group, r,
                    name + threadNumber.getAndIncrement(),
                    0);
            if (t.isDaemon()) {
                t.setDaemon(false);
            }
            if (t.getPriority() != Thread.NORM_PRIORITY) {
                t.setPriority(Thread.NORM_PRIORITY);
            }
            return t;
        }
    }
}
