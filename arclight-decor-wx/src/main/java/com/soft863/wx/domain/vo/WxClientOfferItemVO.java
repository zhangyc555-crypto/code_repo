package com.soft863.wx.domain.vo;

import com.soft863.common.annotation.Excel;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 小程序_客户获取报价记录对象 wx_client_offer_item
 *
 * @author soft863
 * @date 2025-03-25
 */
public class WxClientOfferItemVO
{
    /** 用户ID */
    private Long id;

    /** 主材合计 */
    @Excel(name = "主材合计")
    private Double mainQuantity;

    /** 辅材合计 */
    @Excel(name = "辅材合计")
    private Double auxiliaryQuantity;

    /** 人工合计 */
    @Excel(name = "人工合计")
    private Double labourQuantity;

    /** 总计 */
    @Excel(name = "总计")
    private Double totalQuantity;

    private String item;

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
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
            .append("mainQuantity", getMainQuantity())
            .append("auxiliaryQuantity", getAuxiliaryQuantity())
            .append("labourQuantity", getLabourQuantity())
            .append("totalQuantity", getTotalQuantity())
            .toString();
    }
}
