package com.soft863.wx.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxFitmentGuide;
import com.soft863.wx.mapper.WxFitmentGuideMapper;
import com.soft863.wx.service.IWxFitmentGuideService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信小程序_装修指南Service业务层处理
 *
 * @author soft863
 * @date 2025-03-20
 */
@Service
public class WxFitmentGuideServiceImpl implements IWxFitmentGuideService
{
    @Autowired
    private WxFitmentGuideMapper wxFitmentGuideMapper;

    /**
     * 查询微信小程序_装修指南
     *
     * @param id 微信小程序_装修指南主键
     * @return 微信小程序_装修指南
     */
    @Override
    public WxFitmentGuide selectWxFitmentGuideById(Long id)
    {
        return wxFitmentGuideMapper.selectWxFitmentGuideById(id);
    }

    /**
     * 查询微信小程序_装修指南列表
     *
     * @param wxFitmentGuide 微信小程序_装修指南
     * @return 微信小程序_装修指南
     */
    @Override
    public List<WxFitmentGuide> selectWxFitmentGuideList(WxFitmentGuide wxFitmentGuide)
    {
        return wxFitmentGuideMapper.selectWxFitmentGuideList(wxFitmentGuide);
    }

    /**
     * 新增微信小程序_装修指南
     *
     * @param wxFitmentGuide 微信小程序_装修指南
     * @return 结果
     */
    @Override
    public int insertWxFitmentGuide(WxFitmentGuide wxFitmentGuide)
    {
        Long userId = SecurityUtils.getLoginUser().getUser().getUserId();
        wxFitmentGuide.setUserId(userId);
        EntityUtils.setCreate(wxFitmentGuide);
        return wxFitmentGuideMapper.insertWxFitmentGuide(wxFitmentGuide);
    }

    /**
     * 修改微信小程序_装修指南
     *
     * @param wxFitmentGuide 微信小程序_装修指南
     * @return 结果
     */
    @Override
    public int updateWxFitmentGuide(WxFitmentGuide wxFitmentGuide)
    {
        EntityUtils.setUpdate(wxFitmentGuide);
        return wxFitmentGuideMapper.updateWxFitmentGuide(wxFitmentGuide);
    }

    @Override
    public int updateGuideByCount(WxFitmentGuide wxFitmentGuide)
    {
        return wxFitmentGuideMapper.updateGuideByCount(wxFitmentGuide);
    }

    /**
     * 批量删除微信小程序_装修指南
     *
     * @param ids 需要删除的微信小程序_装修指南主键
     * @return 结果
     */
    @Override
    public int deleteWxFitmentGuideByIds(Long[] ids)
    {
        return wxFitmentGuideMapper.deleteWxFitmentGuideByIds(ids);
    }

    /**
     * 删除微信小程序_装修指南信息
     *
     * @param id 微信小程序_装修指南主键
     * @return 结果
     */
    @Override
    public int deleteWxFitmentGuideById(Long id)
    {
        return wxFitmentGuideMapper.deleteWxFitmentGuideById(id);
    }
}
