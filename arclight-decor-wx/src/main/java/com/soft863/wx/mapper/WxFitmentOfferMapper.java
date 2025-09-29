package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxClientOfferItem;
import com.soft863.wx.domain.WxFitmentOffer;

import java.util.List;

/**
 * 微信小程序_装修报价Mapper接口
 * 
 * @author soft863
 * @date 2025-03-19
 */
public interface WxFitmentOfferMapper 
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
     * 删除微信小程序_装修报价
     * 
     * @param id 微信小程序_装修报价主键
     * @return 结果
     */
    public int deleteWxFitmentOfferById(Long id);

    /**
     * 批量删除微信小程序_装修报价
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxFitmentOfferByIds(Long[] ids);

    /**查询用户填报信息是否已经生成报价**/
    public WxFitmentOffer getClientOfferItem(WxFitmentOffer wxFitmentOffer);
}
