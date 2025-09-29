package com.soft863.wx.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 小程序_客户获取报价记录对象 wx_client_offer_item
 *
 * @author soft863
 * @date 2025-03-25
 */
@ApiModel(description = "客户信息获取报价")
public class WxClientOfferItem extends BaseEntity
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

    /** 主材合计 */
    @Excel(name = "主材合计")
    @ApiModelProperty("主材合计")
    private Double mainQuantity;

    /** 辅材合计 */
    @Excel(name = "辅材合计")
    @ApiModelProperty("辅材合计")
    private Double auxiliaryQuantity;

    /** 人工合计 */
    @Excel(name = "人工合计")
    @ApiModelProperty("人工合计")
    private Double labourQuantity;

    /** 总计 */
    @Excel(name = "总计")
    @ApiModelProperty("总计")
    private Double totalQuantity;


    /** 报价id */
    @Excel(name = "报价id")
    @ApiModelProperty("报价id")
    private Long offerId;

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

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Double getMainQuantity() {
        return mainQuantity;
    }

    public void setMainQuantity(Double mainQuantity) {
        this.mainQuantity = mainQuantity;
    }

    public Double getAuxiliaryQuantity() {
        return auxiliaryQuantity;
    }

    public void setAuxiliaryQuantity(Double auxiliaryQuantity) {
        this.auxiliaryQuantity = auxiliaryQuantity;
    }

    public Double getLabourQuantity() {
        return labourQuantity;
    }

    public void setLabourQuantity(Double labourQuantity) {
        this.labourQuantity = labourQuantity;
    }

    public Double getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(Double totalQuantity) {
        this.totalQuantity = totalQuantity;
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
            .append("mainQuantity", getMainQuantity())
            .append("auxiliaryQuantity", getAuxiliaryQuantity())
            .append("labourQuantity", getLabourQuantity())
            .append("totalQuantity", getTotalQuantity())
            .toString();
    }
}
