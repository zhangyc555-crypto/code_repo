package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 平台_智能报价-规则管理_粗报价详细设置对象 biz_offer_rule_rough_detail
 *
 * @author soft863
 * @date 2025-03-24
 */
@Api(tags = "智能报价-粗报价详细设置")
public class BizOfferRuleRoughDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 面积 */
    @Excel(name = "面积")
    @ApiModelProperty("面积对应的规则id")
    private Long setId;

    /** 房间类型 */
    @Excel(name = "房间类型")
    @ApiModelProperty("房间类型")
    private String houseType;

    private Long roughId;

    private String setName;

    public Long getRoughId() {
        return roughId;
    }

    public void setRoughId(Long roughId) {
        this.roughId = roughId;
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
    public void setSetId(Long setId)
    {
        this.setId = setId;
    }

    public Long getSetId()
    {
        return setId;
    }
    public void setHouseType(String houseType)
    {
        this.houseType = houseType;
    }

    public String getHouseType()
    {
        return houseType;
    }

    public String getSetName() {
        return setName;
    }

    public void setSetName(String setName) {
        this.setName = setName;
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
            .append("setId", getSetId())
            .append("houseType", getHouseType())
            .toString();
    }
}
