package com.soft863.biz.domain.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author tianyakun
 * @Date 2025/4/10 15:56
 * @Description
 */
@ApiModel(description = "退货订单统计返回参数")
@Data
public class BizOrderReturnApplicationStatisticsVo {

    @ApiModelProperty("全部申请")
    private Long totalCount;


    @ApiModelProperty("待处理数量")
    private Long toDisposeCount;

    @ApiModelProperty("退货中数量")
    private Long beingReturnedCount;

    @ApiModelProperty("已完成数量")
    private Long completedCount;

    @ApiModelProperty("已拒绝数量")
    private Long rejectCount;

}
