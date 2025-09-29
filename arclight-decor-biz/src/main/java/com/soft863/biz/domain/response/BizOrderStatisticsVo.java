package com.soft863.biz.domain.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Author tianyakun
 * @Date 2025/4/10 15:56
 * @Description
 */
@ApiModel(description = "订单统计返回参数")
@Data
public class BizOrderStatisticsVo {

    @ApiModelProperty("商品下单量")
    private Long orderCount;


    @ApiModelProperty("待发货数量")
    private Long toSentCount;

    @ApiModelProperty("待收货数量")
    private Long toReceiveCount;

    @ApiModelProperty("商品成交金额")
    private BigDecimal orderAmount;

}
