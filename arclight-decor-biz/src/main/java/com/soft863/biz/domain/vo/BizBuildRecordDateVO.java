package com.soft863.biz.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.project.BizBuildRecord;

import java.util.Date;
import java.util.List;

/**
 * 平台_施工记录对象 biz_build_record
 *
 * @author soft863
 * @date 2025-03-31
 */
public class BizBuildRecordDateVO
{
    private Long id;
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date buildDate;
    private List<BizBuildRecord> buildRecordList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getBuildDate() {
        return buildDate;
    }

    public void setBuildDate(Date buildDate) {
        this.buildDate = buildDate;
    }

    public List<BizBuildRecord> getBuildRecordList() {
        return buildRecordList;
    }

    public void setBuildRecordList(List<BizBuildRecord> buildRecordList) {
        this.buildRecordList = buildRecordList;
    }
}
