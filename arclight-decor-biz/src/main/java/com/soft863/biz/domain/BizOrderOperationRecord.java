package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 订单操作记录对象 biz_order_operation_record
 *
 * @author tianyakun
 * @date 2025-04-10
 */
@Data
@ApiModel(description = "订单操作记录")
public class BizOrderOperationRecord extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 订单编号
     */
    @Excel(name = "订单编号")
    @ApiModelProperty("订单编号")
    private String orderNo;

    /**
     * 订单状态
     */
    @Excel(name = "订单状态")
    @ApiModelProperty("订单状态")
    private String status;

    /**
     * 操作人
     */
    @Excel(name = "操作人")
    @ApiModelProperty("操作人")
    private String operator;

    /**
     * 操作人user_id
     */
    @Excel(name = "操作人user_id")
    @ApiModelProperty("操作人user_id")
    private Long operatorUserId;

    /**
     * 凭证文件url
     */
    @Excel(name = "凭证文件url")
    @ApiModelProperty("凭证文件url")
    private String proofUrl;


    @ApiModelProperty("操作类型")
    private String operateType;

    private String nickName;
}
