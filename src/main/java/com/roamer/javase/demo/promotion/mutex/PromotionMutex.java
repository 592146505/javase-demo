package com.roamer.javase.demo.promotion.mutex;

import com.roamer.javase.demo.promotion.PromotionType;

/**
 * 活动互斥容器
 *
 * @author roamer
 * @date 2024-05-14
 */
public class PromotionMutex {

    /**
     * 活动互斥关系图
     */
    private final PromotionMutexGraph promotionMutexGraph;

    public PromotionMutex(PromotionMutexGraph promotionMutexGraph) {
        this.promotionMutexGraph = promotionMutexGraph;
    }


    public boolean test(PromotionType a, PromotionType b) {
        return promotionMutexGraph.areMutex(a, b);
    }
}
