package com.soft863.common.core.domain.entity;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 项目管理_材料变更记录对象 wx_material_alter_record
 *
 * @author soft863
 * @date 2025-04-03
 */
@ApiModel(description = "wx小程序_材料变更记录")
public class WxMaterialAlterRecord extends BaseEntity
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
    private Long price;

    /** 单位 */
    @Excel(name = "单位")
    @ApiModelProperty("单位")
    private String unit;

    /** 规格 */
    @Excel(name = "规格")
    @ApiModelProperty("规格")
    private String specification;

    /** 数量 */
    @Excel(name = "数量")
    @ApiModelProperty("数量")
    private Long num;

    /** 是否主材 */
    @Excel(name = "是否主材")
    @ApiModelProperty("是否主材")
    private String isMain;

    /** 关联供应商id */
    @Excel(name = "关联供应商id")
    @ApiModelProperty("管理的供应商")
    private Long supplierId;

    /** 申请id */
    @Excel(name = "申请id")
    @ApiModelProperty("申请id")
    private Long alterId;

    /** 1、增材，2、减材 */
    @Excel(name = "1、增材，2、减材")
    @ApiModelProperty("类型（1、增材，2、减材）")
    private String type;

    @ApiModelProperty("型号")
    private String model;

    @ApiModelProperty("品牌")
    private String brand;


    private List<String> isMainList;

    public List<String> getIsMainList() {
        return isMainList;
    }

    public void setIsMainList(List<String> isMainList) {
        this.isMainList = isMainList;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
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
    public void setPrice(Long price)
    {
        this.price = price;
    }

    public Long getPrice()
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
    public void setNum(Long num)
    {
        this.num = num;
    }

    public Long getNum()
    {
        return num;
    }
    public void setIsMain(String isMain)
    {
        this.isMain = isMain;
    }

    public String getIsMain()
    {
        return isMain;
    }
    public void setSupplierId(Long supplierId)
    {
        this.supplierId = supplierId;
    }

    public Long getSupplierId()
    {
        return supplierId;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }

    public Long getAlterId() {
        return alterId;
    }

    public void setAlterId(Long alterId) {
        this.alterId = alterId;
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
            .append("num", getNum())
            .append("isMain", getIsMain())
            .append("supplierId", getSupplierId())
            .append("type", getType())
            .toString();
    }
}
