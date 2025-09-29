package com.soft863.wx.service;

import com.soft863.wx.domain.WxMaterialEntranceWarn;
import com.soft863.wx.domain.vo.WxMaterialEntranceWarnVO;
import com.soft863.wx.domain.vo.WxMaterialScheduleWarnVO;

import java.util.List;

/**
 * 材料进场提醒Service接口
 * 
 * @author soft863
 * @date 2025-04-09
 */
public interface IWxMaterialEntranceWarnService 
{
    /**
     * 查询材料进场提醒
     * 
     * @param id 材料进场提醒主键
     * @return 材料进场提醒
     */
    public WxMaterialEntranceWarn selectWxMaterialEntranceWarnById(Long id);

    /**
     * 查询材料进场提醒列表
     * 
     * @param wxMaterialEntranceWarn 材料进场提醒
     * @return 材料进场提醒集合
     */
    public List<WxMaterialEntranceWarn> selectWxMaterialEntranceWarnList(WxMaterialEntranceWarn wxMaterialEntranceWarn);

    /**
     * 新增材料进场提醒
     * 
     * @param wxMaterialEntranceWarn 材料进场提醒
     * @return 结果
     */
    public int insertWxMaterialEntranceWarn(WxMaterialEntranceWarn wxMaterialEntranceWarn);

    /**
     * 修改材料进场提醒
     * 
     * @param wxMaterialEntranceWarn 材料进场提醒
     * @return 结果
     */
    public int updateWxMaterialEntranceWarn(WxMaterialEntranceWarn wxMaterialEntranceWarn);

    /**
     * 批量删除材料进场提醒
     * 
     * @param ids 需要删除的材料进场提醒主键集合
     * @return 结果
     */
    public int deleteWxMaterialEntranceWarnByIds(Long[] ids);

    /**
     * 删除材料进场提醒信息
     * 
     * @param id 材料进场提醒主键
     * @return 结果
     */
    public int deleteWxMaterialEntranceWarnById(Long id);

    public WxMaterialEntranceWarnVO getEntranceWarn(String projectCode,String item);

    public List<WxMaterialScheduleWarnVO> getEntranceWarnList(String projectCode);
}
