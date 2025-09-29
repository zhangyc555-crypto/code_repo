package com.soft863.biz.domain.response;

import com.soft863.biz.domain.BizFitmentTeamMember;
import com.soft863.common.annotation.Excel;
import com.soft863.common.constant.Constants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 装修团队列表
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@Data
@ApiModel(description = "装修团队列表")
public class BizFitmentTeamVO {

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;


    /**
     * 团队名称
     */
    @Excel(name = "团队名称")
    @ApiModelProperty("团队名称")
    private String teamName;
    /**
     * 团队简介
     */
    @ApiModelProperty("团队简介")
    private String teamIntroduction;

    /**
     * 工头id
     */
    @ApiModelProperty("工头id")
    private Long leaderId;

    @ApiModelProperty("工长")
    private String leaderName;

    @ApiModelProperty("工长头像")
    private String leaderAvatar;

    /**
     * 工人数量
     */
    @Excel(name = "工人数量")
    @ApiModelProperty("工人数量")
    private Integer memberCount;

    @ApiModelProperty("施工验收合格率")
    private String constructionAcceptanceRate;

    @ApiModelProperty("客户好评率")
    private String customerPraiseRate;

    @ApiModelProperty("项目数量")
    private Long projectCount;

    /**
     * 收藏数量
     */
    @Excel(name = "收藏数量")
    @ApiModelProperty("收藏数量")
    private Long collectCount;

    /**
     * logo文件url
     */
    @ApiModelProperty("logo文件url")
    private String logo;

    /**
     * 状态 0正常 1停用
     */
    @Excel(name = "状态 0正常 1停用")
    @ApiModelProperty("状态 0正常 1停用")
    private String status;


    @ApiModelProperty("成员列表")
    private List<BizFitmentTeamMember> teamMemberList=new ArrayList<>();

    @ApiModelProperty("客户id")
    private Long clientId;

    @ApiModelProperty("是否被收藏")
    private String isCollect= String.valueOf(Constants.NUM_ZERO);

}
