package com.roamer.javase.demo;

import cn.hutool.json.JSONUtil;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.util.CollectionUtils;

import java.util.*;
import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;

/**
 * @author roamer
 * @version v1.0
 * @since 2022/7/14 23:50
 */
public class Main {


    public static void main(String[] args) throws InterruptedException {
        CyclicBarrier cyclicBarrier = new CyclicBarrier(200, () -> System.out.println("All thread startup complete!"));
        while (true) {
            System.out.println("start new batch");
            // clear
            JucHeaders.httpHeaders = null;
            JucHeaders.httpHeaders2 = null;

            CountDownLatch downLatch = new CountDownLatch(200);

            for (int i = 0; i < 200; i++) {
                int finalI = i;
                new Thread(() -> {
                    try {

                        // wait other tread
                        cyclicBarrier.await();
                    } catch (InterruptedException | BrokenBarrierException e) {
                        throw new RuntimeException(e);
                    }
//                    JucHeaders.getHttpHeaders(finalI);
                    JucHeaders.getHttpHeaders2(finalI);

                    // end count
                    downLatch.countDown();
                })
                        .start();
            }

            // wait all thread run end
            downLatch.await();

            // reset cyclicBarrier
            cyclicBarrier.reset();
//
//            if (Objects.isNull(JucHeaders.httpHeaders.get("Content-Type"))) {
//                System.out.printf("find null!!!! %s\n", JSONUtil.toJsonStr(JucHeaders.httpHeaders));
            if (Objects.isNull(JucHeaders.httpHeaders2.get("Content-Type"))) {
                System.out.printf("find null!!!! %s\n", JSONUtil.toJsonStr(JucHeaders.httpHeaders2));
                Thread.sleep(2000);
            }
        }
    }

    static class JucHeaders {
        protected static volatile HttpHeaders httpHeaders;
        protected static volatile Header httpHeaders2;

        public static void getHttpHeaders(Integer i) {
            if (httpHeaders == null) {
                httpHeaders = new HttpHeaders(CollectionUtils.toMultiValueMap(new HashMap<>(8)));
                httpHeaders.setContentType(MediaType.APPLICATION_JSON);
                List<MediaType> acceptMediaTypes = new ArrayList<>();
                acceptMediaTypes.add(MediaType.APPLICATION_JSON);
                httpHeaders.setAccept(acceptMediaTypes);
            }
            httpHeaders.set("x-project-name", "demo");
            httpHeaders.set("x-transaction-id", i.toString());
        }

        public static void getHttpHeaders2(Integer i) {
            if (httpHeaders2 == null) {
                httpHeaders2 = new Header(new HashMap<>(1000));
                httpHeaders2.setContentType(MediaType.APPLICATION_JSON);
                List<MediaType> acceptMediaTypes = new ArrayList<>();
                acceptMediaTypes.add(MediaType.APPLICATION_JSON);
                httpHeaders2.setAccept(acceptMediaTypes);
            }
            httpHeaders2.set("x-project-name", "demo");
            httpHeaders2.set("x-transaction-id", i.toString());
        }
    }


}

class Header {
    private final Map<String, String> headers;

    public Header(Map<String, String> headers) {
        this.headers = headers;
    }

    public void set(String headerName, String headerValue) {
        this.headers.put(headerName, headerValue);
    }

    public void setContentType(MediaType mediaType) {
        this.headers.put("Content-Type", mediaType.toString());
    }

    public void setAccept(List<MediaType> acceptableMediaTypes) {
        set("Accept", MediaType.toString(acceptableMediaTypes));
    }

    public String get(String key) {
        return this.headers.get(key);
    }
}
