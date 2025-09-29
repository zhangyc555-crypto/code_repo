package com.soft863.biz.domain.project;

import com.soft863.biz.domain.BizBuildCheckFile;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 项目管理_验收记录详情对象 biz_build_check_record_detail
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目验收记录详情实体")
public class BizBuildCheckRecordDetail extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 验收申请id */
    @Excel(name = "验收申请id")
    @ApiModelProperty("验收申请id")
    private Long checkId;

    /** 审核人id */
    @Excel(name = "审核人id")
    @ApiModelProperty("审核人id")
    private Long userId;

    /** 验收状态 */
    @Excel(name = "验收状态")
    @ApiModelProperty("验收状态")
    private String auditStatus;

    @ApiModelProperty("类型（1、管家审批，2、客户审批）")
    private String type;

    @ApiModelProperty("审批人姓名")
    private String nickName;

    @ApiModelProperty("文件地址")
    List<BizBuildCheckFile> fileList;

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public List<BizBuildCheckFile> getFileList() {
        return fileList;
    }

    public void setFileList(List<BizBuildCheckFile> fileList) {
        this.fileList = fileList;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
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
    public void setCheckId(Long checkId)
    {
        this.checkId = checkId;
    }

    public Long getCheckId()
    {
        return checkId;
    }
    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }
    public void setAuditStatus(String auditStatus)
    {
        this.auditStatus = auditStatus;
    }

    public String getAuditStatus()
    {
        return auditStatus;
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
            .append("checkId", getCheckId())
            .append("userId", getUserId())
            .append("remark", getRemark())
            .append("auditStatus", getAuditStatus())
            .toString();
    }
}
