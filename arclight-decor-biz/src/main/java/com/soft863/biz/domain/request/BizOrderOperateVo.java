package com.soft863.biz.domain.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author tianyakun
 * @Date 2025/4/10 15:56
 * @Description
 */
@ApiModel(description = "操作订单请求参数")
@Data
public class BizOrderOperateVo {


    @ApiModelProperty("订单编号")
    private String orderNo;

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("图片url")
    private String imageUrl;


    @ApiModelProperty("配送方式")
    private String deliveryType;

    @ApiModelProperty("物流单号")
    private String trackingNumber;

}
