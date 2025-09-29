package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 设计师收藏对象 biz_architect_collect
 *
 * @author tianyakun
 * @date 2025-04-01
 */
@Data
@ApiModel(description = "设计师收藏")
public class BizArchitectCollect extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志 0:收藏 1:取消收藏")
    private String delFlag;

    /**
     * userId
     */
    @ApiModelProperty("客户id")
    @Excel(name = "clientId")
    private Long clientId;

    /**
     * 设计师userId
     */
    @ApiModelProperty("设计师userId")
    @Excel(name = "设计师userId")
    private Long architectUserId;


}
