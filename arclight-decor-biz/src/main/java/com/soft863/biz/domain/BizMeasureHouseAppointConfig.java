package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalTime;

/**
 * 量房预约配置对象 biz_measure_house_appoint_config
 *
 * @author tianyakun
 * @date 2025-03-28
 */
@Data
@ApiModel(description = "量房预约配置")
public class BizMeasureHouseAppointConfig extends BaseEntity {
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
     * 开始时间
     */
    @JsonFormat(pattern = "HH:mm")
    @ApiModelProperty(value = "开始时间", example = "HH:mm")
    private LocalTime startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "HH:mm")
    @ApiModelProperty(value = "结束时间", example = "HH:mm")
    private LocalTime endTime;

    /**
     * 时间段类型 1:上午 2:下午
     */
    @Excel(name = "时间段类型 1:上午 2:下午")
    @ApiModelProperty("时间段类型 1:上午 2:下午")
    private String timePeriodType;

    /**
     * 状态 0:禁用 1:启用
     */
    @Excel(name = "状态 0:禁用 1:启用")
    @ApiModelProperty("状态 0:禁用 1:启用")
    private String status;

    @ApiModelProperty("是否能预约 0:否 1:是")
    private String canAppoint;


}
