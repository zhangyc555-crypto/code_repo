package com.soft863.biz.domain.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 项目报价费用总和
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@Data
@ApiModel(description = "项目报价费用总和")
public class BizProjectOfferTotalVO {


    @ApiModelProperty("主材合计")
    private BigDecimal mainQuantity;

    @ApiModelProperty("辅材合计")
    private BigDecimal auxiliaryQuantity;

    @ApiModelProperty("人工合计")
    private BigDecimal labourQuantity;



}
