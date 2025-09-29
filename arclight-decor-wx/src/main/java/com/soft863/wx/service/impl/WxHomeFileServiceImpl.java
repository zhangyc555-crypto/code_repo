package com.soft863.wx.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxHome;
import com.soft863.wx.domain.WxHomeFile;
import com.soft863.wx.mapper.WxHomeFileMapper;
import com.soft863.wx.mapper.WxHomeMapper;
import com.soft863.wx.service.IWxHomeFileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信小程序_首页附件Service业务层处理
 *
 * @author soft863
 * @date 2025-03-21
 */
@Service
public class WxHomeFileServiceImpl implements IWxHomeFileService
{
    @Autowired
    private WxHomeFileMapper wxHomeFileMapper;
    @Autowired
    private WxHomeMapper homeMapper;

    /**
     * 查询微信小程序_首页附件
     *
     * @param id 微信小程序_首页附件主键
     * @return 微信小程序_首页附件
     */
    @Override
    public WxHomeFile selectWxHomeFileById(Long id)
    {
        return wxHomeFileMapper.selectWxHomeFileById(id);
    }

    /**
     * 查询微信小程序_首页附件列表
     *
     * @param wxHomeFile 微信小程序_首页附件
     * @return 微信小程序_首页附件
     */
    @Override
    public List<WxHomeFile> selectWxHomeFileList(WxHomeFile wxHomeFile)
    {
        return wxHomeFileMapper.selectWxHomeFileList(wxHomeFile);
    }

    /**
     * 新增微信小程序_首页附件
     *
     * @param wxHomeFile 微信小程序_首页附件
     * @return 结果
     */
    @Override
    public int insertWxHomeFile(WxHomeFile wxHomeFile)
    {
        EntityUtils.setCreate(wxHomeFile);
        return wxHomeFileMapper.insertWxHomeFile(wxHomeFile);
    }

    /**
     * 修改微信小程序_首页附件
     *
     * @param wxHomeFile 微信小程序_首页附件
     * @return 结果
     */
    @Override
    public int updateWxHomeFile(WxHomeFile wxHomeFile)
    {
        EntityUtils.setUpdate(wxHomeFile);
        return wxHomeFileMapper.updateWxHomeFile(wxHomeFile);
    }

    /**
     * 批量删除微信小程序_首页附件
     *
     * @param ids 需要删除的微信小程序_首页附件主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeFileByIds(Long[] ids)
    {
        return wxHomeFileMapper.deleteWxHomeFileByIds(ids);
    }

    /**
     * 删除微信小程序_首页附件信息
     *
     * @param id 微信小程序_首页附件主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeFileById(Long id)
    {
        return wxHomeFileMapper.deleteWxHomeFileById(id);
    }

    @Override
    public List<WxHomeFile> getFileType(String type){
        Long homeId = null;
        WxHome wxHome = new WxHome();
        wxHome.setType(type);
        List<WxHome> homeList = homeMapper.selectWxHomeList(wxHome);
        if(homeList.size() > 0){
            homeId = homeList.get(0).getId();
        }
        return wxHomeFileMapper.selectWxHomeFileByHomeId(homeId);
    }
}
