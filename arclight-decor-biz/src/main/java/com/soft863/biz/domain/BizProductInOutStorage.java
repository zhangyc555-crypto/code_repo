package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 商品出入库对象 biz_product_in_out_storage
 *
 * @author tianyakun
 * @date 2025-04-06
 */
@Data
@ApiModel(description = "商品出入库")
public class BizProductInOutStorage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 商品id
     */
    @Excel(name = "商品id")
    @ApiModelProperty("商品id")
    private Long productId;

    /**
     * 入库数量
     */
    @Excel(name = "入库数量")
    @ApiModelProperty("入库数量")
    private Long inStorageQuantity=0L;

    /**
     * 出库数量
     */
    @Excel(name = "出库数量")
    @ApiModelProperty("出库数量")
    private Long outStorageQuantity=0L;

}
