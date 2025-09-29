package com.soft863.biz.domain.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

/**
 * @Author tianyakun
 * @Date 2025/4/10 15:56
 * @Description
 */
@ApiModel(description = "退货订单查询请求参数")
@Data
public class BizOrderReturnApplicationQueryVo {
    @ApiModelProperty("申请状态 0:待处理 1:退货中 2:已完成 3:已拒绝")
    private String applicationStatus;

    @ApiModelProperty("订单编号")
    private String orderNo;

    @ApiModelProperty("联系人")
    private String recipient;
    private String clientName;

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
    private Long supplierId;
    private String supplierName;
}
