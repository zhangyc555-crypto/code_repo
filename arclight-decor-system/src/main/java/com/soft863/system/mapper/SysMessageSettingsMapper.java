package com.soft863.system.mapper;

import com.soft863.system.domain.SysMessageSettings;

import java.util.List;

/**
 * 消息设置Mapper接口
 *
 * @author soft863
 * @date 2025-04-21
 */
public interface SysMessageSettingsMapper
{
    /**
     * 查询消息设置
     *
     * @param id 消息设置主键
     * @return 消息设置
     */
    public SysMessageSettings selectSysMessageSettingsById(Long id);

    public SysMessageSettings selectByCode(String code);

    /**
     * 查询消息设置列表
     *
     * @param sysMessageSettings 消息设置
     * @return 消息设置集合
     */
    public List<SysMessageSettings> selectSysMessageSettingsList(SysMessageSettings sysMessageSettings);

    /**
     * 新增消息设置
     *
     * @param sysMessageSettings 消息设置
     * @return 结果
     */
    public int insertSysMessageSettings(SysMessageSettings sysMessageSettings);

    /**
     * 修改消息设置
     *
     * @param sysMessageSettings 消息设置
     * @return 结果
     */
    public int updateSysMessageSettings(SysMessageSettings sysMessageSettings);

    /**
     * 删除消息设置
     *
     * @param id 消息设置主键
     * @return 结果
     */
    public int deleteSysMessageSettingsById(Long id);

    /**
     * 批量删除消息设置
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysMessageSettingsByIds(Long[] ids);
}
