package com.soft863.wx.domain.vo;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import com.soft863.wx.domain.WxMaterialAlterAudit;
import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * 项目管理_材料变更申请对象 wx_material_alter_apply
 *
 * @author soft863
 * @date 2025-04-03
 */
@ApiModel(description = "材料变更详情")
public class WxMaterialAlterApplyVO extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 用户ID */
    private Long id;

    @ApiModelProperty("1、增材，2、减材")
    private String type;

    /** 类目 */
    @Excel(name = "类目")
    @ApiModelProperty("类目")
    private String item;

    @ApiModelProperty("状态")
    private String status;

    @ApiModelProperty("材料申报集合")
    List<WxMaterialAlterRecord> materialList;

    @ApiModelProperty("材料申报审批集合")
    List<WxMaterialAlterAudit> auditList;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
    }

    public List<WxMaterialAlterRecord> getMaterialList() {
        return materialList;
    }

    public void setMaterialList(List<WxMaterialAlterRecord> materialList) {
        this.materialList = materialList;
    }

    public List<WxMaterialAlterAudit> getAuditList() {
        return auditList;
    }

    public void setAuditList(List<WxMaterialAlterAudit> auditList) {
        this.auditList = auditList;
    }
}
