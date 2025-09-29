package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 项目管理_质保清单对象 biz_warranty_info
 *
 * @author soft863
 * @date 2025-04-16
 */
@ApiModel(description = "质保清单")
public class BizWarrantyInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 内容 */
    @Excel(name = "内容")
    @ApiModelProperty("质保内容")
    private String content;

    /** 项目id */
    @Excel(name = "项目id")
    @ApiModelProperty("项目id")
    private Long projectId;

    /** 状态 */
    @Excel(name = "状态")
    @ApiModelProperty("状态")
    private String status;

    /** 确认人 */
    @Excel(name = "确认人")
    @ApiModelProperty("确认人")
    private Long userId;

    /** 质保天数 */
    @Excel(name = "质保天数")
    @ApiModelProperty("质保天数")
    private Long warrantyDay;

    /** 剩余天数 */
    @Excel(name = "剩余天数")
    @ApiModelProperty("剩余天数")
    private Long leftDay;

    @ApiModelProperty("确认时间")
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss",timezone = "GMT+8")
    private Date verifyDate;

    public Date getVerifyDate() {
        return verifyDate;
    }

    public void setVerifyDate(Date verifyDate) {
        this.verifyDate = verifyDate;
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
    public void setContent(String content)
    {
        this.content = content;
    }

    public String getContent()
    {
        return content;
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
    public void setWarrantyDay(Long warrantyDay)
    {
        this.warrantyDay = warrantyDay;
    }

    public Long getWarrantyDay()
    {
        return warrantyDay;
    }
    public void setLeftDay(Long leftDay)
    {
        this.leftDay = leftDay;
    }

    public Long getLeftDay()
    {
        return leftDay;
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
            .append("content", getContent())
            .append("projectId", getProjectId())
            .append("status", getStatus())
            .append("userId", getUserId())
            .append("warrantyDay", getWarrantyDay())
            .append("leftDay", getLeftDay())
            .toString();
    }
}
