package com.roamer.javase.demo.message.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @author roamer
 * @version v1.0
 * @date 2020/3/17 22:32
 */
@Data
public class MessageBaseVO  implements Serializable {

    private static final long serialVersionUID = 1061359658350187506L;
    private String qyId;

    private String qyName;

    private String gcId;

    private String gcName;

    private Long deviceId;

    private String deviceName;

    private Date createDate;
}
