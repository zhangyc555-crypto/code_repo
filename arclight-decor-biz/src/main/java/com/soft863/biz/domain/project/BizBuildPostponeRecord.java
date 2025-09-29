package com.soft863.biz.domain.project;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 项目管理_项目延期记录对象 biz_build_postpone_record
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目延期记录实体")
public class BizBuildPostponeRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 类型 */
    @Excel(name = "类型")
    @ApiModelProperty("类型")
    private String type;

    /** 项目id */
    @Excel(name = "项目id")
    @ApiModelProperty("项目id")
    private Long projectId;

    /** 审核状态 */
    @Excel(name = "审核状态")
    @ApiModelProperty("审核状态")
    private String status;

    /** 审核人id */
    @Excel(name = "审核人id")
    @ApiModelProperty("审核人id")
    private Long userId;

    /** 备注 */
    @Excel(name = "备注")
    @ApiModelProperty("审核备注")
    private String auditRemark;

    /** 申请人id */
    @Excel(name = "申请人id")
    @ApiModelProperty("申请人id")
    private Long applyUser;

    /** 申请原因 */
    @Excel(name = "申请原因")
    @ApiModelProperty("申请原因")
    private String applyRemark;

    @ApiModelProperty("延期天数")
    private int postponeDay;

    @ApiModelProperty("排期id")
    private Long scheduleId;

    @ApiModelProperty("施工内容")
    private String context;

    /** 开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("开始日期")
    private Date startDate;

    /** 结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("现工期结束日期")
    private Date endDate;


    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("原工期开始日期")
    private Date oldStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("原工期结束日期")
    private Date oldEndDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("延期开始日期")
    private Date delayStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("延期结束日期")
    private Date delayEndDate;

    @ApiModelProperty("类目")
    private String item;

    public Date getDelayStartDate() {
        return delayStartDate;
    }

    public void setDelayStartDate(Date delayStartDate) {
        this.delayStartDate = delayStartDate;
    }

    public Date getDelayEndDate() {
        return delayEndDate;
    }

    public void setDelayEndDate(Date delayEndDate) {
        this.delayEndDate = delayEndDate;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public String getContext() {
        return context;
    }

    public void setContext(String context) {
        this.context = context;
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

    public Date getOldStartDate() {
        return oldStartDate;
    }

    public void setOldStartDate(Date oldStartDate) {
        this.oldStartDate = oldStartDate;
    }

    public Date getOldEndDate() {
        return oldEndDate;
    }

    public void setOldEndDate(Date oldEndDate) {
        this.oldEndDate = oldEndDate;
    }

    public Long getScheduleId() {
        return scheduleId;
    }

    public void setScheduleId(Long scheduleId) {
        this.scheduleId = scheduleId;
    }

    public int getPostponeDay() {
        return postponeDay;
    }

    public void setPostponeDay(int postponeDay) {
        this.postponeDay = postponeDay;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag()
    {
        return delFlag;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    public Long getProjectId()
    {
        return projectId;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }
    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }
    public void setAuditRemark(String auditRemark)
    {
        this.auditRemark = auditRemark;
    }

    public String getAuditRemark()
    {
        return auditRemark;
    }
    public void setApplyUser(Long applyUser)
    {
        this.applyUser = applyUser;
    }

    public Long getApplyUser()
    {
        return applyUser;
    }
    public void setApplyRemark(String applyRemark)
    {
        this.applyRemark = applyRemark;
    }

    public String getApplyRemark()
    {
        return applyRemark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("delFlag", getDelFlag())
            .append("type", getType())
            .append("projectId", getProjectId())
            .append("status", getStatus())
            .append("userId", getUserId())
            .append("auditRemark", getAuditRemark())
            .append("applyUser", getApplyUser())
            .append("applyRemark", getApplyRemark())
            .toString();
    }
}
