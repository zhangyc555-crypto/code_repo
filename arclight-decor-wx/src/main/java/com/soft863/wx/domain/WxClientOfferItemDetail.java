package com.soft863.wx.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 小程序_客户获取报价记录详情对象 wx_client_offer_item_detail
 *
 * @author soft863
 * @date 2025-03-25
 */
@ApiModel(description = "客户信息获取报价详情")
public class WxClientOfferItemDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 类目 */
    @Excel(name = "类目")
    @ApiModelProperty("类目")
    private String item;

    /** 材料 */
    @Excel(name = "材料")
    @ApiModelProperty("材料")
    private String materials;

    /** 单价 */
    @Excel(name = "单价")
    @ApiModelProperty("单价")
    private Double price;

    /** 单位 */
    @Excel(name = "单位")
    @ApiModelProperty("单位")
    private String unit;

    /** 规格 */
    @Excel(name = "规格")
    @ApiModelProperty("规格")
    private String specification;

    /** 材料预估 */
    @Excel(name = "材料预估")
    @ApiModelProperty("材料预估")
    private Double materialPrediction;

    /** 材料价格 */
    @Excel(name = "材料价格")
    @ApiModelProperty("材料价格")
    private Double materialPrice;

    /** 人工预估 */
    @Excel(name = "人工预估")
    @ApiModelProperty("人工预估")
    private Double manualPrediction;

    /** 人工价格 */
    @Excel(name = "人工价格")
    @ApiModelProperty("人工价格")
    private Double manualPrice;

    /** 是否选中（0、否 1、是） */
    @Excel(name = "是否选中", readConverterExp = "0=、否,1=、是")
    @ApiModelProperty("是否选中0、否，1、是")
    private String isSelect;

    /** 报价id */
    @Excel(name = "报价id")
    @ApiModelProperty("报价id")
    private Long offerId;

    @ApiModelProperty("是否主材")
    private String isMain;

    public String getIsMain() {
        return isMain;
    }

    public void setIsMain(String isMain) {
        this.isMain = isMain;
    }

    public Long getOfferId() {
        return offerId;
    }

    public void setOfferId(Long offerId) {
        this.offerId = offerId;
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
    public void setItem(String item)
    {
        this.item = item;
    }

    public String getItem()
    {
        return item;
    }
    public void setMaterials(String materials)
    {
        this.materials = materials;
    }

    public String getMaterials()
    {
        return materials;
    }
    public void setPrice(Double price)
    {
        this.price = price;
    }

    public Double getPrice()
    {
        return price;
    }
    public void setUnit(String unit)
    {
        this.unit = unit;
    }

    public String getUnit()
    {
        return unit;
    }
    public void setSpecification(String specification)
    {
        this.specification = specification;
    }

    public String getSpecification()
    {
        return specification;
    }
    public void setMaterialPrediction(Double materialPrediction)
    {
        this.materialPrediction = materialPrediction;
    }

    public Double getMaterialPrediction()
    {
        return materialPrediction;
    }
    public void setMaterialPrice(Double materialPrice)
    {
        this.materialPrice = materialPrice;
    }

    public Double getMaterialPrice()
    {
        return materialPrice;
    }
    public void setManualPrediction(Double manualPrediction)
    {
        this.manualPrediction = manualPrediction;
    }

    public Double getManualPrediction()
    {
        return manualPrediction;
    }
    public void setManualPrice(Double manualPrice)
    {
        this.manualPrice = manualPrice;
    }

    public Double getManualPrice()
    {
        return manualPrice;
    }
    public void setIsSelect(String isSelect)
    {
        this.isSelect = isSelect;
    }

    public String getIsSelect()
    {
        return isSelect;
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
            .append("item", getItem())
            .append("materials", getMaterials())
            .append("price", getPrice())
            .append("unit", getUnit())
            .append("specification", getSpecification())
            .append("materialPrediction", getMaterialPrediction())
            .append("materialPrice", getMaterialPrice())
            .append("manualPrediction", getManualPrediction())
            .append("manualPrice", getManualPrice())
            .append("isSelect", getIsSelect())
            .toString();
    }
}
