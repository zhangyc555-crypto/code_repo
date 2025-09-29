package com.soft863.biz.domain.vo;

import com.soft863.biz.domain.BizFitmentTeamMember;
import com.soft863.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * 装修团队对象 biz_fitment_team
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@ApiModel(description = "装修团队")
public class BizClientFitmentTeamVO {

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
     * 工头id
     */
    @ApiModelProperty("工头id")
    private Long leaderId;

    @ApiModelProperty("工头姓名")
    private String nickName;

    /**
     * logo文件url
     */
    @ApiModelProperty("logo文件url")
    private String logo;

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

    public List<BizFitmentTeamMember> getTeamMemberList() {
        return teamMemberList;
    }

    public void setTeamMemberList(List<BizFitmentTeamMember> teamMemberList) {
        this.teamMemberList = teamMemberList;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public Long getLeaderId() {
        return leaderId;
    }

    public void setLeaderId(Long leaderId) {
        this.leaderId = leaderId;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getLogo() {
        return logo;
    }

    public void setLogo(String logo) {
        this.logo = logo;
    }

    public String getTeamIntroduction() {
        return teamIntroduction;
    }

    public void setTeamIntroduction(String teamIntroduction) {
        this.teamIntroduction = teamIntroduction;
    }

    public Integer getMemberCount() {
        return memberCount;
    }

    public void setMemberCount(Integer memberCount) {
        this.memberCount = memberCount;
    }
}
