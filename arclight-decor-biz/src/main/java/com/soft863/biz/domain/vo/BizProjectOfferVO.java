package com.soft863.biz.domain.vo;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;


/**
 * 项目管理对象 biz_project_info
 *
 * @author soft863
 * @date 2025-03-28
 */
@Api(tags = "项目管理材料报价实体")
public class BizProjectOfferVO
{
    @ApiModelProperty("主材总价")
    private Double mainQuantity;
    @ApiModelProperty("辅材总价")
    private Double auxiliaryQuantity;
    @ApiModelProperty("人工总价")
    private Double labourQuantity;
    @ApiModelProperty("案例数量")
    private int caseNum;
    @ApiModelProperty("被收藏次数")
    private int collectNum;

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

    public int getCaseNum() {
        return caseNum;
    }

    public void setCaseNum(int caseNum) {
        this.caseNum = caseNum;
    }

    public int getCollectNum() {
        return collectNum;
    }

    public void setCollectNum(int collectNum) {
        this.collectNum = collectNum;
    }
}
