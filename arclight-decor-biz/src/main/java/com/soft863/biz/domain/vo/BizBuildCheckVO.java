package com.soft863.biz.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.BizBuildCheckFile;
import com.soft863.biz.domain.project.BizBuildCheckRecord;
import com.soft863.biz.domain.project.BizBuildCheckRecordDetail;
import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

/**
 * 项目验收信息 biz_build_record
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目验收信息")
public class BizBuildCheckVO
{
    @ApiModelProperty("工期始")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date startDate;
    @ApiModelProperty("工期止")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date endDate;
    @ApiModelProperty("工人集合")
    List<String> workList;
    @ApiModelProperty("验收申请集合")
    private List<BizBuildCheckRecord> checkList;

    public List<String> getWorkList() {
        return workList;
    }

    public void setWorkList(List<String> workList) {
        this.workList = workList;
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

    public List<BizBuildCheckRecord> getCheckList() {
        return checkList;
    }

    public void setCheckList(List<BizBuildCheckRecord> checkList) {
        this.checkList = checkList;
    }
}
