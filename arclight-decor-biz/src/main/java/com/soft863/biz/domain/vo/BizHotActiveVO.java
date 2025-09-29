package com.soft863.biz.domain.vo;

import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author soft863
 * @date 2025-04-25
 */
@ApiModel(description = "用户行为统计_热门功能使用量")
public class BizHotActiveVO extends BaseEntity
{
    @ApiModelProperty("使用量")
    private int useNum;
    @ApiModelProperty("热门功能")
    private String functionalType;

    public int getUseNum() {
        return useNum;
    }

    public void setUseNum(int useNum) {
        this.useNum = useNum;
    }

    public String getFunctionalType() {
        return functionalType;
    }

    public void setFunctionalType(String functionalType) {
        this.functionalType = functionalType;
    }
}
