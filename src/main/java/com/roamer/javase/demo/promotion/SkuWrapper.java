package com.roamer.javase.demo.promotion;

import lombok.Data;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;

/**
 * SkuWrapper
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class SkuWrapper {

    /**
     * sku信息
     */
    private Sku sku;

    /**
     * 商品级促销优惠
     */
    private Plan skuPlan;

    /**
     * 订单级促销优惠
     */
    private Plan orderPlan;

    /**
     * 促销优惠历史
     */
    private List<Plan> history;

    /**
     * 原总价
     */
    private BigDecimal originalTotalPrice;

    /**
     * 现售价
     */
    private BigDecimal salesPrice;

    /**
     * 应用SKU级别的优惠方案
     *
     * @param plan 优惠方案
     */
    public void applySkuPlan(Plan plan) {
        skuPlan = plan;
    }

    /**
     * 返回已经参加的活动
     * @return
     */
    public List<Plan> getAllAvailablePlan() {
        return null;
    }
}
