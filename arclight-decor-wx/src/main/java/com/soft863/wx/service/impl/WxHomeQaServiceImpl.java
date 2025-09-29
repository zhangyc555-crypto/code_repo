package com.soft863.wx.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxHomeQa;
import com.soft863.wx.domain.WxHomeQaFile;
import com.soft863.wx.mapper.WxHomeQaFileMapper;
import com.soft863.wx.mapper.WxHomeQaMapper;
import com.soft863.wx.service.IWxHomeQaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信小程序_首页常见问题Service业务层处理
 *
 * @author soft863
 * @date 2025-03-20
 */
@Service
public class WxHomeQaServiceImpl implements IWxHomeQaService
{
    @Autowired
    private WxHomeQaMapper wxHomeQaMapper;

    /**
     * 常见问题文件
     */
    @Autowired
    private WxHomeQaFileMapper homeQaFileMapper;

    /**
     * 查询微信小程序_首页常见问题
     *
     * @param id 微信小程序_首页常见问题主键
     * @return 微信小程序_首页常见问题
     */
    @Override
    public WxHomeQa selectWxHomeQaById(Long id)
    {
        WxHomeQa homeQa = wxHomeQaMapper.selectWxHomeQaById(id);
        if(homeQa != null){
            homeQa.setFileList(homeQaFileMapper.selectWxHomeQaFileByQaId(id));
        }
        return homeQa;
    }

    /**
     * 查询微信小程序_首页常见问题列表
     *
     * @param wxHomeQa 微信小程序_首页常见问题
     * @return 微信小程序_首页常见问题
     */
    @Override
    public List<WxHomeQa> selectWxHomeQaList(WxHomeQa wxHomeQa)
    {
        return wxHomeQaMapper.selectWxHomeQaList(wxHomeQa);
    }

    /**
     * 新增微信小程序_首页常见问题
     *
     * @param wxHomeQa 微信小程序_首页常见问题
     * @return 结果
     */
    @Override
    public int insertWxHomeQa(WxHomeQa wxHomeQa)
    {
        EntityUtils.setCreate(wxHomeQa);
        int res = wxHomeQaMapper.insertWxHomeQa(wxHomeQa);
        if(res > 0){
            if(StringUtils.isNotNull(wxHomeQa.getFileList()) && wxHomeQa.getFileList().size() > 0){
                for (WxHomeQaFile qaFile :wxHomeQa.getFileList()){
                    EntityUtils.setCreate(qaFile);
                    qaFile.setQaId(wxHomeQa.getId());
                    homeQaFileMapper.insertWxHomeQaFile(qaFile);
                }
            }
        }
        return res;
    }

    /**
     * 修改微信小程序_首页常见问题
     *
     * @param wxHomeQa 微信小程序_首页常见问题
     * @return 结果
     */
    @Override
    public int updateWxHomeQa(WxHomeQa wxHomeQa)
    {
        EntityUtils.setUpdate(wxHomeQa);
        int res = wxHomeQaMapper.updateWxHomeQa(wxHomeQa);
        if(res > 0){
            if(StringUtils.isNotNull(wxHomeQa.getFileList()) && wxHomeQa.getFileList().size() > 0){
                homeQaFileMapper.deleteWxHomeQaFileByQaId(wxHomeQa.getId());
                for (WxHomeQaFile qaFile :wxHomeQa.getFileList()){
                    qaFile.setQaId(wxHomeQa.getId());
                    EntityUtils.setCreate(qaFile);
                    homeQaFileMapper.insertWxHomeQaFile(qaFile);
                }
            }
        }
        return wxHomeQaMapper.updateWxHomeQa(wxHomeQa);
    }

    @Override
    public int setQaCount(WxHomeQa wxHomeQa){
        return wxHomeQaMapper.updateWxHomeQa(wxHomeQa);
    }

    /**
     * 批量删除微信小程序_首页常见问题
     *
     * @param ids 需要删除的微信小程序_首页常见问题主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeQaByIds(Long[] ids)
    {
        return wxHomeQaMapper.deleteWxHomeQaByIds(ids);
    }

    /**
     * 删除微信小程序_首页常见问题信息
     *
     * @param id 微信小程序_首页常见问题主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeQaById(Long id)
    {
        return wxHomeQaMapper.deleteWxHomeQaById(id);
    }
}
