package com.soft863.biz.domain.project;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 项目管理_施工评价记录对象 biz_build_evaluate_record
 *
 * @author soft863
 * @date 2025-03-31
 */
@Api(tags = "项目施工评价记录实体")
public class BizBuildEvaluateRecord extends BaseEntity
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

    /** 分数 */
    @Excel(name = "分数")
    @ApiModelProperty("分数")
    private Double score;

    /** 被评价人 */
    @Excel(name = "被评价人")
    @ApiModelProperty("被评价人")
    private Long userId;
    private String clientName;

    /** 评价人id */
    @Excel(name = "评价人id")
    @ApiModelProperty("评价人id")
    private Long clientId;
    private String nickName;

    @ApiModelProperty("客户头像")
    private String clientAvatar;

    List<BizBuildEvaluateFile> detailList;

    public String getClientAvatar() {
        return clientAvatar;
    }

    public void setClientAvatar(String clientAvatar) {
        this.clientAvatar = clientAvatar;
    }

    public String getClientName() {
        return clientName;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public List<BizBuildEvaluateFile> getDetailList() {
        return detailList;
    }

    public void setDetailList(List<BizBuildEvaluateFile> detailList) {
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

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public void setUserId(Long userId)
    {
        this.userId = userId;
    }

    public Long getUserId()
    {
        return userId;
    }
    public void setClientId(Long clientId)
    {
        this.clientId = clientId;
    }

    public Long getClientId()
    {
        return clientId;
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
            .append("clientId", getClientId())
            .toString();
    }
}
