package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 装修团队对象 biz_fitment_team
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@ApiModel(description = "装修团队")
@Data
public class BizFitmentTeam extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    private String delFlag;

    /**
     * 团队名称
     */
    @Excel(name = "团队名称")
    @ApiModelProperty("团队名称")
    private String teamName;

    /**
     * 工头id
     */
    @ApiModelProperty("工头id")
    private Long leaderId;

    /**
     * 收藏数量
     */
    @Excel(name = "收藏数量")
    @ApiModelProperty("收藏数量")
    private Integer collectCount;

    /**
     * logo文件url
     */
    @ApiModelProperty("logo文件url")
    private String logo;

    /**
     * 状态 0停用 1正常
     */
    @Excel(name = "状态 0停用 1正常")
    @ApiModelProperty("状态 0停用 1正常")
    private String status;

    /**
     * 团队简介
     */
    @ApiModelProperty("团队简介")
    private String teamIntroduction;

    /**
     * 工人数量
     */
    @Excel(name = "工人数量")
    @ApiModelProperty("工人数量")
    private Integer memberCount;

    @ApiModelProperty("成员列表")
    private List<BizFitmentTeamMember> teamMemberList;

    /**
     * 客户id
     */
    private Long clientId;

    /**
     * 工人user_id
     */
    private Long workerId;

}
