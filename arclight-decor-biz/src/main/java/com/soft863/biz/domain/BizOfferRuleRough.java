package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 平台_智能报价-规则管理_粗报价设置对象 biz_offer_rule_rough
 *
 * @author soft863
 * @date 2025-03-24
 */
@Api(tags = "智能报价-粗报价设置")
public class BizOfferRuleRough extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 得房率范围A */
    @Excel(name = "得房率范围")
    @ApiModelProperty("得房率范围_起")
    private Long beginRate;

    /** 得房率范围B */
    @Excel(name = "得房率范围")
    @ApiModelProperty("得房率范围_止")
    private Long endRate;

    /** 客餐厅面积 */
    @Excel(name = "客餐厅面积")
    @ApiModelProperty("客餐厅面积对应的设置id")
    private Long guestSetId;

    /** 卧室数量 */
    @Excel(name = "卧室数量")
    @ApiModelProperty("卧室数量")
    private Long bedroomNum;

    /** 厨房面积 */
    @Excel(name = "厨房面积")
    @ApiModelProperty("厨房面积对应的设置id")
    private Long kitchenSetId;

    /** 卫生间数量 */
    @Excel(name = "卫生间数量")
    @ApiModelProperty("卫生间数量")
    private int restNum;

    /** 阳台数量 */
    @Excel(name = "阳台数量")
    @ApiModelProperty("阳台数量")
    private int balconyNum;

    /** 装修类型 */
    @Excel(name = "装修类型")
    @ApiModelProperty("装修类型")
    private String fitmentType;

    /**前期准备**/
    @Excel(name = "前期准备")
    @ApiModelProperty("前期准备对应的设置id")
    private Long prepareId;

    /** 备选 */
    @Excel(name = "备选")
    @ApiModelProperty("备选对应的设置id")
    private Long reserveId;

    @ApiModelProperty("粗报价明细对象列表_卧室")
    private List<BizOfferRuleRoughDetail> bedroomList;

    @ApiModelProperty("粗报价明细对象列表_卫生间")
    private List<BizOfferRuleRoughDetail> restList;

    @ApiModelProperty("粗报价明细对象列表_阳台")
    private List<BizOfferRuleRoughDetail> balconyList;

    private String guestName;
    private String kitchenName;
    private String prepareName;
    private String reserveName;

    public String getGuestName() {
        return guestName;
    }

    public void setGuestName(String guestName) {
        this.guestName = guestName;
    }

    public String getKitchenName() {
        return kitchenName;
    }

    public void setKitchenName(String kitchenName) {
        this.kitchenName = kitchenName;
    }

    public String getPrepareName() {
        return prepareName;
    }

    public void setPrepareName(String prepareName) {
        this.prepareName = prepareName;
    }

    public String getReserveName() {
        return reserveName;
    }

    public void setReserveName(String reserveName) {
        this.reserveName = reserveName;
    }

    public Long getPrepareId() {
        return prepareId;
    }

    public void setPrepareId(Long prepareId) {
        this.prepareId = prepareId;
    }

    public Long getReserveId() {
        return reserveId;
    }

    public void setReserveId(Long reserveId) {
        this.reserveId = reserveId;
    }

    public List<BizOfferRuleRoughDetail> getBedroomList() {
        return bedroomList;
    }

    public void setBedroomList(List<BizOfferRuleRoughDetail> bedroomList) {
        this.bedroomList = bedroomList;
    }

    public List<BizOfferRuleRoughDetail> getRestList() {
        return restList;
    }

    public void setRestList(List<BizOfferRuleRoughDetail> restList) {
        this.restList = restList;
    }

    public List<BizOfferRuleRoughDetail> getBalconyList() {
        return balconyList;
    }

    public void setBalconyList(List<BizOfferRuleRoughDetail> balconyList) {
        this.balconyList = balconyList;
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
    public void setBeginRate(Long beginRate)
    {
        this.beginRate = beginRate;
    }

    public Long getBeginRate()
    {
        return beginRate;
    }
    public void setEndRate(Long endRate)
    {
        this.endRate = endRate;
    }

    public Long getEndRate()
    {
        return endRate;
    }
    public void setGuestSetId(Long guestSetId)
    {
        this.guestSetId = guestSetId;
    }

    public Long getGuestSetId()
    {
        return guestSetId;
    }
    public void setBedroomNum(Long bedroomNum)
    {
        this.bedroomNum = bedroomNum;
    }

    public Long getBedroomNum()
    {
        return bedroomNum;
    }
    public void setKitchenSetId(Long kitchenSetId)
    {
        this.kitchenSetId = kitchenSetId;
    }

    public Long getKitchenSetId()
    {
        return kitchenSetId;
    }
    public void setRestNum(int restNum)
    {
        this.restNum = restNum;
    }

    public int getRestNum()
    {
        return restNum;
    }
    public void setBalconyNum(int balconyNum)
    {
        this.balconyNum = balconyNum;
    }

    public int getBalconyNum()
    {
        return balconyNum;
    }
    public void setFitmentType(String fitmentType)
    {
        this.fitmentType = fitmentType;
    }

    public String getFitmentType()
    {
        return fitmentType;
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
            .append("beginRate", getBeginRate())
            .append("endRate", getEndRate())
            .append("guestSetId", getGuestSetId())
            .append("bedroomNum", getBedroomNum())
            .append("kitchenSetId", getKitchenSetId())
            .append("restNum", getRestNum())
            .append("balconyNum", getBalconyNum())
            .append("fitmentType", getFitmentType())
            .toString();
    }
}
