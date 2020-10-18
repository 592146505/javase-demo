package com.roamer.javase.demo.message.entity;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author roamer
 * @version v1.0
 * @date 2020/3/17 22:32
 */
@Data
public class MessageEntity implements Serializable {

    private static final long serialVersionUID = -2499730262464917559L;

    private String qyId;

    private String gcId;

    private Long deviceId;

    private Date createDate;
}
