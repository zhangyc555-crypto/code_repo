package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 量房预约_详细报价对象 biz_measure_house_offer_detail
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@Data
@ApiModel(description = "详细报价")
public class BizMeasureHouseOfferDetail extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 用户ID
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 类目
     */
    @Excel(name = "类目")
    @ApiModelProperty("类目")
    private String item;

    /**
     * 材料
     */
    @Excel(name = "材料")
    @ApiModelProperty("材料")
    private String materials;

    /**
     * 是否主材
     */
    @Excel(name = "属性")
    @ApiModelProperty("属性")
    private String isMain;

    /**
     * 关联供应商id
     */
    @ApiModelProperty("关联供应商id")
    private Long supplierId;

    @Excel(name = "供应商名称")
    @ApiModelProperty("供应商名称")
    private String supplierName;
    /**
     * 单价
     */
    @Excel(name = "单价")
    @ApiModelProperty("单价")
    private BigDecimal price;

    /**
     * 单位
     */
    @Excel(name = "单位")
    @ApiModelProperty("单位")
    private String unit;

    /**
     * 规格
     */
    @Excel(name = "规格")
    @ApiModelProperty("规格")
    private String specification;

    /**
     * 材料预估
     */
    @Excel(name = "材料预估")
    @ApiModelProperty("材料预估")
    private BigDecimal materialPrediction;

    /**
     * 材料价格
     */
    @Excel(name = "材料价格")
    @ApiModelProperty("材料价格")
    private BigDecimal materialPrice;

    /**
     * 人工预估
     */
    @Excel(name = "人工预估")
    @ApiModelProperty("人工预估")
    private BigDecimal manualPrediction;

    /**
     * 人工价格
     */
    @Excel(name = "人工价格")
    @ApiModelProperty("人工价格")
    private BigDecimal manualPrice;


    /**
     * 量房预约id
     */
    @ApiModelProperty("量房预约id")
    private Long appointId;


    private String msg;

}
