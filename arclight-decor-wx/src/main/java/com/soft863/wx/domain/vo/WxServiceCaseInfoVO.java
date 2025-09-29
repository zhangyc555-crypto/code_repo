package com.soft863.wx.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;


/**
 * 服务人员、团队详情
 *
 * @author soft863
 * @date 2025-04-08
 */
@ApiModel(description = "wx小程序_服务人员/团队案例详情")
public class WxServiceCaseInfoVO
{
    @ApiModelProperty("案例/项目id")
    private Long projectId;
    @ApiModelProperty("名称")
    private String name;
    @ApiModelProperty("房屋面积")
    private Double houseArea;
    @ApiModelProperty("装修风格")
    private String fitmentStyle;
    @ApiModelProperty("户型")
    private String houseType;
    @ApiModelProperty("总价")
    private Double expense;
    @ApiModelProperty("效果图")
    private String url;

    public Long getProjectId() {
        return projectId;
    }

    public void setProjectId(Long projectId) {
        this.projectId = projectId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Double getHouseArea() {
        return houseArea;
    }

    public void setHouseArea(Double houseArea) {
        this.houseArea = houseArea;
    }

    public String getFitmentStyle() {
        return fitmentStyle;
    }

    public void setFitmentStyle(String fitmentStyle) {
        this.fitmentStyle = fitmentStyle;
    }

    public String getHouseType() {
        return houseType;
    }

    public void setHouseType(String houseType) {
        this.houseType = houseType;
    }

    public Double getExpense() {
        return expense;
    }

    public void setExpense(Double expense) {
        this.expense = expense;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }
}
