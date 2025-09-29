package com.soft863.biz.domain.vo;

import com.soft863.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;


/**
 * 设计师小程序任务列表返回参数
 *
 * @author tianyakun
 * @date 2025-03-28
 */
@Api(tags = "设计师小程序任务列表返回实体类")
@Data
public class WxArchitectTaskListVO {
    @ApiModelProperty("全部")
    private int allCount;
    @ApiModelProperty("未开始")
    private int NoStartCount;
    @ApiModelProperty("进行中")
    private int proceedCount;
    @ApiModelProperty("已完成")
    private int finishCount;
    @ApiModelProperty("项目集合，分页")
    private TableDataInfo dataInfo;


}
