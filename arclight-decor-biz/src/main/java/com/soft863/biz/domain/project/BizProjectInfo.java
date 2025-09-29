package com.soft863.biz.domain.project;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.BizContractFile;
import com.soft863.biz.domain.vo.BizProjectOfferVO;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 项目管理对象 biz_project_info
 *
 * @author soft863
 * @date 2025-03-28
 */
@Api(tags = "项目管理实体")
public class BizProjectInfo extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 项目编号 */
    @Excel(name = "项目编号")
    @ApiModelProperty("项目编号")
    private String projectCode;

    /** 项目名称 */
    @Excel(name = "项目名称")
    @ApiModelProperty("项目名称")
    private String projectName;

    /** 户型 */
    @Excel(name = "户型")
    @ApiModelProperty("户型")
    private String houseType;

    /** 客户id */
    @Excel(name = "客户id")
    @ApiModelProperty("客户id")
    private Long clientId;

    /** 管家 */
    @Excel(name = "管家")
    @ApiModelProperty("管家id")
    private Long userId;

    /** 施工团队 */
    @Excel(name = "施工团队")
    @ApiModelProperty("施工团队")
    private Long teamId;

    /** 项目工期A */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("工期开始时间")
    @Excel(name = "项目工期A", width = 30, dateFormat = "yyyy-MM-dd")
    private Date startDate;

    /** 项目工期B */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("工期截止时间")
    @Excel(name = "项目工期B", width = 30, dateFormat = "yyyy-MM-dd")
    private Date endDate;

    /** 地址 */
    @Excel(name = "地址")
    @ApiModelProperty("地址")
    private String address;

    /** 状态 */
    @Excel(name = "状态")
    @ApiModelProperty("状态")
    private String status;

    /** 房屋面积 */
    @Excel(name = "房屋面积")
    @ApiModelProperty("房屋面积")
    private Long houseArea;

    /** 装修类型 */
    @Excel(name = "装修类型")
    @ApiModelProperty("装修类型")
    private String fitmentType;

    /** 装修风格 */
    @Excel(name = "装修风格")
    @ApiModelProperty("装修风格")
    private String fitmentStyle;

    @ApiModelProperty("关联的合同")
    private String contractId;

    @ApiModelProperty("关联的详细报价")
    private String detailOfferId;

    @ApiModelProperty("详细报价文件地址")
    private String detailOfferFile;

    @ApiModelProperty("施工排期")
    private String buildScheduleFile;

    @ApiModelProperty("装修价格")
    private BizProjectOfferVO projectOfferVO;

    @ApiModelProperty("平面图集合")
    private List<BizProjectPlane> planeList;

    @ApiModelProperty("施工图集合")
    private List<BizProjectBuild> buildList;

    @ApiModelProperty("效果图集合")
    private List<BizProjectEffect> effectList;

    @ApiModelProperty("施工手册集合")
    private List<BizProjectBuildHandbook> handbookList;

    @ApiModelProperty("合同集合")
    private List<BizContractFile> contractList;

    @ApiModelProperty("装修材料集合")
    private List<BizProjectOfferDetail> offerDetailList;

    @ApiModelProperty("施工排期集合")
    private List<BizProjectSchedule> scheduleList;

    @ApiModelProperty("客户姓名")
    private String clientName;

    @ApiModelProperty("客户电话")
    private String phone;

    @ApiModelProperty("管家姓名")
    private String nickName;

    @ApiModelProperty("团队名称")
    private String teamName;

    @ApiModelProperty("当前施工阶段")
    private String stage;

    @ApiModelProperty("团队负责人")
    private String teamLeader;

    private String leaderId;

    private Integer workingYear;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("排期开始时间")
    private Date scheduleStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("排期截止时间")
    private Date scheduleEndDate;

    @ApiModelProperty("费用")
    private Double expense;

    @ApiModelProperty("项目进度")
    private Double scheduleValue;

    @ApiModelProperty("管家头像")
    private String majorAvatar;

    @ApiModelProperty("预约量房编号")
    private String appointNo;

    @ApiModelProperty("设计师userId")
    private Long architectUserId;

    @ApiModelProperty("设计师名称")
    private String architectUserName;

    @ApiModelProperty("设计师头像")
    private String architectAvatar;

    @ApiModelProperty("团队图标")
    private String teamLogo;

    @ApiModelProperty("效果图（首张）")
    private String url;

    private String type;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getTeamLogo() {
        return teamLogo;
    }

    public void setTeamLogo(String teamLogo) {
        this.teamLogo = teamLogo;
    }

    public BizProjectOfferVO getProjectOfferVO() {
        return projectOfferVO;
    }

    public void setProjectOfferVO(BizProjectOfferVO projectOfferVO) {
        this.projectOfferVO = projectOfferVO;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public String getArchitectAvatar() {
        return architectAvatar;
    }

    public void setArchitectAvatar(String architectAvatar) {
        this.architectAvatar = architectAvatar;
    }

    public String getArchitectUserName() {
        return architectUserName;
    }

    public void setArchitectUserName(String architectUserName) {
        this.architectUserName = architectUserName;
    }

    public Long getArchitectUserId() {
        return architectUserId;
    }

    public void setArchitectUserId(Long architectUserId) {
        this.architectUserId = architectUserId;
    }

    public String getAppointNo() {
        return appointNo;
    }

    public void setAppointNo(String appointNo) {
        this.appointNo = appointNo;
    }

    public String getMajorAvatar() {
        return majorAvatar;
    }

    public void setMajorAvatar(String majorAvatar) {
        this.majorAvatar = majorAvatar;
    }

    public Integer getWorkingYear() {
        return workingYear;
    }

    public void setWorkingYear(Integer workingYear) {
        this.workingYear = workingYear;
    }

    public Double getScheduleValue() {
        return scheduleValue;
    }

    public void setScheduleValue(Double scheduleValue) {
        this.scheduleValue = scheduleValue;
    }

    public Double getExpense() {
        return expense;
    }

    public void setExpense(Double expense) {
        this.expense = expense;
    }

    public Date getScheduleStartDate() {
        return scheduleStartDate;
    }

    public void setScheduleStartDate(Date scheduleStartDate) {
        this.scheduleStartDate = scheduleStartDate;
    }

    public Date getScheduleEndDate() {
        return scheduleEndDate;
    }

    public void setScheduleEndDate(Date scheduleEndDate) {
        this.scheduleEndDate = scheduleEndDate;
    }

    public String getLeaderId() {
        return leaderId;
    }

    public void setLeaderId(String leaderId) {
        this.leaderId = leaderId;
    }

    public String getTeamLeader() {
        return teamLeader;
    }

    public void setTeamLeader(String teamLeader) {
        this.teamLeader = teamLeader;
    }

    public String getStage() {
        return stage;
    }

    public void setStage(String stage) {
        this.stage = stage;
    }

    public List<BizProjectOfferDetail> getOfferDetailList() {
        return offerDetailList;
    }

    public void setOfferDetailList(List<BizProjectOfferDetail> offerDetailList) {
        this.offerDetailList = offerDetailList;
    }

    public List<BizProjectSchedule> getScheduleList() {
        return scheduleList;
    }

    public void setScheduleList(List<BizProjectSchedule> scheduleList) {
        this.scheduleList = scheduleList;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public String getTeamName() {
        return teamName;
    }

    public void setTeamName(String teamName) {
        this.teamName = teamName;
    }

    public List<BizContractFile> getContractList() {
        return contractList;
    }

    public void setContractList(List<BizContractFile> contractList) {
        this.contractList = contractList;
    }

    public List<BizProjectBuildHandbook> getHandbookList() {
        return handbookList;
    }

    public void setHandbookList(List<BizProjectBuildHandbook> handbookList) {
        this.handbookList = handbookList;
    }

    public String getDetailOfferId() {
        return detailOfferId;
    }

    public void setDetailOfferId(String detailOfferId) {
        this.detailOfferId = detailOfferId;
    }

    public String getDetailOfferFile() {
        return detailOfferFile;
    }

    public void setDetailOfferFile(String detailOfferFile) {
        this.detailOfferFile = detailOfferFile;
    }

    public String getBuildScheduleFile() {
        return buildScheduleFile;
    }

    public void setBuildScheduleFile(String buildScheduleFile) {
        this.buildScheduleFile = buildScheduleFile;
    }

    public String getContractId() {
        return contractId;
    }

    public void setContractId(String contractId) {
        this.contractId = contractId;
    }

    public List<BizProjectBuild> getBuildList() {
        return buildList;
    }

    public void setBuildList(List<BizProjectBuild> buildList) {
        this.buildList = buildList;
    }

    private String ids;

    private String includeStatus;

    public String getIncludeStatus() {
        return includeStatus;
    }

    public void setIncludeStatus(String includeStatus) {
        this.includeStatus = includeStatus;
    }

    public String getIds() {
        return ids;
    }

    public void setIds(String ids) {
        this.ids = ids;
    }

    public List<BizProjectPlane> getPlaneList() {
        return planeList;
    }

    public void setPlaneList(List<BizProjectPlane> planeList) {
        this.planeList = planeList;
    }

    public List<BizProjectEffect> getEffectList() {
        return effectList;
    }

    public void setEffectList(List<BizProjectEffect> effectList) {
        this.effectList = effectList;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId()
    {
        return id;
    }
    public void setDelFlag(String delFlag)
    {
        this.delFlag = delFlag;
    }

    public String getDelFlag()
    {
        return delFlag;
    }
    public void setProjectCode(String projectCode)
    {
        this.projectCode = projectCode;
    }

    public String getProjectCode()
    {
        return projectCode;
    }
    public void setProjectName(String projectName)
    {
        this.projectName = projectName;
    }

    public String getProjectName()
    {
        return projectName;
    }
    public void setHouseType(String houseType)
    {
        this.houseType = houseType;
    }

    public String getHouseType()
    {
        return houseType;
    }
    public void setClientId(Long clientId)
    {
        this.clientId = clientId;
    }

    public Long getClientId()
    {
        return clientId;
    }
    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }
    public void setTeamId(Long teamId)
    {
        this.teamId = teamId;
    }

    public Long getTeamId()
    {
        return teamId;
    }
    public void setStartDate(Date startDate)
    {
        this.startDate = startDate;
    }

    public Date getStartDate()
    {
        return startDate;
    }
    public void setEndDate(Date endDate)
    {
        this.endDate = endDate;
    }

    public Date getEndDate()
    {
        return endDate;
    }
    public void setAddress(String address)
    {
        this.address = address;
    }

    public String getAddress()
    {
        return address;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
    }
    public void setHouseArea(Long houseArea)
    {
        this.houseArea = houseArea;
    }

    public Long getHouseArea()
    {
        return houseArea;
    }
    public void setFitmentType(String fitmentType)
    {
        this.fitmentType = fitmentType;
    }

    public String getFitmentType()
    {
        return fitmentType;
    }
    public void setFitmentStyle(String fitmentStyle)
    {
        this.fitmentStyle = fitmentStyle;
    }

    public String getFitmentStyle()
    {
        return fitmentStyle;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("delFlag", getDelFlag())
            .append("createBy", getCreateBy())
            .append("createTime", getCreateTime())
            .append("updateBy", getUpdateBy())
            .append("updateTime", getUpdateTime())
            .append("projectCode", getProjectCode())
            .append("projectName", getProjectName())
            .append("houseType", getHouseType())
            .append("clientId", getClientId())
            .append("userId", getUserId())
            .append("teamId", getTeamId())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .append("address", getAddress())
            .append("status", getStatus())
            .append("houseArea", getHouseArea())
            .append("fitmentType", getFitmentType())
            .append("fitmentStyle", getFitmentStyle())
            .append("remark", getRemark())
            .toString();
    }
}
