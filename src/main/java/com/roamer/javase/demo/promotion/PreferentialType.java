package com.roamer.javase.demo.promotion;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 优惠类型
 *
 * @author roamer
 * @date 2024-05-14
 */
@Getter
@RequiredArgsConstructor
public enum PreferentialType {
    Discount(1, "打折"),
    Small(2, "抹零"),
    Specify(3, "指定价格"),
    ;
    private final Integer code;
    private final String desc;
}
