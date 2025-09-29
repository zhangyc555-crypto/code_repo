package com.soft863.biz.domain.vo;

import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author soft863
 * @date 2025-04-25
 */
@ApiModel(description = "用户行为统计_装修报价使用量")
public class BizOfferActiveVO
{
    @ApiModelProperty("使用量")
    private Double useNum;
    @ApiModelProperty("时间")
    private String dateStr;

    public Double getUseNum() {
        return useNum;
    }

    public void setUseNum(Double useNum) {
        this.useNum = useNum;
    }

    public String getDateStr() {
        return dateStr;
    }

    public void setDateStr(String dateStr) {
        this.dateStr = dateStr;
    }
}
