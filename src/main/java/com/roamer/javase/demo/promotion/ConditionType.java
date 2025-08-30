package com.roamer.javase.demo.promotion;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 门槛类型
 *
 * @author roamer
 * @date 2024-05-14
 */
@Getter
@RequiredArgsConstructor
public enum ConditionType {
    Price(1, "金额"),
    Count(2, "数量"),
    ;
    private final Integer code;
    private final String desc;
}
