package com.soft863.system.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import lombok.Builder;
import lombok.Data;

/**
 * 微信小程序消息记录对象 sys_wx_ma_message_record
 *
 * @author soft863
 * @date 2025-04-23
 */
@Data
@Builder
public class SysWxMaMessageRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 内容
     */
    @Excel(name = "内容")
    private String dataJson;

    /**
     * 消息类型 1:客户小程序 2:服务小程序
     */
    @Excel(name = "消息类型 1:客户小程序 2:服务小程序")
    private String type;

    /**
     * 发送目标id
     */
    @Excel(name = "发送目标id")
    private Long receiverId;

    /**
     * 模板id
     */
    @Excel(name = "模板id")
    private String templateId;

    /**
     * 消息编码
     */
    @Excel(name = "消息编码")
    private String msgCode;

    /**
     * 是否发送成功 0:否 1:是
     */
    @Excel(name = "是否发送成功 0:否 1:是")
    private String successFlag;

    /**
     * 微信小程序响应错误码(-1时发送成功)
     */
    @Excel(name = "微信小程序响应错误码(-1时发送成功)")
    private Integer errcode;

    /**
     * 微信小程序响应错误信息
     */
    @Excel(name = "微信小程序响应错误信息")
    private String errmsg;

    /**
     * 发送人id
     */
    @Excel(name = "发送人id")
    private Long senderId;

}
