package com.soft863.wx.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.BizSetBuildWorker;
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
public class WxMaterialScheduleWarnVO
{
    private static final long serialVersionUID = 1L;
    private Long id;
    @ApiModelProperty("项目编号")
    private String projectCode;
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
    /** 提前提醒天数 */
    @ApiModelProperty("提前提醒天数")
    private Long warnDay;
    @ApiModelProperty("客户电话")
    private String clientPhone;
    private Long clientId;
    @ApiModelProperty("供应商")
    private Long supperId;
    @ApiModelProperty("管家")
    private Long majordomoId;
    @ApiModelProperty("团队负责人")
    private Long overManId;

    List<BizSetBuildWorker> workList;

    public String getProjectCode() {
        return projectCode;
    }

    public void setProjectCode(String projectCode) {
        this.projectCode = projectCode;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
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

    public Long getWarnDay() {
        return warnDay;
    }

    public void setWarnDay(Long warnDay) {
        this.warnDay = warnDay;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getClientPhone() {
        return clientPhone;
    }

    public void setClientPhone(String clientPhone) {
        this.clientPhone = clientPhone;
    }

    public Long getSupperId() {
        return supperId;
    }

    public void setSupperId(Long supperId) {
        this.supperId = supperId;
    }

    public Long getMajordomoId() {
        return majordomoId;
    }

    public void setMajordomoId(Long majordomoId) {
        this.majordomoId = majordomoId;
    }

    public Long getOverManId() {
        return overManId;
    }

    public void setOverManId(Long overManId) {
        this.overManId = overManId;
    }

    public List<BizSetBuildWorker> getWorkList() {
        return workList;
    }

    public void setWorkList(List<BizSetBuildWorker> workList) {
        this.workList = workList;
    }
}
