package com.roamer.javase.demo.promotion;

import lombok.Data;

/**
 * 活动基本信息
 *
 * @author roamer
 * @date 2024-05-14
 */
@Data
public class Activity {

    /**
     * 活动id
     */
    private String id;

    /**
     * 活动类型
     */
    private PromotionType type;

    /**
     * 活动名称
     */
    private String name;
}
