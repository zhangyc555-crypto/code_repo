package com.soft863.biz.domain.staistics;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 用户行为统计_商品成交金额对象 biz_behavior_product_deal_staistics
 *
 * @author soft863
 * @date 2025-03-25
 */
@ApiModel(description = "用户行为统计_商品成交金额")
public class BizBehaviorProductDealStaistics extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 成交金额 */
    @Excel(name = "成交金额")
    @ApiModelProperty("成交金额")
    private Long dealQuantity;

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
    public void setDealQuantity(Long dealQuantity)
    {
        this.dealQuantity = dealQuantity;
    }

    public Long getDealQuantity()
    {
        return dealQuantity;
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
            .append("dealQuantity", getDealQuantity())
            .toString();
    }
}
