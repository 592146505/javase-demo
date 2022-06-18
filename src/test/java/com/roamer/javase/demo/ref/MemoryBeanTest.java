package com.roamer.javase.demo.ref;

import org.junit.Test;

import java.lang.ref.*;

/**
 * @author roamer
 * @version v1.0
 * @date 2021/3/6 17:44
 */
public class MemoryBeanTest {


    @Test
    public void TestStrongReference() throws InterruptedException {
        MemoryBean bean = new MemoryBean(1024 * 1024 * 30, "xx");
        MemoryBean bean2 = new MemoryBean(1024 * 1024 * 30, "x2");

        System.gc(); // 通知垃圾回收器进行GC

        Thread.sleep(200); // 让GC线程有充足时间回收
    }

    /**
     * -Xmx50m
     *
     * @throws InterruptedException
     */
    @Test
    public void TestSoftReference() throws InterruptedException {
        SoftReference<MemoryBean> softRef = new SoftReference<>(new MemoryBean(1024 * 1024 * 30, "xx"));
        System.gc();

        for (int i = 0; i < 100; i++) {
            SoftReference<MemoryBean> softRef1 = new SoftReference<>(new MemoryBean(1024 * 1024 * 2, String.valueOf(i)));
            Thread.sleep(200);
        }

    }

    /**
     * -Xmx50m
     *
     * @throws InterruptedException
     */
    @Test
    public void TestWeakReference() throws InterruptedException {
        WeakReference<MemoryBean> weakReference = new WeakReference<>(new MemoryBean(1024 * 1024 * 30, "xx"));
        System.gc();

        Thread.sleep(200);
    }

    /**
     * -Xmx50m
     *
     * @throws InterruptedException
     */
    @Test
    public void TestPhantomReference() throws InterruptedException {

        ReferenceQueue<MemoryBean> referenceQueue = new ReferenceQueue<>();
        PhantomReference<MemoryBean> phantomRef = new PhantomReference<>(new MemoryBean(1024 * 1024 * 30, "xx"), referenceQueue);

        // 虚引用指向的值永远无法被获取
        System.out.println("phantomRef.get() -> " + phantomRef.get());

        System.gc();

        new Thread(() -> {
            while (true) {
                Reference<? extends MemoryBean> ref = referenceQueue.poll();
                if (ref != null) {
                    System.out.println("虚引用被回收了");
//                    break;
                }
            }
        }).start();

        Thread.sleep(20000000);

    }


}