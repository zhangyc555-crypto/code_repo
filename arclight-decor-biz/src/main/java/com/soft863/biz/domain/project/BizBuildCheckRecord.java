package com.soft863.biz.domain.project;

import com.soft863.biz.domain.BizBuildCheckFile;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import com.soft863.common.core.domain.entity.WxMaterialAlterRecord;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 项目管理_验收记录对象 biz_build_check_record
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目验收记录实体")
public class BizBuildCheckRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 类型 */
    @Excel(name = "类型")
    @ApiModelProperty("类型")
    private String type;

    /** 项目id */
    @Excel(name = "项目id")
    @ApiModelProperty("项目id")
    private Long projectId;

    /** 工人id */
    @Excel(name = "工人id")
    @ApiModelProperty("工人id")
    private Long userId;

    @ApiModelProperty("申请人id")
    private String nickName;

    /** 验收状态 */
    @Excel(name = "验收状态")
    @ApiModelProperty("验收状态")
    private String status;

    @ApiModelProperty("材料申报集合")
    List<WxMaterialAlterRecord> materialList;

    @ApiModelProperty("验收审批集合")
    List<BizBuildCheckRecordDetail> detailList;

    @ApiModelProperty("附件集合")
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

    public List<WxMaterialAlterRecord> getMaterialList() {
        return materialList;
    }

    public void setMaterialList(List<WxMaterialAlterRecord> materialList) {
        this.materialList = materialList;
    }

    public List<BizBuildCheckRecordDetail> getDetailList() {
        return detailList;
    }

    public void setDetailList(List<BizBuildCheckRecordDetail> detailList) {
        this.detailList = detailList;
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
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
    }
    public void setProjectId(Long projectId)
    {
        this.projectId = projectId;
    }

    public Long getProjectId()
    {
        return projectId;
    }
    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }
    public void setStatus(String status)
    {
        this.status = status;
    }

    public String getStatus()
    {
        return status;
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
            .append("type", getType())
            .append("projectId", getProjectId())
            .append("userId", getUserId())
            .append("remark", getRemark())
            .append("status", getStatus())
            .toString();
    }
}
