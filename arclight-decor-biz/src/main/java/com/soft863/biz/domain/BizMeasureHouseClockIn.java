package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 量房打卡对象 biz_measure_house_clock_in
 *
 * @author soft863
 * @date 2025-04-02
 */
@Data
@ApiModel(description = "量房打卡对")
public class BizMeasureHouseClockIn extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 量房预约id
     */
    @Excel(name = "量房预约id")
    @ApiModelProperty("量房预约id")
    private Long appointId;

    /**
     * 设计师userId
     */
    @Excel(name = "设计师userId")
    @ApiModelProperty("设计师userId")
    private Long architectUserId;

    /**
     * 打卡位置
     */
    @Excel(name = "打卡位置")
    @ApiModelProperty("打卡位置")
    private String location;

    /**
     * 图片url(多个用逗号分隔开)
     */
    @Excel(name = "图片url(多个用逗号分隔开)")
    @ApiModelProperty("图片url(多个用逗号分隔开)")
    private String imageUrl;


    /**
     * 位置(经纬度)
     */
    @ApiModelProperty("位置(经纬度)")
    private String address;


    @ApiModelProperty("设计师姓名")
    private String architectName;

}
