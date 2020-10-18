package com.roamer.javase.demo.message.dto;

import lombok.Data;

import java.io.Serializable;

/**
 * @author roamer
 * @version v1.0
 * @date 2020/3/17 23:04
 */
@Data
public abstract class BasePageParam implements Serializable {
    private static final long serialVersionUID = -1566237297075783440L;

    private Integer pageNo;

    private Integer pageSize;
}
