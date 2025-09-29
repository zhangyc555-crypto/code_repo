package com.soft863.biz.domain.response;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Author tianyakun
 * @Date 2025/3/28 13:50
 * @Description 设计师获取我的案例统计返回参数
 */
@Data
@ApiModel("设计师获取我的案例统计返回参数")
public class MyArchitectCaseStatistics {


    @ApiModelProperty("案例数量")
    private Long caseCount;

    @ApiModelProperty("进入案例库案例数量")
    private Long platformCaseCount;
}
