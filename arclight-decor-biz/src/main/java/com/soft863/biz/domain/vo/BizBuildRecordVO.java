package com.soft863.biz.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.project.BizBuildRecord;
import com.soft863.biz.domain.vo.BizBuildRecordDateVO;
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
@Api(tags = "工人施工信息")
public class BizBuildRecordVO
{
    /** 类型 */
    @ApiModelProperty("类型")
    private String item;
    @ApiModelProperty("工期始")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date startDate;
    @ApiModelProperty("工期止")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date endDate;
    List<String> workList;
    private List<BizBuildRecordDateVO> dateVOList;

    public List<String> getWorkList() {
        return workList;
    }

    public void setWorkList(List<String> workList) {
        this.workList = workList;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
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

    public List<BizBuildRecordDateVO> getDateVOList() {
        return dateVOList;
    }

    public void setDateVOList(List<BizBuildRecordDateVO> dateVOList) {
        this.dateVOList = dateVOList;
    }
}
