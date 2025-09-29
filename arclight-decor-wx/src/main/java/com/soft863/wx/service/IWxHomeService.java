package com.soft863.wx.service;

import com.soft863.wx.domain.WxHome;

import java.util.List;

/**
 * 微信小程序_首页Service接口
 * 
 * @author soft863
 * @date 2025-03-19
 */
public interface IWxHomeService 
{
    /**
     * 查询微信小程序_首页
     * 
     * @param id 微信小程序_首页主键
     * @return 微信小程序_首页
     */
    public WxHome selectWxHomeById(Long id);

    /**
     * 查询微信小程序_首页列表
     * 
     * @param wxHome 微信小程序_首页
     * @return 微信小程序_首页集合
     */
    public List<WxHome> selectWxHomeList(WxHome wxHome);

    /**
     * 新增微信小程序_首页
     * 
     * @param wxHome 微信小程序_首页
     * @return 结果
     */
    public int insertWxHome(WxHome wxHome);

    /**
     * 修改微信小程序_首页
     * 
     * @param wxHome 微信小程序_首页
     * @return 结果
     */
    public int updateWxHome(WxHome wxHome);

    /**
     * 批量删除微信小程序_首页
     * 
     * @param ids 需要删除的微信小程序_首页主键集合
     * @return 结果
     */
    public int deleteWxHomeByIds(Long[] ids);

    /**
     * 删除微信小程序_首页信息
     * 
     * @param id 微信小程序_首页主键
     * @return 结果
     */
    public int deleteWxHomeById(Long id);
}
