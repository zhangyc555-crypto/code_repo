package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.project.BizProjectEffect;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.response.BizProjectOfferTotalVO;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 团队案例对象 biz_team_case
 *
 * @author soft863
 * @date 2025-04-17
 */
@Data
@ApiModel(description = "团队案例")
public class BizTeamCase extends BaseEntity {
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
     * 案例编号
     */
    @ApiModelProperty("案例编号")
    private String caseNo;
    /**
     * 案例名称
     */
    @ApiModelProperty("案例名称")
    private String caseName;
    /**
     * 浏览量
     */
    @ApiModelProperty("浏览量")
    private Long views;

    /**
     * 分享量
     */
    @ApiModelProperty("分享量")
    private Long shareCount;

    /**
     * 项目编号
     */
    @ApiModelProperty("项目编号")
    private String projectCode;
    private Long projectId;

    /**
     * 团队id
     */
    @ApiModelProperty("团队id")
    private Long teamId;

    /**
     * 团队负责人id
     */
    private Long leaderId;

    /**
     * 工人id
     */
    private Long workerId;

    /**
     * 户型
     */
    @ApiModelProperty("户型")
    private String houseType;

    /**
     * 客户id
     */
    @ApiModelProperty("客户id")
    private Long clientId;


    /**
     * 项目工期A
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty("工期开始时间")
    private Date startDate;

    /**
     * 项目工期B
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty("工期截止时间")
    private Date endDate;

    /**
     * 地址
     */
    @ApiModelProperty("地址")
    private String address;

    /**
     * 状态
     */
    @ApiModelProperty("状态")
    private String status;

    /**
     * 房屋面积
     */
    @ApiModelProperty("房屋面积")
    private Long houseArea;

    /**
     * 装修类型
     */
    @ApiModelProperty("装修类型")
    private String fitmentType;

    /**
     * 装修风格
     */
    @ApiModelProperty("装修风格")
    private String fitmentStyle;

    @ApiModelProperty("项目描述")
    private String remark;

    @ApiModelProperty("客户姓名")
    private String clientName;

    @ApiModelProperty("客户电话")
    private String phone;

    @ApiModelProperty("团队名称")
    private String teamName;

    @ApiModelProperty("团队logo")
    private String teamLogo;

    @ApiModelProperty("管家id")
    private Long userId;

    @ApiModelProperty("管家姓名")
    private String nickName;

    @ApiModelProperty("管家从业年限")
    private Integer workingYear;

    @ApiModelProperty("当前施工阶段")
    private String stage;

    @ApiModelProperty("费用")
    private Double expense;

    @ApiModelProperty("项目进度")
    private Double scheduleValue;

    @ApiModelProperty("项目数量")
    private Long projectCount;

    @ApiModelProperty("是否收藏团队 0:否 1:是")
    private String collectFlag= String.valueOf(Constants.NUM_ZERO);

    @ApiModelProperty("收藏数量")
    private Long collectCount;

    @ApiModelProperty("效果图集合")
    private List<BizProjectEffect> effectList;


    @ApiModelProperty("施工排期集合")
    private List<BizProjectSchedule> scheduleList;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty("排期开始时间")
    private Date scheduleStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @ApiModelProperty("排期截止时间")
    private Date scheduleEndDate;

    @ApiModelProperty("装修费用")
    private BizProjectOfferTotalVO offerTotalVO;

    @ApiModelProperty("效果图")
    private String url;
}
