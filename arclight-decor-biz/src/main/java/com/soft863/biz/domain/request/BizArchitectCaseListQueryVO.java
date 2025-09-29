package com.soft863.biz.domain.request;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 设计师案例对象 biz_architect_case
 *
 * @author tianyakun
 * @date 2025-03-27
 */
@ApiModel(description = "案例列表请求参数")
@Data
public class BizArchitectCaseListQueryVO {
    private static final long serialVersionUID = 1L;


    @ApiModelProperty("卧室数量")
    private String bedroomsNumberType;

    /**
     * 卧室数量
     */
    private Integer bedroomsNumber;


    /**
     * 卧室数量最小值
     */
    private Integer bedroomsNumberMin;

    /**
     * 面积
     */
    @ApiModelProperty("面积范围")
    private String areaRange;

    /**
     * 面积最小值
     */
    private BigDecimal areaMin;
    /**
     * 面积最大值
     */
    private BigDecimal areaMax;

    /**
     * 装修风格
     */
    @ApiModelProperty("装修风格")
    private String decorationStyle;

    @ApiModelProperty("总费用最小值")
    private BigDecimal totalCostMin;

    @ApiModelProperty("总费用最大值")
    private BigDecimal totalCostMax;

    @ApiModelProperty("装修类型")
    private String decorationType;


    @ApiModelProperty("是否是电梯房 1:电梯房 2:楼梯房")
    private String elevatorFlag;

}
