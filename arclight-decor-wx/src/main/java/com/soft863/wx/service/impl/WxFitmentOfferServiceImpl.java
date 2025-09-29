package com.soft863.wx.service.impl;

import java.util.List;

import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxFitmentOffer;
import com.soft863.wx.mapper.WxFitmentOfferMapper;
import com.soft863.wx.service.IWxFitmentOfferService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信小程序_装修报价Service业务层处理
 *
 * @author soft863
 * @date 2025-03-19
 */
@Service
public class WxFitmentOfferServiceImpl implements IWxFitmentOfferService
{
    @Autowired
    private WxFitmentOfferMapper wxFitmentOfferMapper;

    /**
     * 查询微信小程序_装修报价
     *
     * @param id 微信小程序_装修报价主键
     * @return 微信小程序_装修报价
     */
    @Override
    public WxFitmentOffer selectWxFitmentOfferById(Long id)
    {
        return wxFitmentOfferMapper.selectWxFitmentOfferById(id);
    }

    /**
     * 查询微信小程序_装修报价列表
     *
     * @param wxFitmentOffer 微信小程序_装修报价
     * @return 微信小程序_装修报价
     */
    @Override
    public List<WxFitmentOffer> selectWxFitmentOfferList(WxFitmentOffer wxFitmentOffer)
    {
        return wxFitmentOfferMapper.selectWxFitmentOfferList(wxFitmentOffer);
    }

    /**
     * 新增微信小程序_装修报价
     *
     * @param wxFitmentOffer 微信小程序_装修报价
     * @return 结果
     */
    @Override
    public int insertWxFitmentOffer(WxFitmentOffer wxFitmentOffer)
    {
        EntityUtils.setCreate(wxFitmentOffer);
        return wxFitmentOfferMapper.insertWxFitmentOffer(wxFitmentOffer);
    }

    /**
     * 修改微信小程序_装修报价
     *
     * @param wxFitmentOffer 微信小程序_装修报价
     * @return 结果
     */
    @Override
    public int updateWxFitmentOffer(WxFitmentOffer wxFitmentOffer)
    {
        EntityUtils.setUpdate(wxFitmentOffer);
        return wxFitmentOfferMapper.updateWxFitmentOffer(wxFitmentOffer);
    }

    /**
     * 批量删除微信小程序_装修报价
     *
     * @param ids 需要删除的微信小程序_装修报价主键
     * @return 结果
     */
    @Override
    public int deleteWxFitmentOfferByIds(Long[] ids)
    {
        return wxFitmentOfferMapper.deleteWxFitmentOfferByIds(ids);
    }

    /**
     * 删除微信小程序_装修报价信息
     *
     * @param id 微信小程序_装修报价主键
     * @return 结果
     */
    @Override
    public int deleteWxFitmentOfferById(Long id)
    {
        return wxFitmentOfferMapper.deleteWxFitmentOfferById(id);
    }
}
