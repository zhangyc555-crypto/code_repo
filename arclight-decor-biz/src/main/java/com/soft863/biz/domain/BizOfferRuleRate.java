package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 平台_智能报价-规则管理对象 biz_offer_rule_rate
 *
 * @author soft863
 * @date 2025-03-24
 */
@Api(tags = "智能报价-得房率")
public class BizOfferRuleRate extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 楼梯房得房率 */
    @ApiModelProperty("楼梯房得房率")
    @Excel(name = "楼梯房得房率")
    private Double staircaseRate;

    /** 电梯房得房率 */
    @ApiModelProperty("电梯房得房率")
    @Excel(name = "电梯房得房率")
    private Double elevatorRate;

    public Double getStaircaseRate() {
        return staircaseRate;
    }

    public void setStaircaseRate(Double staircaseRate) {
        this.staircaseRate = staircaseRate;
    }

    public Double getElevatorRate() {
        return elevatorRate;
    }

    public void setElevatorRate(Double elevatorRate) {
        this.elevatorRate = elevatorRate;
    }

    private List<BizOfferRuleRough> roughList;

    public List<BizOfferRuleRough> getRoughList() {
        return roughList;
    }

    public void setRoughList(List<BizOfferRuleRough> roughList) {
        this.roughList = roughList;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("delFlag", getDelFlag())
            .toString();
    }
}
