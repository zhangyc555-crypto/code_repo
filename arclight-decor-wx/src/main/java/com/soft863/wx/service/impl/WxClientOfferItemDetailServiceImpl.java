package com.soft863.wx.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxClientOfferItemDetail;
import com.soft863.wx.mapper.WxClientOfferItemDetailMapper;
import com.soft863.wx.service.IWxClientOfferItemDetailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 小程序_客户获取报价记录详情Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class WxClientOfferItemDetailServiceImpl implements IWxClientOfferItemDetailService
{
    @Autowired
    private WxClientOfferItemDetailMapper wxClientOfferItemDetailMapper;

    /**
     * 查询小程序_客户获取报价记录详情
     *
     * @param id 小程序_客户获取报价记录详情主键
     * @return 小程序_客户获取报价记录详情
     */
    @Override
    public WxClientOfferItemDetail selectWxClientOfferItemDetailById(Long id)
    {
        return wxClientOfferItemDetailMapper.selectWxClientOfferItemDetailById(id);
    }

    /**
     * 查询小程序_客户获取报价记录详情列表
     *
     * @param wxClientOfferItemDetail 小程序_客户获取报价记录详情
     * @return 小程序_客户获取报价记录详情
     */
    @Override
    public List<WxClientOfferItemDetail> selectWxClientOfferItemDetailList(WxClientOfferItemDetail wxClientOfferItemDetail)
    {
        return wxClientOfferItemDetailMapper.selectWxClientOfferItemDetailList(wxClientOfferItemDetail);
    }

    /**
     * 新增小程序_客户获取报价记录详情
     *
     * @param wxClientOfferItemDetail 小程序_客户获取报价记录详情
     * @return 结果
     */
    @Override
    public int insertWxClientOfferItemDetail(WxClientOfferItemDetail wxClientOfferItemDetail)
    {
        EntityUtils.setCreate(wxClientOfferItemDetail);
        return wxClientOfferItemDetailMapper.insertWxClientOfferItemDetail(wxClientOfferItemDetail);
    }

    /**
     * 修改小程序_客户获取报价记录详情
     *
     * @param wxClientOfferItemDetail 小程序_客户获取报价记录详情
     * @return 结果
     */
    @Override
    public int updateWxClientOfferItemDetail(WxClientOfferItemDetail wxClientOfferItemDetail)
    {
        EntityUtils.setUpdate(wxClientOfferItemDetail);
        return wxClientOfferItemDetailMapper.updateWxClientOfferItemDetail(wxClientOfferItemDetail);
    }

    /**
     * 批量删除小程序_客户获取报价记录详情
     *
     * @param ids 需要删除的小程序_客户获取报价记录详情主键
     * @return 结果
     */
    @Override
    public int deleteWxClientOfferItemDetailByIds(Long[] ids)
    {
        return wxClientOfferItemDetailMapper.deleteWxClientOfferItemDetailByIds(ids);
    }

    /**
     * 删除小程序_客户获取报价记录详情信息
     *
     * @param id 小程序_客户获取报价记录详情主键
     * @return 结果
     */
    @Override
    public int deleteWxClientOfferItemDetailById(Long id)
    {
        return wxClientOfferItemDetailMapper.deleteWxClientOfferItemDetailById(id);
    }
}
