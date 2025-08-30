package com.roamer.javase.demo.promotion;

import lombok.Data;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

/**
 * 活动优惠
 * <pre>
 *     如直接打多少折，减多少钱，或者 3 件 100 元这种指定金额的玩法
 * </pre>
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class Preferential {

    /**
     * 优惠类型
     */
    private PreferentialType type;

    /**
     * 优惠值
     * <pre>
     *     打折: 0.5代表5折
     *     抹零: 1=抹分
     * </pre>
     */
    private BigDecimal value;

    /**
     * 计算优惠价格
     *
     * @param originalPrice 优惠前价格
     * @return 优惠后价格
     */
    public BigDecimal calcPreferentialPrice(BigDecimal originalPrice) {
        if (Objects.equals(BigDecimal.ZERO, originalPrice)) {
            return BigDecimal.ZERO;
        }
        switch (type) {
            case Discount:
                // 计算折扣金额
                BigDecimal discountAmount = originalPrice.multiply(value);
                // 保留两位小数，四舍五入
                discountAmount = discountAmount.setScale(2, RoundingMode.HALF_UP);
                // 计算折后价
                BigDecimal discountedPrice = originalPrice.subtract(discountAmount);
                return BigDecimal.ZERO.compareTo(discountedPrice) > 0 ? BigDecimal.ZERO : discountedPrice;
            case Small:
                // 抹零到分
                return originalPrice.divide(BigDecimal.valueOf(10), 0, RoundingMode.DOWN).multiply(BigDecimal.valueOf(10));
            case Specify:
                // 指定价
                return value.compareTo(originalPrice) > 0 ? originalPrice : value;
        }
        return originalPrice;
    }
}
