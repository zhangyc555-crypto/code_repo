package com.soft863.wx.service;

import com.soft863.wx.domain.WxHomeQaFile;

import java.util.List;

/**
 * 微信小程序_首页常见问题的附件Service接口
 * 
 * @author soft863
 * @date 2025-03-20
 */
public interface IWxHomeQaFileService 
{
    /**
     * 查询微信小程序_首页常见问题的附件
     * 
     * @param id 微信小程序_首页常见问题的附件主键
     * @return 微信小程序_首页常见问题的附件
     */
    public WxHomeQaFile selectWxHomeQaFileById(Long id);

    /**
     * 查询微信小程序_首页常见问题的附件列表
     * 
     * @param wxHomeQaFile 微信小程序_首页常见问题的附件
     * @return 微信小程序_首页常见问题的附件集合
     */
    public List<WxHomeQaFile> selectWxHomeQaFileList(WxHomeQaFile wxHomeQaFile);

    /**
     * 新增微信小程序_首页常见问题的附件
     * 
     * @param wxHomeQaFile 微信小程序_首页常见问题的附件
     * @return 结果
     */
    public int insertWxHomeQaFile(WxHomeQaFile wxHomeQaFile);

    /**
     * 修改微信小程序_首页常见问题的附件
     * 
     * @param wxHomeQaFile 微信小程序_首页常见问题的附件
     * @return 结果
     */
    public int updateWxHomeQaFile(WxHomeQaFile wxHomeQaFile);

    /**
     * 批量删除微信小程序_首页常见问题的附件
     * 
     * @param ids 需要删除的微信小程序_首页常见问题的附件主键集合
     * @return 结果
     */
    public int deleteWxHomeQaFileByIds(Long[] ids);

    /**
     * 删除微信小程序_首页常见问题的附件信息
     * 
     * @param id 微信小程序_首页常见问题的附件主键
     * @return 结果
     */
    public int deleteWxHomeQaFileById(Long id);
}
