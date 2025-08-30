package com.roamer.javase.demo.se;

import com.roamer.javase.demo.threads.Juc;
import org.junit.Test;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;

/**
 * @author roamer
 * @version v1.0
 * @date 2021/3/9 18:29
 */
public class JucTest {

    @Test
    public void cyclicBarrierTest() throws InterruptedException {
        Juc.cyclicBarrierTest();
    }

    @Test
    public void downLatchTest() throws InterruptedException {
        Juc.downLatchTest();
    }

    @Test
    public void phaserTest() {
        Juc.phaserTest();
    }

    @Test
    public void lockTest() throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();
        Thread thread = new Thread(() -> {
            try {
                lock.lock();
                System.out.printf("[%s]:进厕所了\n", Thread.currentThread().getName());
                System.out.printf("[%s]:开始拉屎\n", Thread.currentThread().getName());
                Thread.sleep(3000);
                System.out.printf("[%s]:拉屎完了\n", Thread.currentThread().getName());
            } catch (InterruptedException e) {
                System.out.printf("[%s]:有人把拽出来了,屁股都没擦\n", Thread.currentThread().getName());
            } finally {
                if (lock.isHeldByCurrentThread()) {
                    lock.unlock();
                }
            }

        });
        thread.start();
        Thread thread2 = new Thread(() -> {
            try {
                if (lock.tryLock(2000, TimeUnit.MILLISECONDS)) {
                    System.out.printf("[%s]:进厕所了\n", Thread.currentThread().getName());
                    System.out.printf("[%s]:开始拉屎\n", Thread.currentThread().getName());
                    Thread.sleep(3000);
                    System.out.printf("[%s]:拉屎完了\n", Thread.currentThread().getName());
                } else {
                    System.out.printf("[%s]:哪个傻子占着茅坑不拉屎，我给你拽出来\n", Thread.currentThread().getName());
                    thread.interrupt();
                    System.out.printf("[%s]:进厕所了\n", Thread.currentThread().getName());
                    System.out.printf("[%s]:开始拉屎\n", Thread.currentThread().getName());
                    Thread.sleep(1000);
                    System.out.printf("[%s]:拉屎完了\n", Thread.currentThread().getName());
                }
            } catch (InterruptedException e) {
                System.out.printf("[%s]:有人把拽出来了,屁股都没擦\n", Thread.currentThread().getName());
            } finally {
                if (lock.isHeldByCurrentThread()) {
                    lock.unlock();
                }
            }
        });
        thread2.start();
        Thread.sleep(7000);
    }

    @Test
    public void joinTest() throws InterruptedException {
        Thread[] threads = new Thread[3];
        for (int i = 0; i < threads.length; i++) {
            threads[i] = new Thread(() -> {
                for (int j = 0; j < 10; j++) {
                    try {
                        Thread.sleep(10);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    System.out.println(Thread.currentThread().getName() + ":" + j);
                }
            });
        }
        for (Thread thread : threads) {
            thread.start();
            thread.join();
            System.out.println(thread.getName() + ":结束");
        }
    }


    @Test
    public void waitTest() throws InterruptedException {
        Object lock = new Object();
        AtomicInteger num = new AtomicInteger(0);
        AtomicBoolean flag = new AtomicBoolean(true);
        new Thread(() -> {
            synchronized (lock) {
                for (int i = 0; i < 50; i++) {

                    while (!flag.get()) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    System.out.println(Thread.currentThread().getName() + ":" + num.getAndIncrement());
                    flag.set(false);
                    lock.notifyAll();
                }
            }
        }).start();

        new Thread(() -> {
            synchronized (lock) {
                for (int i = 0; i < 50; i++) {
                    while (flag.get()) {
                        try {
                            lock.wait();
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                    }
                    System.out.println(Thread.currentThread().getName() + ":" + num.getAndIncrement());
                    flag.set(true);
                    lock.notifyAll();
                }
            }
        }).start();

        Thread.sleep(5000);
    }
}