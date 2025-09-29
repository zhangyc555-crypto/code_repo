package com.soft863.wx.domain.vo;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * 工作相册对象 wx_work_album
 *
 * @author soft863
 * @date 2025-04-08
 */
@ApiModel(description = "wx小程序_工作相册")
public class WxWorkAlbumVO
{
    @ApiModelProperty("用户id")
    private Long userId;
    @ApiModelProperty("用户姓名")
    private String nickName;
    @ApiModelProperty("评价")
    private Double score;
    @ApiModelProperty("从业年限")
    private Long workingYear;
    @ApiModelProperty("头像")
    private String avatar;
    @ApiModelProperty("服务数量")
    private int serviceNum;

    /** 文件 */
    @ApiModelProperty("文件地址")
    private List<String> urlList;

    public String getAvatar() {
        return avatar;
    }

    public int getServiceNum() {
        return serviceNum;
    }

    public void setServiceNum(int serviceNum) {
        this.serviceNum = serviceNum;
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

    public String getNickName() {
        return nickName;
    }

    public void setNickName(String nickName) {
        this.nickName = nickName;
    }

    public Double getScore() {
        return score;
    }

    public void setScore(Double score) {
        this.score = score;
    }

    public Long getWorkingYear() {
        return workingYear;
    }

    public void setWorkingYear(Long workingYear) {
        this.workingYear = workingYear;
    }

    public List<String> getUrlList() {
        return urlList;
    }

    public void setUrlList(List<String> urlList) {
        this.urlList = urlList;
    }
}
