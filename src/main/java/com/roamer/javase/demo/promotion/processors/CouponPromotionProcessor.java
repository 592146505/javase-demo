package com.roamer.javase.demo.promotion.processors;

import com.roamer.javase.demo.promotion.*;
import com.roamer.javase.demo.promotion.mutex.PromotionMutex;

import java.math.BigDecimal;

/**
 * CouponPromotionProcessor
 *
 * @author roamer
 * @date 2024-05-14
 */
public class CouponPromotionProcessor extends PromotionProcessor<CouponPromotion> {

    protected CouponPromotionProcessor(PromotionMutex promotionMutex) {
        super(promotionMutex);
    }

    @Override
    public PromotionType getType() {
        return PromotionType.Coupon_Voucher;
    }

    @Override
    public CouponPromotion ownModelMappings(Promotion promotion) {
        CouponPromotion couponPromotion = new CouponPromotion();
        couponPromotion.setActivity(promotion.getActivity());
        couponPromotion.setCondition(promotion.getCondition());
        couponPromotion.setPreferential(promotion.getPreferential());
        return couponPromotion;
    }

    @Override
    protected void doProcess(MiddleContext<CouponPromotion> context) {
        // 迭代活动
        context.getPromotions().forEach(promotion -> {
            // 取出活动门槛和优惠
            Condition condition = promotion.getCondition();
            Preferential preferential = promotion.getPreferential();
            // 迭代SKU列表
            context.getSkuWrappers().forEach(sku -> {
                // 如果门槛包含SKU，计算优惠后的价格
//                if (condition.isContains(sku)) {
//                    BigDecimal preferentialPrice = preferential.calcPreferentialPrice(sku.getSalesPrice());
//
//                    // 生成优惠方案
//                    Plan plan = new Plan();
//                    plan.setSalesPrice(preferentialPrice);
//
//                    // 应用SKU级别优惠方案
//                    sku.applySkuPlan(plan);
//                }
            });
        });
    }
}
