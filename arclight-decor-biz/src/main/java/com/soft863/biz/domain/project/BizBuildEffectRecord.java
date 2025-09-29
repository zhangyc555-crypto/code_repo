package com.soft863.biz.domain.project;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 平台_施工成果记录对象 biz_build_effect_record
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目施工成果实体")
public class BizBuildEffectRecord extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 类型 */
    @Excel(name = "类目")
    @ApiModelProperty("类目")
    private String item;

    /** 项目id */
    @Excel(name = "项目id")
    @ApiModelProperty("项目id")
    private Long projectId;

    /** 工人id */
    @Excel(name = "工人id")
    @ApiModelProperty("团队负责人id")
    private Long userId;

    @ApiModelProperty("团队负责人姓名")
    private String nickName;

    /** 施工内容 */
    @Excel(name = "施工内容")
    @ApiModelProperty("施工内容")
    private String content;

    /** 施工成果图 */
    @Excel(name = "施工成果图")
    private String url;

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    @ApiModelProperty("施工成果图集合")
    List<BizBuildEffectDetailRecord> detailRecordList;

    public List<BizBuildEffectDetailRecord> getDetailRecordList() {
        return detailRecordList;
    }

    public void setDetailRecordList(List<BizBuildEffectDetailRecord> detailRecordList) {
        this.detailRecordList = detailRecordList;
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

    public String getItem() {
        return item;
    }

    public void setItem(String item) {
        this.item = item;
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

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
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
            .append("projectId", getProjectId())
            .append("userId", getUserId())
            .toString();
    }
}
