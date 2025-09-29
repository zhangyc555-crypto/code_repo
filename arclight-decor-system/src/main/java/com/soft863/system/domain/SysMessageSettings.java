package com.soft863.system.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 消息设置对象 sys_message_settings
 *
 * @author tianyakun
 * @date 2025-04-21
 */
@Data
@Api(tags = "消息配置")
public class SysMessageSettings extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 编码
     */
    @Excel(name = "编码")
    @ApiModelProperty("编码")
    private String code;

    /**
     * 类型
     */
    @Excel(name = "类型")
    @ApiModelProperty("类型")
    private String type;

    /**
     * 模板内容
     */
    @Excel(name = "模板内容")
    @ApiModelProperty("模板内容")
    private String templateContent;

    /**
     * 状态 0:关闭 1:开启
     */
    @Excel(name = "状态 0:关闭 1:开启")
    @ApiModelProperty("状态 0:关闭 1:开启")
    private String status;

    /**
     * 是否发送站内信 0:否 1:是
     */
    @Excel(name = "是否发送站内信 0:否 1:是")
    @ApiModelProperty("是否发送站内信 0:否 1:是")
    private String messageFlag;

    /**
     * 是否发送小程序消息 0:否 1:是
     */
    @Excel(name = "是否发送小程序消息 0:否 1:是")
    @ApiModelProperty("是否发送小程序消息 0:否 1:是")
    private String wxMaFlag;

    /**
     * 是否发送企业微信消息 0:否 1:是
     */
    @Excel(name = "是否发送企业微信消息 0:否 1:是")
    @ApiModelProperty("是否发送企业微信消息 0:否 1:是")
    private String wxCpFlag;
}
