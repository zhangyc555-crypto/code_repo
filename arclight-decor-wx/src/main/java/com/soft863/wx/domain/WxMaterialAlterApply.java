package com.soft863.wx.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 项目管理_材料变更申请对象 wx_material_alter_apply
 *
 * @author soft863
 * @date 2025-04-03
 */
@ApiModel(description = "wx小程序_材料变更申请")
public class WxMaterialAlterApply extends BaseEntity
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

    /** 1、增材，2、减材 */
    @Excel(name = "1、增材，2、减材")
    @ApiModelProperty("类型（1、增材，2、减材）")
    private String type;

    /** 类目 */
    @Excel(name = "类目")
    @ApiModelProperty("类目")
    private String item;

    @ApiModelProperty("状态")
    private String status;

    @ApiModelProperty("审批详情")
    List<WxMaterialAlterAudit> auditList;

    @ApiModelProperty("材料申报集合")
    List<WxMaterialAlterRecord> materialList;

    public List<WxMaterialAlterAudit> getAuditList() {
        return auditList;
    }

    public void setAuditList(List<WxMaterialAlterAudit> auditList) {
        this.auditList = auditList;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<WxMaterialAlterRecord> getMaterialList() {
        return materialList;
    }

    public void setMaterialList(List<WxMaterialAlterRecord> materialList) {
        this.materialList = materialList;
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
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setItem(String item)
    {
        this.item = item;
    }

    public String getItem()
    {
        return item;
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
            .append("type", getType())
            .append("item", getItem())
            .append("remark", getRemark())
            .toString();
    }
}
