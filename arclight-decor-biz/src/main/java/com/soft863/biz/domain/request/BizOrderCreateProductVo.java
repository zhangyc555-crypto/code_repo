package com.soft863.biz.domain.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author tianyakun
 * @Date 2025/4/10 15:56
 * @Description
 */
@ApiModel(description = "下单商品请求参数")
@Data
public class BizOrderCreateProductVo {

    @ApiModelProperty("商品id")
    private Long productId;


    @ApiModelProperty("商品数量")
    private Long productCount;


}
