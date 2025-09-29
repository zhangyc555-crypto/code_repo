package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 辅材对象 biz_auxiliary_material
 *
 * @author tianyakun
 * @date 2025-03-26
 */
@ApiModel(description = "辅材分类")
@Data
public class BizAuxiliaryMaterial extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;


    @ApiModelProperty("主键list")
    private List<Long> idList;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 辅材名称
     */
    @Excel(name = "辅材名称")
    @ApiModelProperty("辅材名称")
    private String auxiliaryMaterialName;

    /**
     * 状态 0下架 1上架
     */
    @ApiModelProperty("状态 0下架 1上架")
    @Excel(name = "状态 0下架 1上架")
    private String status;

    /**
     * 辅材编号
     */
    @Excel(name = "辅材编号")
    @ApiModelProperty("辅材编号")
    private String auxiliaryMaterialNo;

    /**
     * 采购选材id
     */
    @Excel(name = "采购选材id")
    @ApiModelProperty("采购选材id")
    private Long selectionTypeId;


    @ApiModelProperty("采购选材")
    private String selectionTypeName;

    /**
     * 分类id
     */
    @Excel(name = "分类id")
    @ApiModelProperty("分类id")
    private Long classificationId;


    @ApiModelProperty("分类")
    private String classificationName;

    /**
     * 品牌
     */
    @Excel(name = "品牌")
    @ApiModelProperty("品牌")
    private String brand;

    /**
     * 销售价
     */
    @Excel(name = "销售价")
    @ApiModelProperty("销售价")
    private BigDecimal price;

    /**
     * 销量
     */
    @Excel(name = "销量")
    @ApiModelProperty("销量")
    private Long sales;

    /**
     * 库存量
     */
    @Excel(name = "库存量")
    @ApiModelProperty("库存量")
    private Long stocks;

    /**
     * 型号
     */
    @Excel(name = "型号")
    @ApiModelProperty("型号")
    private String model;

    /**
     * 规格
     */
    @Excel(name = "规格")
    @ApiModelProperty("规格")
    private String specification;

    /**
     * 供应商id
     */
    @Excel(name = "供应商id")
    @ApiModelProperty("供应商id")
    private Long supplierId;

    @ApiModelProperty("供应商")
    private String supplierName;


    @Excel(name = "供应商userId")
    @ApiModelProperty("供应商userId")
    private Long supplierUserId;

    /**
     * 颜色
     */
    @Excel(name = "颜色")
    @ApiModelProperty("颜色")
    private String color;

    /**
     * 材质
     */
    @Excel(name = "材质")
    @ApiModelProperty("材质")
    private String material;

    /**
     * 销售价单位
     */
    @ApiModelProperty("销售价单位")
    private String priceUnit;

    /**
     * 库存单位
     */
    @ApiModelProperty("库存单位")
    private String inventoryUnit;
}
