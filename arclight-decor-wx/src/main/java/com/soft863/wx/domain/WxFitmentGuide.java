package com.soft863.wx.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * 微信小程序_装修指南对象 wx_fitment_guide
 *
 * @author soft863
 * @date 2025-03-20
 */
@ApiModel(description = "wx_装修指南")
public class WxFitmentGuide extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    private String title;

    /** 文本域 */
    @Excel(name = "文本域")
    @ApiModelProperty("文本域")
    private String context;

    /** 阅读量 */
    @Excel(name = "阅读量")
    @ApiModelProperty("浏览量")
    private Long readQuantity;

    /** 分享量 */
    @Excel(name = "分享量")
    @ApiModelProperty("分享量")
    private Long shareQuantity;
    /** 类型 */
    @Excel(name = "类型")
    @ApiModelProperty("类型")
    private String type;

    @Excel(name = "状态")
    @ApiModelProperty("状态")
    private String status;

    @ApiModelProperty("附件")
    private String file;

    private Long userId;

    @ApiModelProperty("头像")
    private String avatar;

    public String getAvatar() {
        return avatar;
    }

    public void setAvatar(String avatar) {
        this.avatar = avatar;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getFile() {
        return file;
    }

    public void setFile(String file) {
        this.file = file;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getShareQuantity() {
        return shareQuantity;
    }

    public void setShareQuantity(Long shareQuantity) {
        this.shareQuantity = shareQuantity;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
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
    public void setContext(String context)
    {
        this.context = context;
    }

    public String getContext()
    {
        return context;
    }
    public void setReadQuantity(Long readQuantity)
    {
        this.readQuantity = readQuantity;
    }

    public Long getReadQuantity()
    {
        return readQuantity;
    }
    public void setType(String type)
    {
        this.type = type;
    }

    public String getType()
    {
        return type;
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
            .append("context", getContext())
            .append("readQuantity", getReadQuantity())
            .append("type", getType())
            .toString();
    }
}
