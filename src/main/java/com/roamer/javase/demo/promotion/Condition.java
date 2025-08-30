package com.roamer.javase.demo.promotion;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 活动门槛
 * <pre>
 *     如需要满足多少金额或商品数量，是否原价使用等
 * </pre>
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class Condition {

    /**
     * 门槛类型
     */
    private ConditionType type;

    /**
     * 门槛值
     */
    private Number value;

    /**
     * 使用范围
     */
    private RangeType rangeType;

    /**
     * 商品名单
     */
    private List<SkuIdentity> rangeValue;

    /**
     * 匹配器
     */
    private Matcher matcher;

    /**
     * 是否满足门槛
     *
     * @param sku sku
     * @return true 满足
     */
    public boolean isContains(SkuIdentity sku) {
        return matcher.test(this, sku);
    }
}
