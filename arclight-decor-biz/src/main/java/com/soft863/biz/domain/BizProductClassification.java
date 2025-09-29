package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 商品分类对象 biz_product_classification
 *
 * @author tianyakun
 * @date 2025-04-06
 */
@Data
@ApiModel(description = "量房预约配置")
public class BizProductClassification extends BaseEntity {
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
     * 顺序号 默认0
     */
    @Excel(name = "顺序号 默认0")
    @ApiModelProperty("顺序号 默认0")
    private Long sort;

    /**
     * 自动收货时间(供应商上传收货凭证后*天)
     */
    @Excel(name = "自动收货时间(供应商上传收货凭证后*天)")
    @ApiModelProperty("自动收货时间(供应商上传收货凭证后*天)")
    private Long automaticDeliveryDate;

    /**
     * 分类名称
     */
    @Excel(name = "分类名称")
    @ApiModelProperty("分类名称")
    private String classificationName;

    /**
     * 状态 0停用 1正常
     */
    @Excel(name = "状态 0停用 1正常")
    @ApiModelProperty("状态 0停用 1正常")
    private String status;

}
