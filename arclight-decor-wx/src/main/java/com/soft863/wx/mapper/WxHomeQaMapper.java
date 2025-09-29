package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxHomeQa;

import java.util.List;

/**
 * 微信小程序_首页常见问题Mapper接口
 * 
 * @author soft863
 * @date 2025-03-20
 */
public interface WxHomeQaMapper 
{
    /**
     * 查询微信小程序_首页常见问题
     * 
     * @param id 微信小程序_首页常见问题主键
     * @return 微信小程序_首页常见问题
     */
    public WxHomeQa selectWxHomeQaById(Long id);

    /**
     * 查询微信小程序_首页常见问题列表
     * 
     * @param wxHomeQa 微信小程序_首页常见问题
     * @return 微信小程序_首页常见问题集合
     */
    public List<WxHomeQa> selectWxHomeQaList(WxHomeQa wxHomeQa);

    /**
     * 新增微信小程序_首页常见问题
     * 
     * @param wxHomeQa 微信小程序_首页常见问题
     * @return 结果
     */
    public int insertWxHomeQa(WxHomeQa wxHomeQa);

    /**
     * 修改微信小程序_首页常见问题
     * 
     * @param wxHomeQa 微信小程序_首页常见问题
     * @return 结果
     */
    public int updateWxHomeQa(WxHomeQa wxHomeQa);

    /**
     * 删除微信小程序_首页常见问题
     * 
     * @param id 微信小程序_首页常见问题主键
     * @return 结果
     */
    public int deleteWxHomeQaById(Long id);

    /**
     * 批量删除微信小程序_首页常见问题
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxHomeQaByIds(Long[] ids);
}
