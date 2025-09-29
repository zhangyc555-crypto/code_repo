package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.ArrayList;
import java.util.List;

/**
 * 辅材分类对象 biz_auxiliary_material_classification
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@ApiModel(description= "辅材分类")
public class BizAuxiliaryMaterialClassification extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志（0代表存在 2代表删除）
     */
    private String delFlag;

    /**
     * 层级 默认1
     */
    @Excel(name = "层级 默认1")
    @ApiModelProperty("层级")
    private Integer level;

    /**
     * 父级id 默认-1
     */
    @Excel(name = "父级id 默认-1")
    @ApiModelProperty("父级id")
    private Long parentId;

    /**
     * 分类名称
     */
    @Excel(name = "分类名称")
    @ApiModelProperty("分类名称")
    private String classificationName;

    /**
     * 状态 0停用 1正常
     */
    @Excel(name = "状态 0停用 1正常")
    @ApiModelProperty("状态 0停用 1正常")
    private String status;

    @ApiModelProperty("子级列表")
    private List<BizAuxiliaryMaterialClassification> children=new ArrayList<>();

    public List<BizAuxiliaryMaterialClassification> getChildren() {
        return children;
    }

    public void setChildren(List<BizAuxiliaryMaterialClassification> children) {
        this.children = children;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getId() {
        return id;
    }

    public void setDelFlag(String delFlag) {
        this.delFlag = delFlag;
    }

    public String getDelFlag() {
        return delFlag;
    }

    public void setLevel(Integer level) {
        this.level = level;
    }

    public Integer getLevel() {
        return level;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setClassificationName(String classificationName) {
        this.classificationName = classificationName;
    }

    public String getClassificationName() {
        return classificationName;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getStatus() {
        return status;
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
                .append("level", getLevel())
                .append("parentId", getParentId())
                .append("classificationName", getClassificationName())
                .append("status", getStatus())
                .toString();
    }
}
