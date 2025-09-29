package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 日历配置对象 biz_calendar_config
 *
 * @author soft863
 * @date 2025-04-14
 */
@ApiModel(description = "日历配置对象实体")
public class BizCalendarConfig extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 年份 */
    @Excel(name = "年份")
    @ApiModelProperty("年份")
    private String year;

    /** 类型 1-节假日；2-调休 */
    @Excel(name = "类型",readConverterExp = "1=节假日,2=调休日",combo = "节假日,调休日")
    @ApiModelProperty("类型（1、节假日，2、调休日）")
    private String type;

    /** 节日名称 */
    @Excel(name = "节日名称")
    @ApiModelProperty("节日名称")
    private String festivalName;

    /** 节日、调休日期 */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @Excel(name = "节日/调休日期")
    @ApiModelProperty("节日、调休日期")
    private Date setDate;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setFestivalName(String festivalName)
    {
        this.festivalName = festivalName;
    }

    public String getFestivalName()
    {
        return festivalName;
    }
    public void setSetDate(Date setDate)
    {
        this.setDate = setDate;
    }

    public Date getSetDate()
    {
        return setDate;
    }
    public void setYear(String year)
    {
        this.year = year;
    }

    public String getYear()
    {
        return year;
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
            .append("type", getType())
            .append("festivalName", getFestivalName())
            .append("setDate", getSetDate())
            .append("year", getYear())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("remark", getRemark())
            .toString();
    }
}
