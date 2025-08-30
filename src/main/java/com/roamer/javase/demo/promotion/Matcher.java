package com.roamer.javase.demo.promotion;

/**
 * 匹配器
 *
 * @author roamer
 * @date 2024-05-14
 */
public interface Matcher {

    /**
     * 是否匹配
     *
     * @param condition 门槛
     * @param sku       sku
     * @return true 匹配
     */
    boolean test(Condition condition, SkuIdentity sku);
}
