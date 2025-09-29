package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 量房费用对象 biz_measure_house_cost
 *
 * @author tianyakun
 * @date 2025-03-28
 */
@Data
@ApiModel(description = "量房费用")
public class BizMeasureHouseCost extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 量房费用
     */
    @Excel(name = "量房费用")
    @ApiModelProperty("量房费用")
    private BigDecimal measureCost;


}
