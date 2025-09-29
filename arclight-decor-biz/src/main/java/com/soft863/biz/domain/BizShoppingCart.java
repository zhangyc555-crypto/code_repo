package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 购物车对象 biz_shopping_cart
 *
 * @author tianyakun
 * @date 2025-04-09
 */
@Data
@ApiModel(description = "购物车")
public class BizShoppingCart extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;

    @ApiModelProperty("主键列表")
    private List<Long> idList;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;


    /**
     * 客户id
     */
    @Excel(name = "客户id")
    @ApiModelProperty("客户id")
    private Long clientId;

    /**
     * 商品id
     */
    @Excel(name = "商品id")
    @ApiModelProperty("商品id")
    private Long productId;

    /**
     * 商品数量
     */
    @Excel(name = "商品数量")
    @ApiModelProperty("商品数量")
    private Long productCount;

    @ApiModelProperty("商品名称")
    private String productName;


    @ApiModelProperty("状态 0下架 1上架")
    private String status;


    @ApiModelProperty("品牌")
    private String brand;

    @ApiModelProperty("销售价")
    private BigDecimal price;

    @ApiModelProperty("型号")
    private String model;

    @ApiModelProperty("规格")
    private String specification;


    @ApiModelProperty("包装")
    private String productPackage;


    @ApiModelProperty("图片")
    private String imageUrl;
}
