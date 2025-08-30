package com.roamer.javase.demo.promotion;

import lombok.Data;

import java.util.List;

/**
 * PromotionContext
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class PromotionContext<T extends Promotion> {

    private List<SkuWrapper> skuWrappers;

    private List<T> promotions;
}
