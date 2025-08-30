package com.roamer.javase.demo.promotion;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 黑白名单类型
 *
 * @author roamer
 * @date 2024-05-14
 */
@Getter
@RequiredArgsConstructor
public enum RangeType {
    White(1, "白名单"),
    Black(2, "黑名单"),
    ;
    private final Integer code;
    private final String desc;
}
