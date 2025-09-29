package com.soft863.biz.domain.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;
import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/4/10 15:56
 * @Description
 */
@ApiModel(description = "订单查询请求参数")
@Data
public class BizOrderQueryVo {

    @ApiModelProperty("类型 1:商城订单 2:辅材订单")
    private String productType;

    @ApiModelProperty("订单编号")
    private String orderNo;

    @ApiModelProperty("订单状态 0:待确认,1:待上传付款凭证,2:待生产,3:待发货," +
            "4:待收货,5:待安装,6:待验收,7:已完成,8:已取消,")
    private String status;

    @ApiModelProperty("供应商id")
    private Long supplierId;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("下单时间开始")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate startDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("下单时间结束")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate endDate;


    /**
     * 供应商userId
     */
    private Long supplierUserId;

    /**
     * 退货状态 0:默认 1:待处理 2:退货中 3:已完成 4:已拒绝
     */
    private List<String> returnStatusList;
}
