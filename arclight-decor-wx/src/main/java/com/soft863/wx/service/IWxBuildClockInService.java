package com.soft863.wx.service;

import com.soft863.wx.domain.WxBuildClockIn;
import com.soft863.wx.domain.vo.WxClockRecordVO;

import java.util.List;

/**
 * 施工打卡Service接口
 * 
 * @author soft863
 * @date 2025-04-03
 */
public interface IWxBuildClockInService 
{
    /**
     * 查询施工打卡
     * 
     * @param id 施工打卡主键
     * @return 施工打卡
     */
    public WxBuildClockIn selectWxBuildClockInById(Long id);

    /**
     * 查询施工打卡列表
     * 
     * @param wxBuildClockIn 施工打卡
     * @return 施工打卡集合
     */
    public List<WxBuildClockIn> selectWxBuildClockInList(WxBuildClockIn wxBuildClockIn);

    /**
     * 新增施工打卡
     * 
     * @param wxBuildClockIn 施工打卡
     * @return 结果
     */
    public int insertWxBuildClockIn(WxBuildClockIn wxBuildClockIn);

    /**
     * 修改施工打卡
     * 
     * @param wxBuildClockIn 施工打卡
     * @return 结果
     */
    public int updateWxBuildClockIn(WxBuildClockIn wxBuildClockIn);

    /**
     * 批量删除施工打卡
     * 
     * @param ids 需要删除的施工打卡主键集合
     * @return 结果
     */
    public int deleteWxBuildClockInByIds(Long[] ids);

    /**
     * 删除施工打卡信息
     * 
     * @param id 施工打卡主键
     * @return 结果
     */
    public int deleteWxBuildClockInById(Long id);

    /**获取施工记录**/
    public WxClockRecordVO getClockInfo(String item, Long projectId);
}
