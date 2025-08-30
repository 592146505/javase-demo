package com.roamer.javase.demo.promotion;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 活动类型
 *
 * @author roamer
 * @date 2024-05-14
 */
@Getter
@RequiredArgsConstructor
public enum PromotionType {
    Activity_Special_Price("A_001", "特价"),
    Coupon_Voucher("C_001", "代金券"),
    Vip_Price("M_001", "会员价"),
    Vip_Discount("M_002", "会员折扣"),
    ;
    private final String code;
    private final String desc;
}
