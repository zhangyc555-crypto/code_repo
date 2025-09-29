package com.soft863.wx.service;

import com.soft863.wx.domain.WxFitmentOffer;

import java.util.List;

/**
 * 微信小程序_装修报价Service接口
 * 
 * @author soft863
 * @date 2025-03-19
 */
public interface IWxFitmentOfferService 
{
    /**
     * 查询微信小程序_装修报价
     * 
     * @param id 微信小程序_装修报价主键
     * @return 微信小程序_装修报价
     */
    public WxFitmentOffer selectWxFitmentOfferById(Long id);

    /**
     * 查询微信小程序_装修报价列表
     * 
     * @param wxFitmentOffer 微信小程序_装修报价
     * @return 微信小程序_装修报价集合
     */
    public List<WxFitmentOffer> selectWxFitmentOfferList(WxFitmentOffer wxFitmentOffer);

    /**
     * 新增微信小程序_装修报价
     * 
     * @param wxFitmentOffer 微信小程序_装修报价
     * @return 结果
     */
    public int insertWxFitmentOffer(WxFitmentOffer wxFitmentOffer);

    /**
     * 修改微信小程序_装修报价
     * 
     * @param wxFitmentOffer 微信小程序_装修报价
     * @return 结果
     */
    public int updateWxFitmentOffer(WxFitmentOffer wxFitmentOffer);

    /**
     * 批量删除微信小程序_装修报价
     * 
     * @param ids 需要删除的微信小程序_装修报价主键集合
     * @return 结果
     */
    public int deleteWxFitmentOfferByIds(Long[] ids);

    /**
     * 删除微信小程序_装修报价信息
     * 
     * @param id 微信小程序_装修报价主键
     * @return 结果
     */
    public int deleteWxFitmentOfferById(Long id);
}
