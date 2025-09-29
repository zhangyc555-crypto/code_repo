package com.soft863.biz.domain.project;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 平台_施工成果记录详情对象 biz_build_effect_detail_record
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目施工成果详情实体")
public class BizBuildEffectDetailRecord extends BaseEntity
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

    /** 成果id */
    @Excel(name = "成果id")
    @ApiModelProperty("成果id")
    private Long effectId;

    /** 施工成果图 */
    @Excel(name = "施工成果图")
    @ApiModelProperty("施工成果图")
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
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setEffectId(Long effectId)
    {
        this.effectId = effectId;
    }

    public Long getEffectId()
    {
        return effectId;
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
            .append("type", getType())
            .append("effectId", getEffectId())
            .append("remark", getRemark())
            .toString();
    }
}
