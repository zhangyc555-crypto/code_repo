package com.soft863.wx.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 工作相册对象 wx_work_album
 *
 * @author soft863
 * @date 2025-04-08
 */
@ApiModel(description = "wx小程序_我的（服务人员）")
public class WxServiceMineVO
{
    @ApiModelProperty("被收藏数量")
    private int collectionNum;
    @ApiModelProperty("消息提醒")
    private int messageNum;
    @ApiModelProperty("设计师案例")
    private int caseNum;
    @ApiModelProperty("管家案例")
    private int majordomoCaseNum;

    public int getCollectionNum() {
        return collectionNum;
    }

    public void setCollectionNum(int collectionNum) {
        this.collectionNum = collectionNum;
    }

    public int getMajordomoCaseNum() {
        return majordomoCaseNum;
    }

    public void setMajordomoCaseNum(int majordomoCaseNum) {
        this.majordomoCaseNum = majordomoCaseNum;
    }

    public int getMessageNum() {
        return messageNum;
    }

    public void setMessageNum(int messageNum) {
        this.messageNum = messageNum;
    }

    public int getCaseNum() {
        return caseNum;
    }

    public void setCaseNum(int caseNum) {
        this.caseNum = caseNum;
    }
}
