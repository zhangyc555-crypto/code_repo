package com.soft863.biz.domain.staistics;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 用户行为统计_热门功能统计对象 biz_behavior_hot_staistics
 *
 * @author soft863
 * @date 2025-03-25
 */
@ApiModel(description = "用户行为统计_热门功能使用量")
public class BizBehaviorHotStaistics extends BaseEntity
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

    /** 功能类型 */
    @Excel(name = "功能类型")
    @ApiModelProperty("功能类型")
    private String functionalType;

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
    public void setFunctionalType(String functionalType)
    {
        this.functionalType = functionalType;
    }

    public String getFunctionalType()
    {
        return functionalType;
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
            .append("functionalType", getFunctionalType())
            .toString();
    }
}
