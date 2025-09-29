package com.soft863.biz.domain.staistics;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 用户行为统计_用户活跃量对象 biz_behavior_client_active_staistics
 *
 * @author soft863
 * @date 2025-04-25
 */
@ApiModel(description = "用户行为统计_用户活跃量")
public class BizBehaviorClientActiveStaistics extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 活跃量 */
    @Excel(name = "活跃量")
    @ApiModelProperty("活跃量")
    private Long activeNum;

    private Long clientId;

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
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
    public void setActiveNum(Long activeNum)
    {
        this.activeNum = activeNum;
    }

    public Long getActiveNum()
    {
        return activeNum;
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
            .append("activeNum", getActiveNum())
            .toString();
    }
}
