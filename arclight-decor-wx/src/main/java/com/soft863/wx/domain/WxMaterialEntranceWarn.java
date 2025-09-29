package com.soft863.wx.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 材料进场提醒对象 wx_material_entrance_warn
 *
 * @author soft863
 * @date 2025-04-09
 */
@ApiModel("材料进场提醒")
public class WxMaterialEntranceWarn extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 项目编号 */
    @Excel(name = "项目编号")
    @ApiModelProperty("项目编号")
    private String projectCode;

    /** 类目 */
    @Excel(name = "类目")
    @ApiModelProperty("类目")
    private String item;

    /** 提前提醒天数 */
    @Excel(name = "提前提醒天数")
    @ApiModelProperty("提前提醒天数")
    private Long warnDay;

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
    public void setProjectCode(String projectCode)
    {
        this.projectCode = projectCode;
    }

    public String getProjectCode()
    {
        return projectCode;
    }
    public void setItem(String item)
    {
        this.item = item;
    }

    public String getItem()
    {
        return item;
    }
    public void setWarnDay(Long warnDay)
    {
        this.warnDay = warnDay;
    }

    public Long getWarnDay()
    {
        return warnDay;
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
            .append("projectCode", getProjectCode())
            .append("item", getItem())
            .append("warnDay", getWarnDay())
            .toString();
    }
}
