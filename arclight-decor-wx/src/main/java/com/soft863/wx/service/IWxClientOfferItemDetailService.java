package com.soft863.wx.service;

import com.soft863.wx.domain.WxClientOfferItemDetail;

import java.util.List;

/**
 * 小程序_客户获取报价记录详情Service接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface IWxClientOfferItemDetailService 
{
    /**
     * 查询小程序_客户获取报价记录详情
     * 
     * @param id 小程序_客户获取报价记录详情主键
     * @return 小程序_客户获取报价记录详情
     */
    public WxClientOfferItemDetail selectWxClientOfferItemDetailById(Long id);

    /**
     * 查询小程序_客户获取报价记录详情列表
     * 
     * @param wxClientOfferItemDetail 小程序_客户获取报价记录详情
     * @return 小程序_客户获取报价记录详情集合
     */
    public List<WxClientOfferItemDetail> selectWxClientOfferItemDetailList(WxClientOfferItemDetail wxClientOfferItemDetail);

    /**
     * 新增小程序_客户获取报价记录详情
     * 
     * @param wxClientOfferItemDetail 小程序_客户获取报价记录详情
     * @return 结果
     */
    public int insertWxClientOfferItemDetail(WxClientOfferItemDetail wxClientOfferItemDetail);

    /**
     * 修改小程序_客户获取报价记录详情
     * 
     * @param wxClientOfferItemDetail 小程序_客户获取报价记录详情
     * @return 结果
     */
    public int updateWxClientOfferItemDetail(WxClientOfferItemDetail wxClientOfferItemDetail);

    /**
     * 批量删除小程序_客户获取报价记录详情
     * 
     * @param ids 需要删除的小程序_客户获取报价记录详情主键集合
     * @return 结果
     */
    public int deleteWxClientOfferItemDetailByIds(Long[] ids);

    /**
     * 删除小程序_客户获取报价记录详情信息
     * 
     * @param id 小程序_客户获取报价记录详情主键
     * @return 结果
     */
    public int deleteWxClientOfferItemDetailById(Long id);
}
