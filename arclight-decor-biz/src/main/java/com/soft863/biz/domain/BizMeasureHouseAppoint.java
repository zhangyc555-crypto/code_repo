package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Date;
import java.util.List;

/**
 * 量房预约对象 biz_measure_house_appoint
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@Data
@ApiModel(description = "量房预约")
public class BizMeasureHouseAppoint extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 开始时间
     */
    @JsonFormat(pattern = "HH:mm")
    @ApiModelProperty("开始时间")
    private LocalTime startTime;

    /**
     * 结束时间
     */
    @JsonFormat(pattern = "HH:mm")
    @ApiModelProperty("结束时间")
    private LocalTime endTime;

    /**
     * 时间段类型 1:上午 2:下午
     */
    @Excel(name = "时间段类型 1:上午 2:下午")
    @ApiModelProperty("时间段类型 1:上午 2:下午")
    private String timePeriodType;

    /**
     * 预约日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @Excel(name = "预约日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty("预约日期")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate appointDate;

    @ApiModelProperty("预约时间开始")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate appointDateStart;

    @ApiModelProperty("预约时间结束")
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private LocalDate appointDateEnd;

    /**
     * 量房预约编号
     */
    @Excel(name = "量房预约编号")
    @ApiModelProperty("量房预约编号")
    private String appointNo;

    /**
     * 量房预约配置id
     */
    @Excel(name = "量房预约配置id")
    @ApiModelProperty("量房预约配置id")
    private Long appointConfigId;

    /**
     * 户型
     */
    @Excel(name = "户型")
    @ApiModelProperty("户型")
    private String layout;

    /**
     * 面积
     */
    @Excel(name = "面积")
    @ApiModelProperty("面积")
    private BigDecimal area;

    /**
     * 户型名称
     */
    @Excel(name = "户型名称")
    @ApiModelProperty("户型名称")
    private String layoutName;

    /**
     * 地址
     */
    @Excel(name = "地址")
    @ApiModelProperty("地址")
    private String address;

    /**
     * 联系电话
     */
    @Excel(name = "联系电话")
    @ApiModelProperty("联系电话")
    private String contactPhone;

    /**
     * 联系人
     */
    @Excel(name = "联系人")
    @ApiModelProperty("联系人")
    private String contactPerson;

    /**
     * 性别
     */
    @Excel(name = "性别")
    @ApiModelProperty("性别")
    private String sex;

    /**
     * 状态 0:未量房 1:进行中 2:已量房 3:已取消
     */
    @Excel(name = "状态 0:未量房 1:进行中 2:已量房 3:已取消")
    @ApiModelProperty("状态 0:未量房 1:进行中 2:已量房 3:已取消")
    private String status;

    /**
     * 客户id
     */
    @Excel(name = "客户id")
    @ApiModelProperty("客户id")
    private Long clientId;

    /**
     * 设计师userId
     */
    @Excel(name = "设计师userId")
    @ApiModelProperty("设计师userId")
    private Long architectUserId;


    @ApiModelProperty("设计师姓名")
    private String architectNickName;

    /**
     * 量房费用
     */
    @Excel(name = "量房费用")
    @ApiModelProperty("量房费用")
    private BigDecimal measureCost;


    @ApiModelProperty("量房时间")
    @JsonFormat(pattern = "yyyy年MM月dd日 HH:mm",timezone = "GMT+8")
    private Date measureTime;

    /**
     * 描述
     */
    @Excel(name = "描述")
    @ApiModelProperty("描述")
    private String description;


    /**
     * 平面图
     */
    @Excel(name = "平面图")
    @ApiModelProperty("平面图")
    private String plan;

    /**
     * 户型图
     */
    @Excel(name = "户型图")
    @ApiModelProperty("户型图")
    private String floorPlan;

    /**
     * 施工图
     */
    @Excel(name = "施工图")
    @ApiModelProperty("施工图")
    private String workingDrawing;

    /**
     * 效果图
     */
    @Excel(name = "效果图")
    @ApiModelProperty("效果图")
    private String effectPicture;

    /**
     * 详细报价文件名称
     */
    @Excel(name = "详细报价文件名称")
    @ApiModelProperty("详细报价文件名称")
    private String detailOfferFileName;

    /**
     * 详细报价文件url
     */
    @Excel(name = "详细报价文件url")
    @ApiModelProperty("详细报价文件url")
    private String detailOfferFileUrl;


    @ApiModelProperty("设计师手机号")
    private String architectPhone;

    @ApiModelProperty("装修类型")
    private String fitmentType;

    @ApiModelProperty("装修风格")
    private String fitmentStyle;

    @ApiModelProperty("打卡记录")
    private List<BizMeasureHouseClockIn> clockInList;

    @ApiModelProperty("合同")
    private List<BizMeasureHouseContractFile> contractFileList;

    @ApiModelProperty("详细报价")
    private List<BizMeasureHouseOfferDetail> offerDetailList;
}
