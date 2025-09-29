package com.soft863.biz.service;

import com.soft863.biz.domain.BizCalendarConfig;
import com.soft863.common.core.domain.AjaxResult;

import java.util.List;

/**
 * 日历配置Service接口
 * 
 * @author soft863
 * @date 2025-04-14
 */
public interface IBizCalendarConfigService 
{
    /**
     * 查询日历配置
     * 
     * @param id 日历配置主键
     * @return 日历配置
     */
    public BizCalendarConfig selectBizCalendarConfigById(Long id);

    /**
     * 查询日历配置列表
     * 
     * @param bizCalendarConfig 日历配置
     * @return 日历配置集合
     */
    public List<BizCalendarConfig> selectBizCalendarConfigList(BizCalendarConfig bizCalendarConfig);

    /**
     * 新增日历配置
     * 
     * @param bizCalendarConfig 日历配置
     * @return 结果
     */
    public int insertBizCalendarConfig(BizCalendarConfig bizCalendarConfig);

    AjaxResult importCalendar(List<BizCalendarConfig> exList);

    /**
     * 修改日历配置
     * 
     * @param bizCalendarConfig 日历配置
     * @return 结果
     */
    public int updateBizCalendarConfig(BizCalendarConfig bizCalendarConfig);

    /**
     * 批量删除日历配置
     * 
     * @param ids 需要删除的日历配置主键集合
     * @return 结果
     */
    public int deleteBizCalendarConfigByIds(Long[] ids);

    /**
     * 删除日历配置信息
     * 
     * @param id 日历配置主键
     * @return 结果
     */
    public int deleteBizCalendarConfigById(Long id);
}
