package com.soft863.wx.service;

import com.soft863.wx.domain.WxFitmentGuide;

import java.util.List;

/**
 * 微信小程序_装修指南Service接口
 * 
 * @author soft863
 * @date 2025-03-20
 */
public interface IWxFitmentGuideService 
{
    /**
     * 查询微信小程序_装修指南
     * 
     * @param id 微信小程序_装修指南主键
     * @return 微信小程序_装修指南
     */
    public WxFitmentGuide selectWxFitmentGuideById(Long id);

    /**
     * 查询微信小程序_装修指南列表
     * 
     * @param wxFitmentGuide 微信小程序_装修指南
     * @return 微信小程序_装修指南集合
     */
    public List<WxFitmentGuide> selectWxFitmentGuideList(WxFitmentGuide wxFitmentGuide);

    /**
     * 新增微信小程序_装修指南
     * 
     * @param wxFitmentGuide 微信小程序_装修指南
     * @return 结果
     */
    public int insertWxFitmentGuide(WxFitmentGuide wxFitmentGuide);

    /**
     * 修改微信小程序_装修指南
     * 
     * @param wxFitmentGuide 微信小程序_装修指南
     * @return 结果
     */
    public int updateWxFitmentGuide(WxFitmentGuide wxFitmentGuide);

    public int updateGuideByCount(WxFitmentGuide wxFitmentGuide);

    /**
     * 批量删除微信小程序_装修指南
     * 
     * @param ids 需要删除的微信小程序_装修指南主键集合
     * @return 结果
     */
    public int deleteWxFitmentGuideByIds(Long[] ids);

    /**
     * 删除微信小程序_装修指南信息
     * 
     * @param id 微信小程序_装修指南主键
     * @return 结果
     */
    public int deleteWxFitmentGuideById(Long id);
}
