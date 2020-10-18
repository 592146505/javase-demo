package com.roamer.javase.demo.message.vo;

import lombok.Data;

import java.io.Serializable;
import java.util.List;

/**
 * @author roamer
 * @version v1.0
 * @date 2020/3/17 23:07
 */
@Data
public class PageResult<E extends Serializable> implements Serializable {

    private static final long serialVersionUID = 5211609641003202478L;

    private List<E> data;

    private Integer pageNo;

    private Integer pageSize;

    private Integer totalPages;

    private Integer totalRows;

}
