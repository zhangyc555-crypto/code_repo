package com.soft863.wx.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.wx.domain.WxHome;
import com.soft863.wx.domain.WxHomeFile;
import com.soft863.wx.mapper.WxHomeFileMapper;
import com.soft863.wx.mapper.WxHomeMapper;
import com.soft863.wx.service.IWxHomeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 微信小程序_首页Service业务层处理
 *
 * @author soft863
 * @date 2025-03-19
 */
@Service
public class WxHomeServiceImpl implements IWxHomeService
{
    @Autowired
    private WxHomeMapper wxHomeMapper;
    @Autowired
    private WxHomeFileMapper homeFileMapper;

    /**
     * 查询微信小程序_首页
     *
     * @param id 微信小程序_首页主键
     * @return 微信小程序_首页
     */
    @Override
    public WxHome selectWxHomeById(Long id)
    {
        WxHome wxHome = wxHomeMapper.selectWxHomeById(id);
        if(wxHome != null){
            wxHome.setFileList(homeFileMapper.selectWxHomeFileByHomeId(id));
        }
        return wxHome;
    }

    /**
     * 查询微信小程序_首页列表
     *
     * @param wxHome 微信小程序_首页
     * @return 微信小程序_首页
     */
    @Override
    public List<WxHome> selectWxHomeList(WxHome wxHome)
    {
        return wxHomeMapper.selectWxHomeList(wxHome);
    }

    /**
     * 新增微信小程序_首页
     *
     * @param wxHome 微信小程序_首页
     * @return 结果
     */
    @Override
    public int insertWxHome(WxHome wxHome)
    {
        WxHome home = wxHomeMapper.selectWxHomeInfo(wxHome.getType());
        if(home == null){
            /**新增数据**/
            EntityUtils.setCreate(wxHome);
            int res = wxHomeMapper.insertWxHome(wxHome);
            if(res > 0){
                /**新增首页附件**/
                if(StringUtils.isNotNull(wxHome.getFileList()) && wxHome.getFileList().size() > 0){
                    for (WxHomeFile homeFile : wxHome.getFileList()){
                        EntityUtils.setUpdate(homeFile);
                        homeFile.setHomeId(wxHome.getId());
                        homeFileMapper.insertWxHomeFile(homeFile);
                    }
                }
            }
            return res;
        }else {
            /**修改数据**/
            wxHome.setId(home.getId());
            EntityUtils.setUpdate(wxHome);
            int res = wxHomeMapper.updateWxHome(wxHome);
            if(res > 0){
                homeFileMapper.deleteWxHomeFile(home.getId());
                /**重新新增**/
                if(StringUtils.isNotNull(wxHome.getFileList()) && wxHome.getFileList().size() > 0){
                    for (WxHomeFile homeFile : wxHome.getFileList()){
                        EntityUtils.setUpdate(homeFile);
                        homeFile.setHomeId(wxHome.getId());
                        homeFileMapper.insertWxHomeFile(homeFile);
                    }
                }
            }
            return res;
        }
    }

    /**
     * 修改微信小程序_首页
     *
     * @param wxHome 微信小程序_首页
     * @return 结果
     */
    @Override
    public int updateWxHome(WxHome wxHome)
    {
        EntityUtils.setUpdate(wxHome);
        int res = wxHomeMapper.updateWxHome(wxHome);
        if(res > 0){
            homeFileMapper.deleteWxHomeFile(wxHome.getId());
            /**重新新增**/
            if(StringUtils.isNotNull(wxHome.getFileList()) && wxHome.getFileList().size() > 0){
                for (WxHomeFile homeFile : wxHome.getFileList()){
                    EntityUtils.setUpdate(homeFile);
                    homeFileMapper.insertWxHomeFile(homeFile);
                }
            }
        }
        return res;
    }

    /**
     * 批量删除微信小程序_首页
     *
     * @param ids 需要删除的微信小程序_首页主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeByIds(Long[] ids)
    {
        return wxHomeMapper.deleteWxHomeByIds(ids);
    }

    /**
     * 删除微信小程序_首页信息
     *
     * @param id 微信小程序_首页主键
     * @return 结果
     */
    @Override
    public int deleteWxHomeById(Long id)
    {
        return wxHomeMapper.deleteWxHomeById(id);
    }
}
