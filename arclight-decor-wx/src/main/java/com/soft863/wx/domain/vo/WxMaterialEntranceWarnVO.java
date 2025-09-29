package com.soft863.wx.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

/**
 * 材料进场提醒对象 wx_material_entrance_warn
 *
 * @author soft863
 * @date 2025-04-09
 */
@ApiModel("材料进场提醒")
public class WxMaterialEntranceWarnVO
{
    private static final long serialVersionUID = 1L;
    @ApiModelProperty("主键Id")
    private Long id;
    @ApiModelProperty("类型")
    private String item;
    @ApiModelProperty("内容")
    private String context;
    @ApiModelProperty("工期始")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date startDate;
    @ApiModelProperty("工期止")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date endDate;
    List<String> workList;

    /** 提前提醒天数 */
    @ApiModelProperty("提前提醒天数")
    private Long warnDay;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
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

    public List<String> getWorkList() {
        return workList;
    }

    public void setWorkList(List<String> workList) {
        this.workList = workList;
    }

    public Long getWarnDay() {
        return warnDay;
    }

    public void setWarnDay(Long warnDay) {
        this.warnDay = warnDay;
    }
}
