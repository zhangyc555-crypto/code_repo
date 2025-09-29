package com.soft863.biz.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.project.BizProjectSchedule;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

/**
 * 平台_施工记录对象 biz_build_record
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "施工排期信息")
public class BizBuildScheduleListVO
{
    @ApiModelProperty("工期始")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date startDate;
    @ApiModelProperty("工期止")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date endDate;
    @ApiModelProperty("工人集合")
    List<String> workList;
    @ApiModelProperty("施工计划集合")
    List<BizProjectSchedule> scheduleList;

    public List<String> getWorkList() {
        return workList;
    }

    public void setWorkList(List<String> workList) {
        this.workList = workList;
    }

    public List<BizProjectSchedule> getScheduleList() {
        return scheduleList;
    }

    public void setScheduleList(List<BizProjectSchedule> scheduleList) {
        this.scheduleList = scheduleList;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

}
