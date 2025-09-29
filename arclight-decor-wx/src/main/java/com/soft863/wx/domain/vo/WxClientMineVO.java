package com.soft863.wx.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 * 工作相册对象 wx_work_album
 *
 * @author soft863
 * @date 2025-04-08
 */
@ApiModel(description = "wx小程序_我的（客户）")
public class WxClientMineVO
{
    @ApiModelProperty("预约量房")
    private int reservedRoomNum;
    @ApiModelProperty("项目跟进")
    private int projectNum;
    @ApiModelProperty("我的订单")
    private int orderNum;
    @ApiModelProperty("我的收藏")
    private int collectNum;
    @ApiModelProperty("消息提醒")
    private int messageNum;
    @ApiModelProperty("购物车")
    private int shoppingCart;
    @ApiModelProperty("我的案例")
    private int caseNum;

    public int getReservedRoomNum() {
        return reservedRoomNum;
    }

    public void setReservedRoomNum(int reservedRoomNum) {
        this.reservedRoomNum = reservedRoomNum;
    }

    public int getProjectNum() {
        return projectNum;
    }

    public void setProjectNum(int projectNum) {
        this.projectNum = projectNum;
    }

    public int getOrderNum() {
        return orderNum;
    }

    public void setOrderNum(int orderNum) {
        this.orderNum = orderNum;
    }

    public int getCollectNum() {
        return collectNum;
    }

    public void setCollectNum(int collectNum) {
        this.collectNum = collectNum;
    }

    public int getMessageNum() {
        return messageNum;
    }

    public void setMessageNum(int messageNum) {
        this.messageNum = messageNum;
    }

    public int getShoppingCart() {
        return shoppingCart;
    }

    public void setShoppingCart(int shoppingCart) {
        this.shoppingCart = shoppingCart;
    }

    public int getCaseNum() {
        return caseNum;
    }

    public void setCaseNum(int caseNum) {
        this.caseNum = caseNum;
    }
}
