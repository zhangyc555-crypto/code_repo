package com.soft863.wx.mapper;

import com.soft863.wx.domain.WxBuildClockIn;
import com.soft863.wx.domain.vo.WxClockRecordVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 施工打卡Mapper接口
 * 
 * @author soft863
 * @date 2025-04-03
 */
public interface WxBuildClockInMapper 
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
     * 删除施工打卡
     * 
     * @param id 施工打卡主键
     * @return 结果
     */
    public int deleteWxBuildClockInById(Long id);

    /**
     * 批量删除施工打卡
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteWxBuildClockInByIds(Long[] ids);

    /**判断当前用户当天是否已经打卡**/
    public WxClockRecordVO getClockInfo(@Param("item") String item, @Param("projectId") Long projectId);

    /**获取施工打卡记录**/
    public List<WxBuildClockIn> getBuildClockInList(@Param("item") String item, @Param("projectId") Long projectId);
}
