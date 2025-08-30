package com.roamer.javase.demo.promotion;

import lombok.Data;

import java.util.List;

/**
 * ItemStats
 * 对一组商品参与活动的统计
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class ItemStats {
    /**
     * 数量
     */
    private Number totalCount;

    /**
     * 价格
     */
    private Number totalPrice;

    /**
     * 使用原价？
     */
    private boolean useOriginalPrice;

    /**
     * 可以参与商品的列表
     */
    private List<SkuWrapper> suitableSkuList;

    /**
     * 源数据
     */
    private List<SkuWrapper> sourceSkuLit;
}
