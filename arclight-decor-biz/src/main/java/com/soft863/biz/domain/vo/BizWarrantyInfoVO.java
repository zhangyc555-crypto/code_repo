package com.soft863.biz.domain.vo;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.BizWarrantyInfo;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.Date;
import java.util.List;

/**
 * 项目管理_质保清单对象 biz_warranty_info
 *
 * @author soft863
 * @date 2025-04-16
 */
@ApiModel(description = "质保清单")
public class BizWarrantyInfoVO
{
    @ApiModelProperty("验收时间")
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    private Date checkDate;

    @ApiModelProperty("质保清单列表")
    private List<BizWarrantyInfo> infoList;

    public Date getCheckDate() {
        return checkDate;
    }

    public void setCheckDate(Date checkDate) {
        this.checkDate = checkDate;
    }

    public List<BizWarrantyInfo> getInfoList() {
        return infoList;
    }

    public void setInfoList(List<BizWarrantyInfo> infoList) {
        this.infoList = infoList;
    }
}
