package com.soft863.wx.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 微信小程序_装修报价对象 wx_fitment_offer
 *
 * @author soft863
 * @date 2025-03-19
 */
@ApiModel(description = "wx_装修报价")
public class WxFitmentOffer extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键 */
    private Long id;

    /** 客户id */
    @Excel(name = "客户id")
    @ApiModelProperty("客户id")
    private Long clientId;

    /** 装修类型 */
    @Excel(name = "装修类型")
    @ApiModelProperty("装修类型")
    private String fitmentType;

    /** 房屋户型 */
    @Excel(name = "房屋户型")
    @ApiModelProperty("户型")
    private String houseType;

    /** 房屋面积 */
    @Excel(name = "房屋面积")
    @ApiModelProperty("房屋面积")
    private Double houseArea;

    /** 装修风格 */
    @Excel(name = "装修风格")
    @ApiModelProperty("装修风格")
    private String fitmentStyle;

    /** 是否电梯房 */
    @Excel(name = "是否电梯房")
    @ApiModelProperty("是否电梯房")
    private String isElevator;

    @ApiModelProperty("户型描述")
    private String houseTypeName;

    /** 删除标志 */
    private String delFlag;
    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public String getHouseTypeName() {
        return houseTypeName;
    }

    public void setHouseTypeName(String houseTypeName) {
        this.houseTypeName = houseTypeName;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public void setClientId(Long clientId)
    {
        this.clientId = clientId;
    }

    public Long getClientId()
    {
        return clientId;
    }
    public void setFitmentType(String fitmentType)
    {
        this.fitmentType = fitmentType;
    }

    public String getFitmentType()
    {
        return fitmentType;
    }
    public void setHouseType(String houseType)
    {
        this.houseType = houseType;
    }

    public String getHouseType()
    {
        return houseType;
    }
    public void setHouseArea(Double houseArea)
    {
        this.houseArea = houseArea;
    }

    public Double getHouseArea()
    {
        return houseArea;
    }
    public void setFitmentStyle(String fitmentStyle)
    {
        this.fitmentStyle = fitmentStyle;
    }

    public String getFitmentStyle()
    {
        return fitmentStyle;
    }
    public void setIsElevator(String isElevator)
    {
        this.isElevator = isElevator;
    }

    public String getIsElevator()
    {
        return isElevator;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("clientId", getClientId())
            .append("fitmentType", getFitmentType())
            .append("houseType", getHouseType())
            .append("houseArea", getHouseArea())
            .append("fitmentStyle", getFitmentStyle())
            .append("isElevator", getIsElevator())
            .toString();
    }
}
