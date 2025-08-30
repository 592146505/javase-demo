package com.roamer.javase.demo.promotion;

import lombok.Data;

import java.math.BigDecimal;

/**
 * Sku
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class Sku {

    /**
     * 商品id
     */
    private Long goodsId;

    /**
     * sku
     */
    private Long skuId;

    /**
     * 商品名称
     */
    private String name;

    /**
     * 单价
     */
    private BigDecimal unitPrice;

    /**
     * 改价？
     */
    private Boolean isChangedPrice;

    /**
     * 改价后价格
     */
    private BigDecimal ChangedPrice;

    /**
     * 商品名称
     */
    private Long addedTimestamp;

    /**
     * 支持全局优惠？
     */
    private Boolean supportGlobalDiscount;
}
