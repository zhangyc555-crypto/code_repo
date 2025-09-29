package com.soft863.biz.domain.project;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 项目管理_施工评价记录详情对象 biz_build_evaluate_file
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目施工评价记录详情实体")
public class BizBuildEvaluateFile extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 评价id */
    @Excel(name = "评价id")
    @ApiModelProperty("评价id")
    private Long evaluateId;

    /** 文件地址 */
    @Excel(name = "文件地址")
    @ApiModelProperty("文件地址")
    private String url;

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
    public void setEvaluateId(Long evaluateId)
    {
        this.evaluateId = evaluateId;
    }

    public Long getEvaluateId()
    {
        return evaluateId;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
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
            .append("evaluateId", getEvaluateId())
            .toString();
    }
}
