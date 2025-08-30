package com.roamer.javase.demo.promotion.processors;

import com.roamer.javase.demo.promotion.*;
import com.roamer.javase.demo.promotion.mutex.PromotionMutex;

import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 活动优惠处理器
 *
 * @author roamer
 * @date 2024-05-14
 */

public abstract class PromotionProcessor<T extends Promotion> {

    /**
     * 活动互斥容器
     */
    public final PromotionMutex promotionMutex;

    protected PromotionProcessor(PromotionMutex promotionMutex) {
        this.promotionMutex = promotionMutex;
    }

    /**
     * 支持活动类型
     *
     * @return 促销类型
     */
    public abstract PromotionType getType();


    /**
     * 转换为所需模型
     *
     * @param promotion 活动
     * @return 活动模型
     */
    protected abstract T ownModelMappings(Promotion promotion);

    /**
     * 处理活动算价
     * <pre>
     *     1. 筛选出可用的商品(没有参与互斥活动)
     *     2. 筛选出对应类型活动
     *     3. 构造中间上下文
     *     4. 执行各活动算价逻辑
     * </pre>
     *
     * @param context 上下文
     */
    public void process(PromotionContext<T> context) {
        // 获取处理器关心的活动类型
        PromotionType type = this.getType();

        // 迭代SKU列表， 筛选出可用的商品(没有参与互斥活动)
        List<SkuWrapper> availableSkuList = context.getSkuWrappers().stream()
                .filter(sku -> sku.getAllAvailablePlan().stream()
                        .noneMatch(plan -> promotionMutex.test(plan.getPromotion().getType(), type)))
                .collect(Collectors.toList());

        // 筛选活动列表
        List<T> availablePromotionList = context.getPromotions().stream()
                .filter(promotion -> Objects.equals(promotion.getType(), type))
                .map(this::ownModelMappings)
                .collect(Collectors.toList());

        // 构造中间上下文
        MiddleContext<T> middleContext = new MiddleContext<>();
        middleContext.setSkuWrappers(availableSkuList);
        middleContext.setPromotions(availablePromotionList);

        // 交给具体活动算价处理器
        doProcess(middleContext);
    }

    /**
     * 活动算价
     *
     * @param context 上下文
     */
    protected abstract void doProcess(MiddleContext<T> context);
}
