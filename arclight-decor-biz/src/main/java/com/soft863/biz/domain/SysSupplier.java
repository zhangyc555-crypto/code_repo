package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;
import java.util.List;

/**
 * 供应商对象 sys_supplier
 *
 * @author soft863
 * @date 2025-03-21
 */
@Api(tags = "供应商实体")
public class SysSupplier extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 联系电话 */
    @Excel(name = "联系电话")
    @ApiModelProperty("联系电话")
    private String contactPhone;

    /** 联系人 */
    @Excel(name = "联系人")
    @ApiModelProperty("联系人")
    private String contactPerson;

    /** 公司名称 */
    @Excel(name = "公司名称")
    @ApiModelProperty("公司名称")
    private String company;

    /** 公司地址 */
    @Excel(name = "公司地址")
    @ApiModelProperty("公司地址")
    private String companyAddress;

    /** 社会信用代码 */
    @Excel(name = "社会信用代码")
    @ApiModelProperty("社会信用代码")
    private String socialCreditCode;

    /** 营业执照 */
    @Excel(name = "营业执照")
    @ApiModelProperty("营业执照")
    private String businessLicense;

    /** 成立日期 */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty("成立日期")
    @Excel(name = "成立日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date buildDate;

    @ApiModelProperty("经营状态")
    @Excel(name = "经营状态")
    private String manageStatus;

    /** 资质审核 */
    @ApiModelProperty("资质审核")
    @Excel(name = "资质审核")
    private String auditStatus;

    /** 审核意见 */
    @ApiModelProperty("审核意见")
    @Excel(name = "审核意见")
    private String auditRemark;

    @ApiModelProperty("状态")
    @Excel(name = "状态")
    private String status;

    @ApiModelProperty("经营范围")
    @Excel(name = "经营范围")
    private String manageScope;

    @ApiModelProperty("品牌授权书")
    private String authorization;

    @ApiModelProperty("供应商资质审核")
    List<BizSupplierAudit> auditList;

    public List<BizSupplierAudit> getAuditList() {
        return auditList;
    }

    public void setAuditList(List<BizSupplierAudit> auditList) {
        this.auditList = auditList;
    }

    public String getAuthorization() {
        return authorization;
    }

    public void setAuthorization(String authorization) {
        this.authorization = authorization;
    }

    public String getManageScope() {
        return manageScope;
    }

    public void setManageScope(String manageScope) {
        this.manageScope = manageScope;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getManageStatus() {
        return manageStatus;
    }

    public void setManageStatus(String manageStatus) {
        this.manageStatus = manageStatus;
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
    public void setContactPhone(String contactPhone)
    {
        this.contactPhone = contactPhone;
    }

    public String getContactPhone()
    {
        return contactPhone;
    }
    public void setContactPerson(String contactPerson)
    {
        this.contactPerson = contactPerson;
    }

    public String getContactPerson()
    {
        return contactPerson;
    }
    public void setCompany(String company)
    {
        this.company = company;
    }

    public String getCompany()
    {
        return company;
    }
    public void setCompanyAddress(String companyAddress)
    {
        this.companyAddress = companyAddress;
    }

    public String getCompanyAddress()
    {
        return companyAddress;
    }
    public void setSocialCreditCode(String socialCreditCode)
    {
        this.socialCreditCode = socialCreditCode;
    }

    public String getSocialCreditCode()
    {
        return socialCreditCode;
    }
    public void setBusinessLicense(String businessLicense)
    {
        this.businessLicense = businessLicense;
    }

    public String getBusinessLicense()
    {
        return businessLicense;
    }
    public void setBuildDate(Date buildDate)
    {
        this.buildDate = buildDate;
    }

    public Date getBuildDate()
    {
        return buildDate;
    }
    public void setAuditStatus(String auditStatus)
    {
        this.auditStatus = auditStatus;
    }

    public String getAuditStatus()
    {
        return auditStatus;
    }
    public void setAuditRemark(String auditRemark)
    {
        this.auditRemark = auditRemark;
    }

    public String getAuditRemark()
    {
        return auditRemark;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this, ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("createTime", getCreateTime())
            .append("createBy", getCreateBy())
            .append("updateTime", getUpdateTime())
            .append("updateBy", getUpdateBy())
            .append("delFlag", getDelFlag())
            .append("contactPhone", getContactPhone())
            .append("contactPerson", getContactPerson())
            .append("company", getCompany())
            .append("companyAddress", getCompanyAddress())
            .append("socialCreditCode", getSocialCreditCode())
            .append("businessLicense", getBusinessLicense())
            .append("buildDate", getBuildDate())
            .append("auditStatus", getAuditStatus())
            .append("auditRemark", getAuditRemark())
            .toString();
    }
}
