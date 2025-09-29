package com.soft863.biz.domain.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/4/10 15:56
 * @Description
 */
@ApiModel(description = "下单请求参数")
@Data
public class BizOrderCreateVo {

    @ApiModelProperty("地址id")
    private Long clientAddressId;


    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("期望到货日期")
    private Date expectedArrivalDate;

    @ApiModelProperty("下单商品列表")
    private List<BizOrderCreateProductVo> productList;
}
