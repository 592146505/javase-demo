package com.roamer.javase.demo.message.dao;

import com.roamer.javase.demo.message.dto.MessagePageQueryDTO;
import com.roamer.javase.demo.message.vo.MessageBaseVO;

import java.util.List;

/**
 * @author roamer
 * @version v1.0
 * @date 2020/3/17 22:36
 */
public interface MessageMapper {

    List<MessageBaseVO> getByQueryDTO(MessagePageQueryDTO pageQueryDTO);
}
