package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxMaterialEntranceWarn;
import com.soft863.wx.domain.vo.WxMaterialEntranceWarnVO;
import com.soft863.wx.domain.vo.WxMaterialScheduleWarnVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 材料进场提醒Mapper接口
 * 
 * @author soft863
 * @date 2025-04-09
 */
public interface WxMaterialEntranceWarnMapper 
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
     * 删除材料进场提醒
     * 
     * @param id 材料进场提醒主键
     * @return 结果
     */
    public int deleteWxMaterialEntranceWarnById(Long id);

    /**
     * 批量删除材料进场提醒
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxMaterialEntranceWarnByIds(Long[] ids);

    public WxMaterialEntranceWarnVO getEntranceWarn(@Param("projectCode") String projectCode, @Param("item") String item);

    public List<WxMaterialScheduleWarnVO> getEntranceWarnList(@Param("projectCode") String projectCode);

}
