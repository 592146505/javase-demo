package com.roamer.javase.demo.promotion;

import lombok.Data;

/**
 * 优惠方案
 *
 * @author roamer
 * @date 2024-05-15
 */
@Data
public class Plan {

    /**
     * 总优惠金额
     */
    private Number decrease;

    /**
     * 总销售价格
     */
    private Number salesPrice;

    /**
     * 优惠金额
     */
    private Number unitDecrease;

    /**
     * 单价
     */
    private Number unitPrice;

    /**
     * 销售单价
     */
    private Number unitSalesPrice;

    /**
     * 促销信息
     */
    private Promotion promotion;
}
