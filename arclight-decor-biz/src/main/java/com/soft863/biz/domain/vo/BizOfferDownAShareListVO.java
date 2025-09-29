package com.soft863.biz.domain.vo;

import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 *
 * @author soft863
 * @date 2025-04-25
 */
@ApiModel(description = "用户行为统计_装修报价下载量和分享量")
public class BizOfferDownAShareListVO extends BaseEntity
{
    @ApiModelProperty("下载量")
    List<BizOfferDownAShareVO> downList;
    @ApiModelProperty("分享量")
    List<BizOfferDownAShareVO> shareList;

    public List<BizOfferDownAShareVO> getDownList() {
        return downList;
    }

    public void setDownList(List<BizOfferDownAShareVO> downList) {
        this.downList = downList;
    }

    public List<BizOfferDownAShareVO> getShareList() {
        return shareList;
    }

    public void setShareList(List<BizOfferDownAShareVO> shareList) {
        this.shareList = shareList;
    }
}
