package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

/**
 * 设计师案例对象 biz_architect_case
 *
 * @author tianyakun
 * @date 2025-03-27
 */
@ApiModel(description = "设计师案例")
@Data
public class BizArchitectCase extends BaseEntity {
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
     * 户型
     */
    @Excel(name = "户型")
    @ApiModelProperty("户型")
    private String layout;

    @ApiModelProperty("户型名称")
    private String layoutName;

    /**
     * 面积
     */
    @Excel(name = "面积")
    @ApiModelProperty("面积")
    private BigDecimal area;

    /**
     * 装修风格
     */
    @Excel(name = "装修风格")
    @ApiModelProperty("装修风格")
    private String decorationStyle;

    /**
     * 主材费用
     */
    @Excel(name = "主材费用")
    @ApiModelProperty("主材费用")
    private BigDecimal mainMaterialCost;

    /**
     * 辅材费用
     */
    @Excel(name = "辅材费用")
    @ApiModelProperty("辅材费用")
    private BigDecimal auxiliaryMaterialCost;

    /**
     * 人工费用
     */
    @Excel(name = "人工费用")
    @ApiModelProperty("人工费用")
    private BigDecimal laborMaterialCost;

    /**
     * 状态 0:未提交 1:待审核 2:审核通过 3:审核不通过
     */
    @Excel(name = "状态 0:未提交 1:待审核 2:审核通过 3:审核不通过")
    @ApiModelProperty("状态 0:未提交 1:待审核 2:审核通过 3:审核不通过")
    private String status;
    private List<String> statusList;

    /**
     * 浏览量
     */
    @Excel(name = "浏览量")
    @ApiModelProperty("浏览量")
    private Integer views;

    /**
     * 分享量
     */
    @Excel(name = "分享量")
    @ApiModelProperty("分享量")
    private Integer shareCount;

    /**
     * 是否展示 0:否 1:是
     */
    @Excel(name = "是否展示 0:否 1:是")
    @ApiModelProperty("是否展示 0:否 1:是")
    private String showFlag;

    /**
     * 是否是平台案例 0:否 1:是
     */
    @Excel(name = "是否是平台案例 0:否 1:是")
    @ApiModelProperty("是否是平台案例 0:否 1:是")
    private String platformCaseFlag;

    /**
     * 审核意见
     */
    @Excel(name = "审核意见")
    @ApiModelProperty("审核意见")
    private String auditOpinion;

    /**
     * 装修前图片
     */
    @Excel(name = "装修前图片")
    @ApiModelProperty("装修前图片")
    private String beforeDecorImages;

    /**
     * 装修后图片
     */
    @Excel(name = "装修后图片")
    @ApiModelProperty("装修后图片")
    private String afterDecorImages;

    /**
     * 设计师userId
     */
    @Excel(name = "设计师userId")
    @ApiModelProperty("设计师userId")
    private Long architectUserId;

    /**
     * 设计师姓名
     */
    @ApiModelProperty("设计师姓名")
    private String architectName;

    @ApiModelProperty("设计师头像")
    private String architectAvatar;


    @ApiModelProperty("是否收藏设计师 0:否 1:是")
    private String collectFlag = String.valueOf(Constants.NUM_ZERO);

    @ApiModelProperty("审核人")
    private String auditBy;


    @Excel(name = "装修类型")
    @ApiModelProperty("装修类型")
    private String decorationType;


    @ApiModelProperty("项目数量")
    private Long projectCount;

    @ApiModelProperty("从业年限")
    private Long workingYear;


    @Excel(name = "是否是电梯房 1:电梯房 2:楼梯房")
    @ApiModelProperty("是否是电梯房 1:电梯房 2:楼梯房")
    private String elevatorFlag;

    /**
     * 卧室数量
     */
    @ApiModelProperty("卧室数量")
    private Integer bedroomsNumber;

    /**
     * 总费用
     */
    @ApiModelProperty("总费用")
    private BigDecimal totalCost;

}
