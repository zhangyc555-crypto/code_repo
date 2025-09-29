package com.soft863.biz.domain.vo;

import com.soft863.common.core.page.TableDataInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;


/**
 * 项目管理对象 biz_project_info
 *
 * @author soft863
 * @date 2025-03-28
 */
@Api(tags = "项目管理实体")
public class BizProjectInfoVO
{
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

    public int getAllCount() {
        return allCount;
    }

    public void setAllCount(int allCount) {
        this.allCount = allCount;
    }

    public int getNoStartCount() {
        return NoStartCount;
    }

    public void setNoStartCount(int noStartCount) {
        NoStartCount = noStartCount;
    }

    public int getProceedCount() {
        return proceedCount;
    }

    public void setProceedCount(int proceedCount) {
        this.proceedCount = proceedCount;
    }

    public int getFinishCount() {
        return finishCount;
    }

    public void setFinishCount(int finishCount) {
        this.finishCount = finishCount;
    }

    public TableDataInfo getDataInfo() {
        return dataInfo;
    }

    public void setDataInfo(TableDataInfo dataInfo) {
        this.dataInfo = dataInfo;
    }
}
