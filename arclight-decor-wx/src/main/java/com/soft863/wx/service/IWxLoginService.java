package com.soft863.wx.service;

public interface IWxLoginService
{
    /**
     * 微信登录
     * @param  type 0:服务人员登录、1：客户登录
     * @return
     */
    public String wxLogin(String openId,String type);
}
