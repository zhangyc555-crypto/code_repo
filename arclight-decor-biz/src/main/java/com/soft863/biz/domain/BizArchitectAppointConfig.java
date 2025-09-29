package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.time.LocalDate;

/**
 * 设计师量房预约配置对象 biz_architect_appoint_config
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@Data
@ApiModel(description = "设计师量房预约配置")
public class BizArchitectAppointConfig extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 状态 0:关闭 1:开启
     */
    @Excel(name = "状态 0:关闭 1:开启")
    @ApiModelProperty("状态 0:关闭 1:开启")
    private String status;

    /**
     * 设计师userId
     */
    @Excel(name = "设计师userId")
    @ApiModelProperty("设计师userId")
    private Long architectUserId;

    /**
     * 预约日期
     */
    @JsonFormat(pattern = "yyyy年MM月dd日")
    @Excel(name = "预约日期", width = 30, dateFormat = "yyyy年MM月dd日")
    @ApiModelProperty("预约日期")
    private LocalDate appointDate;

    private LocalDate appointDateStart;

    private LocalDate appointDateEnd;


    @ApiModelProperty(value = "预约月份",example = "2025-03")
    private String appointMonth;



}
