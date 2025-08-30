package com.roamer.javase.demo.promotion;

import lombok.Data;

/**
 * 促销信息
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class Promotion {

    /**
     * 活动基本信息
     */
    private Activity activity;

    /**
     * 活动门槛
     */
    private Condition condition;

    /**
     * 活动优惠
     */
    private Preferential preferential;

    public PromotionType getType() {
        return activity.getType();
    }
}
