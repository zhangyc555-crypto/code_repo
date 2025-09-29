package com.soft863.biz.domain.response;

import com.soft863.biz.domain.BizMeasureHouseOfferDetail;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 量房预约_详细报价对象 biz_measure_house_offer_detail
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@Data
@ApiModel(description = "详细报价返回参数")
public class BizMeasureHouseOfferDetailVO{

    @ApiModelProperty("类目")
    private String item;

    @ApiModelProperty("主材合计")
    private BigDecimal mainQuantity;

    @ApiModelProperty("辅材合计")
    private BigDecimal auxiliaryQuantity;

    @ApiModelProperty("人工合计")
    private BigDecimal labourQuantity;

    @ApiModelProperty("详细报价列表")
    private List<BizMeasureHouseOfferDetail> offerDetailList;


}
