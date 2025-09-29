package com.soft863.system.service;

import com.soft863.system.domain.SysMessage;

import java.util.List;

/**
 * 消息Service接口
 *
 * @author soft863
 * @date 2025-04-01
 */
public interface ISysMessageService
{
    /**
     * 查询消息
     *
     * @param id 消息主键
     * @return 消息
     */
    public SysMessage selectSysMessageById(Long id);

    /**
     * 查询消息列表
     *
     * @param sysMessage 消息
     * @return 消息集合
     */
    public List<SysMessage> selectSysMessageList(SysMessage sysMessage);
    public List<SysMessage> selectList(SysMessage sysMessage);

    /**
     * 新增消息
     *
     * @param sysMessage 消息
     * @return 结果
     */
    public int insertSysMessage(SysMessage sysMessage);

    /**
     * 修改消息
     *
     * @param sysMessage 消息
     * @return 结果
     */
    public int updateSysMessage(SysMessage sysMessage);

    /**
     * 批量删除消息
     *
     * @param ids 需要删除的消息主键集合
     * @return 结果
     */
    public int deleteSysMessageByIds(Long[] ids);

    /**
     * 删除消息信息
     *
     * @param id 消息主键
     * @return 结果
     */
    public int deleteSysMessageById(Long id);

    /**
     * 获取未读消息数量
     * @return
     */
    Integer getUnreadCount();
}
