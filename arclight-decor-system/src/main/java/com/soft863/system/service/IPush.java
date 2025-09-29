package com.soft863.system.service;

import com.soft863.system.domain.vo.PushVo;

/**
 * @Author tianyakun
 * @Date 2025/4/23 15:55
 * @Description 发送消息提醒
 */
public interface IPush {
    void push(PushVo pushVo);
}
