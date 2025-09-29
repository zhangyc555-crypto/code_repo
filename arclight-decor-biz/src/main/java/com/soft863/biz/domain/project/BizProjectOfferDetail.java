package com.soft863.biz.domain.project;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 项目管理_详细报价对象 biz_project_offer_detail
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目详细报价实体")
public class BizProjectOfferDetail extends BaseEntity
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

    /** 是否主材 */
    @Excel(name = "属性")
    @ApiModelProperty("属性")
    private String isMain;

    private List<String> isMainList;

    /** 关联供应商名称 */
    @Excel(name = "供应商名称")
    @ApiModelProperty("供应商名称")
    private String supplierName;
    private Long supplierId;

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

    /** 材料预估 */
    @Excel(name = "材料预估")
    @ApiModelProperty("材料预估")
    private Long materialPrediction;

    /** 材料价格 */
    @Excel(name = "材料价格")
    @ApiModelProperty("材料价格")
    private Long materialPrice;

    /** 人工预估 */
    @Excel(name = "人工预估")
    @ApiModelProperty("人工预估")
    private Long manualPrediction;

    /** 人工价格 */
    @Excel(name = "人工价格")
    @ApiModelProperty("人工价格")
    private Long manualPrice;

    /** 项目编号 */
    @ApiModelProperty("项目编号")
    private String projectCode;

    @ApiModelProperty("品牌")
    private String brand;

    @ApiModelProperty("型号")
    private String model;

    private String msg;

    private String maFlag;

    public String getMaFlag() {
        return maFlag;
    }

    public void setMaFlag(String maFlag) {
        this.maFlag = maFlag;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public List<String> getIsMainList() {
        return isMainList;
    }

    public void setIsMainList(List<String> isMainList) {
        this.isMainList = isMainList;
    }

    public String getSupplierName() {
        return supplierName;
    }

    public void setSupplierName(String supplierName) {
        this.supplierName = supplierName;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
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
    public void setMaterialPrediction(Long materialPrediction)
    {
        this.materialPrediction = materialPrediction;
    }

    public Long getMaterialPrediction()
    {
        return materialPrediction;
    }
    public void setMaterialPrice(Long materialPrice)
    {
        this.materialPrice = materialPrice;
    }

    public Long getMaterialPrice()
    {
        return materialPrice;
    }
    public void setManualPrediction(Long manualPrediction)
    {
        this.manualPrediction = manualPrediction;
    }

    public Long getManualPrediction()
    {
        return manualPrediction;
    }
    public void setManualPrice(Long manualPrice)
    {
        this.manualPrice = manualPrice;
    }

    public Long getManualPrice()
    {
        return manualPrice;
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
    public void setProjectCode(String projectCode)
    {
        this.projectCode = projectCode;
    }

    public String getProjectCode()
    {
        return projectCode;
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
            .append("isMain", getIsMain())
            .append("supplierId", getSupplierId())
            .append("projectCode", getProjectCode())
            .toString();
    }
}
