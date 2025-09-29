package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;

/**
 * 订单商品信息对象 biz_order_product
 *
 * @author tianyakun
 * @date 2025-04-10
 */
@Data
@ApiModel(description = "订单商品信息")
public class BizOrderProduct extends BaseEntity {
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
     * 商品名称
     */
    @Excel(name = "商品名称")
    @ApiModelProperty("商品名称")
    private String productName;

    /**
     * 商品编号
     */
    @Excel(name = "商品编号")
    @ApiModelProperty("商品编号")
    private String productNo;

    /**
     * 商品类型id
     */
    @Excel(name = "商品类型id")
    @ApiModelProperty("商品类型id")
    private Long classificationId;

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

    /**
     * 供应商userId
     */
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
     * 包装
     */
    @Excel(name = "包装")
    @ApiModelProperty("包装")
    private String productPackage;

    /**
     * 描述
     */
    @Excel(name = "描述")
    @ApiModelProperty("描述")
    private String description;

    /**
     * 图片url(多个用逗号分隔开)
     */
    @Excel(name = "图片url(多个用逗号分隔开)")
    @ApiModelProperty("图片url(多个用逗号分隔开)")
    private String imageUrl;

    /**
     * 是否安装 0:否 1:是
     */
    @Excel(name = "是否安装 0:否 1:是")
    @ApiModelProperty("是否安装 0:否 1:是")
    private String installFlag;

    /**
     * 是否定制 0:否 1:是
     */
    @Excel(name = "是否定制 0:否 1:是")
    @ApiModelProperty("是否定制 0:否 1:是")
    private String customFlag;

    /**
     * 图文描述
     */
    @Excel(name = "图文描述")
    @ApiModelProperty("图文描述")
    private String graphicDescription;

    /**
     * 商品类型名称
     */
    @Excel(name = "商品类型名称")
    @ApiModelProperty("商品类型名称")
    private String classificationName;

    /**
     * 供应商名称
     */
    @Excel(name = "供应商名称")
    @ApiModelProperty("供应商名称")
    private String supplierName;

    /**
     * 商品数量
     */
    @Excel(name = "商品数量")
    @ApiModelProperty("商品数量")
    private Long productCount;

    /**
     * 商品金额
     */
    @Excel(name = "商品金额")
    @ApiModelProperty("商品金额")
    private BigDecimal productAmount;

    /**
     * 采购选材id
     */
    @Excel(name = "采购选材id")
    @ApiModelProperty("采购选材id")
    private Long selectionTypeId;

    /**
     * 采购选材名称
     */
    @Excel(name = "采购选材名称")
    @ApiModelProperty("采购选材名称")
    private String selectionTypeName;

    /**
     * 商品类型 1:商品 2:辅材
     */
    @Excel(name = "商品类型 1:商品 2:辅材")
    @ApiModelProperty("商品类型 1:商品 2:辅材")
    private String productType;

    /**
     * 期望到货日期
     */
    private Date expectedArrivalDate;

    /**
     * 自动收货时间(供应商上传送货凭证后天数)
     */
    private Integer automaticDeliveryDate;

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
