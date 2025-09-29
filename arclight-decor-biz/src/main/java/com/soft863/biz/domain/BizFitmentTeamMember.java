package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 装修团队成员对象 biz_fitment_team_member
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@ApiModel(description = "装修团队成员")
@Data
public class BizFitmentTeamMember extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    private Long id;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    private String delFlag;

    /**
     * 成员id
     */
    @Excel(name = "成员id")
    @ApiModelProperty("成员id")
    private Long userId;

    /**
     * 团队id
     */
    @Excel(name = "团队id")
    @ApiModelProperty("团队id")
    private Long teamId;


    @ApiModelProperty("项目数量")
    private Long projectCount;


    @ApiModelProperty("头像")
    private String avatar;

    @ApiModelProperty("姓名")
    private String nickName;

    @ApiModelProperty("是否是团队负责人 0:否 1:是")
    private String leaderFlag;


}
