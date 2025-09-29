package com.soft863.wx.domain.vo;

import com.soft863.biz.domain.BizFitmentTeamMember;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * 服务人员、团队详情
 *
 * @author soft863
 * @date 2025-04-08
 */
@ApiModel(description = "wx小程序_服务人员、团队详情")
public class WxServiceInfoVO
{
    @ApiModelProperty("主键")
    private Long id;
    @ApiModelProperty("名称")
    private String name;
    @ApiModelProperty("头像")
    private String avatar;
    @ApiModelProperty("描述")
    private String description;
    @ApiModelProperty("评分、好评率")
    private Double score;
    @ApiModelProperty("从业年限")
    private int workingYear;
    @ApiModelProperty("案例个数")
    private int caseNum;
    @ApiModelProperty("擅长")
    private String beGood;
    @ApiModelProperty("服务数量")
    private int serviceNum;
    @ApiModelProperty("验收合格率")
    private Double passRate;
    @ApiModelProperty("被收藏数量")
    private int collectNum;
    @ApiModelProperty("是否收藏")
    private String isCollect;
    @ApiModelProperty("负责人名称")
    private String leaderName;
    @ApiModelProperty("负责人头像")
    private String leaderAvatar;
    @ApiModelProperty("收藏人列表")
    private List<String> userAvatarList;
    @ApiModelProperty("团队成员")
    private List<BizFitmentTeamMember> memberList;
    @ApiModelProperty("相关案例")
    private List<String> caseList;

    public String getLeaderName() {
        return leaderName;
    }

    public void setLeaderName(String leaderName) {
        this.leaderName = leaderName;
    }

    public String getLeaderAvatar() {
        return leaderAvatar;
    }

    public void setLeaderAvatar(String leaderAvatar) {
        this.leaderAvatar = leaderAvatar;
    }

    public List<String> getUserAvatarList() {
        return userAvatarList;
    }

    public void setUserAvatarList(List<String> userAvatarList) {
        this.userAvatarList = userAvatarList;
    }

    public List<String> getCaseList() {
        return caseList;
    }

    public void setCaseList(List<String> caseList) {
        this.caseList = caseList;
    }

    public String getIsCollect() {
        return isCollect;
    }

    public void setIsCollect(String isCollect) {
        this.isCollect = isCollect;
    }

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public int getWorkingYear() {
        return workingYear;
    }

    public void setWorkingYear(int workingYear) {
        this.workingYear = workingYear;
    }

    public int getCaseNum() {
        return caseNum;
    }

    public void setCaseNum(int caseNum) {
        this.caseNum = caseNum;
    }

    public String getBeGood() {
        return beGood;
    }

    public void setBeGood(String beGood) {
        this.beGood = beGood;
    }

    public int getServiceNum() {
        return serviceNum;
    }

    public void setServiceNum(int serviceNum) {
        this.serviceNum = serviceNum;
    }

    public Double getPassRate() {
        return passRate;
    }

    public void setPassRate(Double passRate) {
        this.passRate = passRate;
    }

    public int getCollectNum() {
        return collectNum;
    }

    public void setCollectNum(int collectNum) {
        this.collectNum = collectNum;
    }

    public List<BizFitmentTeamMember> getMemberList() {
        return memberList;
    }

    public void setMemberList(List<BizFitmentTeamMember> memberList) {
        this.memberList = memberList;
    }
}
