package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import io.swagger.annotations.ApiOperation;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 平台_智能报价-类目信息对象 biz_offer_item_set
 *
 * @author soft863
 * @date 2025-03-22
 */
@Api(tags = "智能报价-类目信息")
public class BizOfferItemSet extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 房屋id */
    @Excel(name = "房屋id")
    @ApiModelProperty("关联的房屋id")
    private Long houseId;

    /** 类目 */
    @Excel(name = "类目")
    @ApiModelProperty("类目：水电工、泥工等")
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

    @ApiModelProperty("是否主材；0否，1是")
    private String isMain;

    public String getIsMain() {
        return isMain;
    }

    public void setIsMain(String isMain) {
        this.isMain = isMain;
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
    public void setHouseId(Long houseId)
    {
        this.houseId = houseId;
    }

    public Long getHouseId()
    {
        return houseId;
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

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("delFlag", getDelFlag())
            .append("houseId", getHouseId())
            .append("item", getItem())
            .append("materials", getMaterials())
            .append("price", getPrice())
            .append("unit", getUnit())
            .append("specification", getSpecification())
            .append("materialPrediction", getMaterialPrediction())
            .append("materialPrice", getMaterialPrice())
            .append("manualPrediction", getManualPrediction())
            .append("manualPrice", getManualPrice())
            .toString();
    }
}
