package com.roamer.javase.demo.message.dto;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.util.Date;

/**
 * @author roamer
 * @version v1.0
 * @date 2020/3/17 22:38
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class MessagePageQueryDTO extends BasePageParam{

    private static final long serialVersionUID = -2698145873015948730L;
    private String qyId;

    private String gcId;

    private Long deviceId;

    private Integer threshold;

    private Date startDate;

    private Date endDate;
}
