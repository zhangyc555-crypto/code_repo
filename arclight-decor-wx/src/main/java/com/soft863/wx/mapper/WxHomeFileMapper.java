package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxHomeFile;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 微信小程序_首页附件Mapper接口
 * 
 * @author soft863
 * @date 2025-03-21
 */
public interface WxHomeFileMapper 
{
    /**
     * 查询微信小程序_首页附件
     * 
     * @param id 微信小程序_首页附件主键
     * @return 微信小程序_首页附件
     */
    public WxHomeFile selectWxHomeFileById(Long id);

    public List<WxHomeFile> selectWxHomeFileByHomeId(Long id);

    /**
     * 查询微信小程序_首页附件列表
     * 
     * @param wxHomeFile 微信小程序_首页附件
     * @return 微信小程序_首页附件集合
     */
    public List<WxHomeFile> selectWxHomeFileList(WxHomeFile wxHomeFile);

    /**
     * 新增微信小程序_首页附件
     * 
     * @param wxHomeFile 微信小程序_首页附件
     * @return 结果
     */
    public int insertWxHomeFile(WxHomeFile wxHomeFile);

    /**
     * 修改微信小程序_首页附件
     * 
     * @param wxHomeFile 微信小程序_首页附件
     * @return 结果
     */
    public int updateWxHomeFile(WxHomeFile wxHomeFile);

    /**
     * 删除微信小程序_首页附件
     * 
     * @param id 微信小程序_首页附件主键
     * @return 结果
     */
    public int deleteWxHomeFileById(Long id);

    /**
     * 批量删除微信小程序_首页附件
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxHomeFileByIds(Long[] ids);

    public int deleteWxHomeFile(Long id);

}
