package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.project.BizProjectEffect;
import com.soft863.biz.domain.project.BizProjectSchedule;
import com.soft863.biz.domain.response.BizProjectOfferTotalVO;
import com.soft863.common.annotation.Excel;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 管家案例对象 biz_majordomo_case
 *
 * @author soft863
 * @date 2025-04-17
 */
@Data
@ApiModel(description = "管家案例")
public class BizMajordomoCase extends BaseEntity {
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
    @Excel(name = "案例编号")
    @ApiModelProperty("案例编号")
    private String caseNo;
    /**
     * 案例名称
     */
    @Excel(name = "案例名称")
    @ApiModelProperty("案例名称")
    private String caseName;
    /**
     * 浏览量
     */
    @Excel(name = "浏览量")
    @ApiModelProperty("浏览量")
    private Long views;

    /**
     * 分享量
     */
    @Excel(name = "分享量")
    @ApiModelProperty("分享量")
    private Long shareCount;

    /**
     * 项目编号
     */
    @Excel(name = "项目编号")
    @ApiModelProperty("项目编号")
    private String projectCode;

    /**
     * 管家user_id
     */
    @Excel(name = "管家user_id")
    @ApiModelProperty("管家user_id")
    private Long majordomoUserId;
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

    @ApiModelProperty("团队id")
    private Long teamId;

    @ApiModelProperty("团队名称")
    private String teamName;

    @ApiModelProperty("管家姓名")
    private String nickName;

    @ApiModelProperty("管家从业年限")
    private Integer workingYear;

    @ApiModelProperty("管家头像")
    private String majorAvatar;

    @ApiModelProperty("当前施工阶段")
    private String stage;

    @ApiModelProperty("费用")
    private Double expense;

    @ApiModelProperty("项目进度")
    private Double scheduleValue;

    @ApiModelProperty("效果图")
    private String url;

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

    @ApiModelProperty("项目id")
    private Long projectId;
}
