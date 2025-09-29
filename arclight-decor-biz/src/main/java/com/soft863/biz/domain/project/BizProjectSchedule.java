package com.soft863.biz.domain.project;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.BizSetBuildWorker;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 项目管理_施工排期对象 biz_project_schedule
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目施工排期")
public class BizProjectSchedule extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    /** 删除标志（0代表存在 2代表删除） */
    private String delFlag;

    /** 项目编号 */
    @ApiModelProperty("项目编号")
    private String projectCode;

    /** 类目 */
    @Excel(name = "项目")
    @ApiModelProperty("项目")
    private String item;

    /** 内容 */
    @Excel(name = "项目内容")
    @ApiModelProperty("项目内容")
    private String context;

    /** 客户电话 */
    @Excel(name = "客户账号")
    @ApiModelProperty("客户账号")
    private String clientPhone;

    /** 关联供应商 */
    @Excel(name = "供应商负责人")
    @ApiModelProperty("供应商负责人")
    private String supper;
    private Long supperId;

    /** 管家id */
    @Excel(name = "管家")
    @ApiModelProperty("管家")
    private String majordomo;
    private Long majordomoId;

    /** 工长 */
    @Excel(name = "团队负责人")
    @ApiModelProperty("团队负责人")
    private String overMan;
    private Long overmanId;

    /** 是否平台选材 */
    @Excel(name = "是否选材（平台）")
    @ApiModelProperty("是否选材（平台）")
    private String isPlatform;

    /** 商品编码 */
    @Excel(name = "商品编码\n" +
            "*是否选材为是时，方可填写")
    @ApiModelProperty("商品编码")
    private String orderCode;

    /** 开始日期 */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @Excel(name = "开始日期", width = 30, dateFormat = "yyyy-MM-dd")
    private String startStr;
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("开始日期")
    private Date startDate;

    /** 结束日期 */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @Excel(name = "结束日期", width = 30, dateFormat = "yyyy-MM-dd")
    private String endStr;
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("结束日期")
    private Date endDate;


    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("原工期开始日期")
    private Date oldStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("原工期结束日期")
    private Date oldEndDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("延期开始日期")
    private Date delayStartDate;

    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("延期结束日期")
    private Date delayEndDate;

    private String msg;

    private String clientName;

    private Long clientId;

    private String contactPhone;

    List<BizSetBuildWorker> workerList;

    public Date getDelayStartDate() {
        return delayStartDate;
    }

    public void setDelayStartDate(Date delayStartDate) {
        this.delayStartDate = delayStartDate;
    }

    public Date getDelayEndDate() {
        return delayEndDate;
    }

    public void setDelayEndDate(Date delayEndDate) {
        this.delayEndDate = delayEndDate;
    }

    public String getContactPhone() {
        return contactPhone;
    }

    public void setContactPhone(String contactPhone) {
        this.contactPhone = contactPhone;
    }

    public Date getOldStartDate() {
        return oldStartDate;
    }

    public void setOldStartDate(Date oldStartDate) {
        this.oldStartDate = oldStartDate;
    }

    public Date getOldEndDate() {
        return oldEndDate;
    }

    public void setOldEndDate(Date oldEndDate) {
        this.oldEndDate = oldEndDate;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public List<BizSetBuildWorker> getWorkerList() {
        return workerList;
    }

    public void setWorkerList(List<BizSetBuildWorker> workerList) {
        this.workerList = workerList;
    }

    public String getMajordomo() {
        return majordomo;
    }

    public void setMajordomo(String majordomo) {
        this.majordomo = majordomo;
    }

    public String getOverMan() {
        return overMan;
    }

    public void setOverMan(String overMan) {
        this.overMan = overMan;
    }

    public String getStartStr() {
        return startStr;
    }

    public void setStartStr(String startStr) {
        this.startStr = startStr;
    }

    public String getEndStr() {
        return endStr;
    }

    public void setEndStr(String endStr) {
        this.endStr = endStr;
    }

    public String getSupper() {
        return supper;
    }

    public void setSupper(String supper) {
        this.supper = supper;
    }

    public String getMsg() {
        return msg;
    }

    public void setMsg(String msg) {
        this.msg = msg;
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
    public void setItem(String item)
    {
        this.item = item;
    }

    public String getItem()
    {
        return item;
    }
    public void setContext(String context)
    {
        this.context = context;
    }

    public String getContext()
    {
        return context;
    }
    public void setClientPhone(String clientPhone)
    {
        this.clientPhone = clientPhone;
    }

    public String getClientPhone()
    {
        return clientPhone;
    }
    public void setSupperId(Long supperId)
    {
        this.supperId = supperId;
    }

    public Long getSupperId()
    {
        return supperId;
    }
    public void setMajordomoId(Long majordomoId)
    {
        this.majordomoId = majordomoId;
    }

    public Long getMajordomoId()
    {
        return majordomoId;
    }
    public void setOvermanId(Long overmanId)
    {
        this.overmanId = overmanId;
    }

    public Long getOvermanId()
    {
        return overmanId;
    }
    public void setIsPlatform(String isPlatform)
    {
        this.isPlatform = isPlatform;
    }

    public String getIsPlatform()
    {
        return isPlatform;
    }
    public void setOrderCode(String orderCode)
    {
        this.orderCode = orderCode;
    }

    public String getOrderCode()
    {
        return orderCode;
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
            .append("item", getItem())
            .append("context", getContext())
            .append("clientPhone", getClientPhone())
            .append("supperId", getSupperId())
            .append("majordomoId", getMajordomoId())
            .append("overmanId", getOvermanId())
            .append("isPlatform", getIsPlatform())
            .append("orderCode", getOrderCode())
            .append("startDate", getStartDate())
            .append("endDate", getEndDate())
            .toString();
    }
}
