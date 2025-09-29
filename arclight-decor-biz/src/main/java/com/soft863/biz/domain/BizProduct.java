package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 商品对象 biz_product
 *
 * @author tianyakun
 * @date 2025-04-06
 */
@Data
@ApiModel(description = "商品")
public class BizProduct extends BaseEntity {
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
    @ApiModelProperty("删除标志")
    private String delFlag;


    @ApiModelProperty("关键词")
    private String keyword;

    /**
     * 商品名称
     */
    @Excel(name = "商品名称")
    @ApiModelProperty("商品名称")
    private String productName;

    /**
     * 状态 0下架 1上架
     */
    @Excel(name = "状态 0下架 1上架")
    @ApiModelProperty("状态 0下架 1上架")
    private String status;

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

    @ApiModelProperty("商品类型")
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

    @ApiModelProperty("价格区间")
    private String priceRange;


    @ApiModelProperty("销售价最大值")
    private BigDecimal priceMax;

    @ApiModelProperty("销售价最小值")
    private BigDecimal priceMin;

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

    @ApiModelProperty("供应商")
    private String supplierName;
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

    @ApiModelProperty("图文描述")
    private String graphicDescription;

    @ApiModelProperty("图片")
    private String imageUrl;

    @Excel(name = "是否安装 0:否 1:是")
    @ApiModelProperty("是否安装 0:否 1:是")
    private String installFlag;

    @Excel(name = "是否定制 0:否 1:是")
    @ApiModelProperty("是否定制 0:否 1:是")
    private String customFlag;

    @ApiModelProperty("热度排序")
    private String heatSort;

    @ApiModelProperty("是否收藏 0:否 1:是")
    private String collectFlag= String.valueOf(Constants.NUM_ZERO);

    @ApiModelProperty("购物车商品数量")
    private Long shoppingCartProductCount=Long.valueOf(Constants.NUM_ZERO);

    /**
     * 商品数量
     */
    private Long productCount;

    @ApiModelProperty("自动收货时间(供应商上传送货凭证后天数)")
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
