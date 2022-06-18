package com.roamer.javase.demo.algorithm;

import org.junit.Test;

import java.util.concurrent.TimeUnit;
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
    public void lockTest() {
        ReentrantLock lock = new ReentrantLock();
        Thread thread = new Thread(() -> {
            try {
                lock.lock();
                System.out.printf("[%s]:进厕所了", Thread.currentThread().getName());
                System.out.printf("[%s]:开始拉屎", Thread.currentThread().getName());
                Thread.sleep(20000);
                System.out.printf("[%s]:拉屎完了", Thread.currentThread().getName());

            } catch (InterruptedException e) {
                System.out.printf("[%s]:有人把拽出来了,屁股都没擦", Thread.currentThread().getName());
            } finally {
                lock.unlock();
            }

        });
        thread.setDaemon(false);
        thread.start();
        Thread thread2 = new Thread(() -> {
            try {
                if (lock.tryLock(2, TimeUnit.SECONDS)) {
                    System.out.printf("[%s]:进厕所了", Thread.currentThread().getName());
                    System.out.printf("[%s]:开始拉屎", Thread.currentThread().getName());
                    Thread.sleep(20000);
                    System.out.printf("[%s]:拉屎完了", Thread.currentThread().getName());
                } else {
                    System.out.printf("[%s]:哪个傻子占着茅坑不拉屎，我给你拽出来", Thread.currentThread().getName());
                    thread.interrupt();
                }
            } catch (InterruptedException e) {
                System.out.printf("[%s]:有人把拽出来了,屁股都没擦", Thread.currentThread().getName());
            } finally {
                lock.unlock();
            }
        });
        thread2.setDaemon(false);
        thread2.start();

    }
}