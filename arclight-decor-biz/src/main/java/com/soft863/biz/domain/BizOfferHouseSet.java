package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiModelProperty;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.List;

/**
 * 平台_智能报价-房屋信息对象 biz_offer_house_set
 *
 * @author soft863
 * @date 2025-03-22
 */
@Api(tags = "智能报价-房屋信息")
public class BizOfferHouseSet extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** id */
    private Long id;

    /** 删除标志 */
    private String delFlag;

    /** 房屋类型 */
    @Excel(name = "房屋类型")
    @ApiModelProperty("房屋类型")
    private String type;

    /** 平方数 */
    @Excel(name = "名称")
    @ApiModelProperty("设置名称")
    private String setName;

    private List<BizOfferItemSet> itemSetList;

    public List<BizOfferItemSet> getItemSetList() {
        return itemSetList;
    }

    public void setItemSetList(List<BizOfferItemSet> itemSetList) {
        this.itemSetList = itemSetList;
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

    public String getSetName() {
        return setName;
    }

    public void setSetName(String setName) {
        this.setName = setName;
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
            .append("setName", getSetName())
            .toString();
    }
}
