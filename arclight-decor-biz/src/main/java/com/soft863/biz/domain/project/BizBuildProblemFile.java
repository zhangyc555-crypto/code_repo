package com.soft863.biz.domain.project;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 平台项目关联_问题反馈、管家确认文件对象 biz_build_problem_file
 *
 * @author soft863
 * @date 2025-04-07
 */
@Api(tags = "问题反馈相关文件实体")
public class BizBuildProblemFile extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 问题id */
    @Excel(name = "问题id")
    @ApiModelProperty("问题id")
    private Long problemId;

    /** 审核id */
    @Excel(name = "审核id")
    @ApiModelProperty("审核id")
    private Long auditId;

    /** 文件地址 */
    @Excel(name = "文件地址")
    @ApiModelProperty("文件地址")
    private String url;

    /** 类型（0、问题反馈，1、确认、审核，2、问题回复） */
    @Excel(name = "类型", readConverterExp = "0=、问题反馈，1、确认、审核、回复")
    @ApiModelProperty("类型（0、问题反馈，1、确认、审核、回复）")
    private String type;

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
    public void setProblemId(Long problemId)
    {
        this.problemId = problemId;
    }

    public Long getProblemId()
    {
        return problemId;
    }
    public void setAuditId(Long auditId)
    {
        this.auditId = auditId;
    }

    public Long getAuditId()
    {
        return auditId;
    }
    public void setUrl(String url)
    {
        this.url = url;
    }

    public String getUrl()
    {
        return url;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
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
            .append("problemId", getProblemId())
            .append("auditId", getAuditId())
            .append("url", getUrl())
            .append("type", getType())
            .toString();
    }
}
