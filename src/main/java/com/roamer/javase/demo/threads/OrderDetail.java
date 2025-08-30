package com.roamer.javase.demo.threads;

import lombok.Data;

import java.util.List;

/**
 * Order
 *
 * @author roamer
 * @since 2025-08-12
 */
@Data
public class OrderDetail {
    private Order order;
    private User user;
    private List<Product> products;


    @Data
    public static class Order{
        private String id;

    }

    @Data
    public static class User{
        private String id;
    }

    @Data
    public static class Product{
        private String id;
    }
}


