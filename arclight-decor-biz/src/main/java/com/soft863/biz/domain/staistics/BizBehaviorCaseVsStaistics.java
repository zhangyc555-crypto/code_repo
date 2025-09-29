package com.soft863.biz.domain.staistics;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 用户行为统计_装修案例浏览量和分享量统计对象 biz_behavior_case_vs_staistics
 *
 * @author soft863
 * @date 2025-03-25
 */
@ApiModel(description = "用户行为统计_装修案例浏览量和分享量")
public class BizBehaviorCaseVsStaistics extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 使用量 */
    @Excel(name = "使用量")
    @ApiModelProperty("使用量")
    private Long useNum;

    /** 类型 */
    @Excel(name = "类型")
    @ApiModelProperty("类型0、浏览量，1、分享量")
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
    public void setUseNum(Long useNum)
    {
        this.useNum = useNum;
    }

    public Long getUseNum()
    {
        return useNum;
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
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("useNum", getUseNum())
            .append("type", getType())
            .toString();
    }
}
