package com.roamer.javase.demo.algorithm;

import java.util.concurrent.locks.ReentrantLock;

/**
 * @author zgl
 * @version v1.0
 * @since 2021/8/1 21:57
 */
public class InterruptTest {

    public static void main(String[] args) throws InterruptedException {
        ReentrantLock lock = new ReentrantLock();
        Thread thread = new Thread(() -> {
            try {
                lock.lock();
                System.out.printf("[%s]:进厕所了\n", Thread.currentThread().getName());
                System.out.printf("[%s]:开始拉屎\n", Thread.currentThread().getName());
                System.out.printf("[%s]:便秘了，拉不出来呀\n", Thread.currentThread().getName());
                Thread.sleep(10000);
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
                lock.lock();
                System.out.printf("[%s]:进厕所了\n", Thread.currentThread().getName());
                System.out.printf("[%s]:开始拉屎\n", Thread.currentThread().getName());
                System.out.printf("[%s]:拉屎完了\n", Thread.currentThread().getName());
            } finally {
                if (lock.isHeldByCurrentThread()) {
                    lock.unlock();
                }
            }
        });
        thread2.start();

        Thread.sleep(1000);
        System.out.printf("[%s]:别等了，人家还得会\n", Thread.currentThread().getName());
        thread2.interrupt();


    }
}
