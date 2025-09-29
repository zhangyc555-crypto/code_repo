package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxHome;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 微信小程序_首页Mapper接口
 * 
 * @author soft863
 * @date 2025-03-19
 */
public interface WxHomeMapper 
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
     * 删除微信小程序_首页
     * 
     * @param id 微信小程序_首页主键
     * @return 结果
     */
    public int deleteWxHomeById(Long id);

    /**
     * 批量删除微信小程序_首页
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxHomeByIds(Long[] ids);

    public WxHome selectWxHomeInfo(@Param("type") String type);
}
