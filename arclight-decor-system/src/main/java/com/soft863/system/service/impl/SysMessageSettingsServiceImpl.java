package com.soft863.system.service.impl;

import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessageSettings;
import com.soft863.system.mapper.SysMessageSettingsMapper;
import com.soft863.system.service.ISysMessageSettingsService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * 消息设置Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-21
 */
@Service
public class SysMessageSettingsServiceImpl implements ISysMessageSettingsService {
    @Resource
    private SysMessageSettingsMapper sysMessageSettingsMapper;

    /**
     * 查询消息设置
     *
     * @param id 消息设置主键
     * @return 消息设置
     */
    @Override
    public SysMessageSettings selectSysMessageSettingsById(Long id) {
        return sysMessageSettingsMapper.selectSysMessageSettingsById(id);
    }

    /**
     * 查询消息设置列表
     *
     * @param sysMessageSettings 消息设置
     * @return 消息设置
     */
    @Override
    public List<SysMessageSettings> selectSysMessageSettingsList(SysMessageSettings sysMessageSettings) {
        return sysMessageSettingsMapper.selectSysMessageSettingsList(sysMessageSettings);
    }

    /**
     * 新增消息设置
     *
     * @param sysMessageSettings 消息设置
     * @return 结果
     */
    @Override
    public int insertSysMessageSettings(SysMessageSettings sysMessageSettings) {
        EntityUtils.setCreate(sysMessageSettings);
        return sysMessageSettingsMapper.insertSysMessageSettings(sysMessageSettings);
    }

    /**
     * 修改消息设置
     *
     * @param sysMessageSettings 消息设置
     * @return 结果
     */
    @Override
    public int updateSysMessageSettings(SysMessageSettings sysMessageSettings) {
        SysMessageSettings settings = sysMessageSettingsMapper.selectSysMessageSettingsById(sysMessageSettings.getId());
        if (settings==null){
            throw new ServiceException("消息设置不存在");
        }
        settings.setTemplateContent(sysMessageSettings.getTemplateContent());
        EntityUtils.setUpdate(settings);
        return sysMessageSettingsMapper.updateSysMessageSettings(settings);
    }

    /**
     * 修改状态
     * @param sysMessageSettings 消息设置
     * @return
     */
    @Override
    public int updateStatus(SysMessageSettings sysMessageSettings) {
        SysMessageSettings settings = sysMessageSettingsMapper.selectSysMessageSettingsById(sysMessageSettings.getId());
        if (settings==null){
            throw new ServiceException("消息设置不存在");
        }
        settings.setStatus(sysMessageSettings.getStatus());
        EntityUtils.setUpdate(settings);
        return sysMessageSettingsMapper.updateSysMessageSettings(settings);
    }

    /**
     * 批量删除消息设置
     *
     * @param ids 需要删除的消息设置主键
     * @return 结果
     */
    @Override
    public int deleteSysMessageSettingsByIds(Long[] ids) {
        return sysMessageSettingsMapper.deleteSysMessageSettingsByIds(ids);
    }

    /**
     * 删除消息设置信息
     *
     * @param id 消息设置主键
     * @return 结果
     */
    @Override
    public int deleteSysMessageSettingsById(Long id) {
        return sysMessageSettingsMapper.deleteSysMessageSettingsById(id);
    }
}
