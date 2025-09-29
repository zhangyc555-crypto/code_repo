package com.soft863.biz.domain.vo;

import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

/**
 *
 * @author soft863
 * @date 2025-04-25
 */
@ApiModel(description = "用户行为统计_用户活跃量")
public class BizClientActiveVO extends BaseEntity
{
    @ApiModelProperty("今日活跃用户数量")
    private int todayActiveNum;
    @ApiModelProperty("本月活跃用户数量")
    private int monthActiveNum;
    @ApiModelProperty("用户注册数量")
    private int registerNum;
    @ApiModelProperty("今日注册数量")
    private int todayRegisterNum;

    public int getTodayActiveNum() {
        return todayActiveNum;
    }

    public void setTodayActiveNum(int todayActiveNum) {
        this.todayActiveNum = todayActiveNum;
    }

    public int getMonthActiveNum() {
        return monthActiveNum;
    }

    public void setMonthActiveNum(int monthActiveNum) {
        this.monthActiveNum = monthActiveNum;
    }

    public int getRegisterNum() {
        return registerNum;
    }

    public void setRegisterNum(int registerNum) {
        this.registerNum = registerNum;
    }

    public int getTodayRegisterNum() {
        return todayRegisterNum;
    }

    public void setTodayRegisterNum(int todayRegisterNum) {
        this.todayRegisterNum = todayRegisterNum;
    }
}
