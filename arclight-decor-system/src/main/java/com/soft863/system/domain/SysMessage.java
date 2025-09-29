package com.soft863.system.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 消息对象 sys_message
 *
 * @author soft863
 * @date 2025-04-01
 */
@Api(tags = "消息对象实体")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class SysMessage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 标题
     */
    @Excel(name = "标题")
    @ApiModelProperty("消息标题")
    private String title;

    /**
     * 类型
     */
    @Excel(name = "类型")
    @ApiModelProperty("类型（0、客户，1、管家，2、团队负责人，3、工人，4、供应商  5:设计师）")
    private String type;

    /**
     * 内容
     */
    @Excel(name = "内容")
    @ApiModelProperty("消息内容")
    private String content;

    /**
     * 状态
     */
    @Excel(name = "状态")
    @ApiModelProperty("消息状态0、未读，1、已读")
    private String status;

    /**
     * 接收人
     */
    @Excel(name = "接收人")
    @ApiModelProperty("接收人id")
    private Long receiverId;

    /**
     * 发送人
     */
    @Excel(name = "发送人")
    @ApiModelProperty("发送人id")
    private Long sender;

    @ApiModelProperty("项目编号")
    private String projectCode;

}
