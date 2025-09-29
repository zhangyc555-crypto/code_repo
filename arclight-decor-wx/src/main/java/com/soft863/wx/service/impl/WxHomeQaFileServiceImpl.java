package com.soft863.wx.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxHomeQaFile;
import com.soft863.wx.mapper.WxHomeQaFileMapper;
import com.soft863.wx.service.IWxHomeQaFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信小程序_首页常见问题的附件Service业务层处理
 *
 * @author soft863
 * @date 2025-03-20
 */
@Service
public class WxHomeQaFileServiceImpl implements IWxHomeQaFileService
{
    @Autowired
    private WxHomeQaFileMapper wxHomeQaFileMapper;

    /**
     * 查询微信小程序_首页常见问题的附件
     *
     * @param id 微信小程序_首页常见问题的附件主键
     * @return 微信小程序_首页常见问题的附件
     */
    @Override
    public WxHomeQaFile selectWxHomeQaFileById(Long id)
    {
        return wxHomeQaFileMapper.selectWxHomeQaFileById(id);
    }

    /**
     * 查询微信小程序_首页常见问题的附件列表
     *
     * @param wxHomeQaFile 微信小程序_首页常见问题的附件
     * @return 微信小程序_首页常见问题的附件
     */
    @Override
    public List<WxHomeQaFile> selectWxHomeQaFileList(WxHomeQaFile wxHomeQaFile)
    {
        return wxHomeQaFileMapper.selectWxHomeQaFileList(wxHomeQaFile);
    }

    /**
     * 新增微信小程序_首页常见问题的附件
     *
     * @param wxHomeQaFile 微信小程序_首页常见问题的附件
     * @return 结果
     */
    @Override
    public int insertWxHomeQaFile(WxHomeQaFile wxHomeQaFile)
    {
        EntityUtils.setCreate(wxHomeQaFile);
        return wxHomeQaFileMapper.insertWxHomeQaFile(wxHomeQaFile);
    }

    /**
     * 修改微信小程序_首页常见问题的附件
     *
     * @param wxHomeQaFile 微信小程序_首页常见问题的附件
     * @return 结果
     */
    @Override
    public int updateWxHomeQaFile(WxHomeQaFile wxHomeQaFile)
    {
        EntityUtils.setUpdate(wxHomeQaFile);
        return wxHomeQaFileMapper.updateWxHomeQaFile(wxHomeQaFile);
    }

    /**
     * 批量删除微信小程序_首页常见问题的附件
     *
     * @param ids 需要删除的微信小程序_首页常见问题的附件主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeQaFileByIds(Long[] ids)
    {
        return wxHomeQaFileMapper.deleteWxHomeQaFileByIds(ids);
    }

    /**
     * 删除微信小程序_首页常见问题的附件信息
     *
     * @param id 微信小程序_首页常见问题的附件主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeQaFileById(Long id)
    {
        return wxHomeQaFileMapper.deleteWxHomeQaFileById(id);
    }
}
