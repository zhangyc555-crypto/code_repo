package com.soft863.system.mapper;

import com.soft863.system.domain.SysMessage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 消息Mapper接口
 *
 * @author soft863
 * @date 2025-04-01
 */
public interface SysMessageMapper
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

    /**
     * 新增消息
     *
     * @param sysMessage 消息
     * @return 结果
     */
    public int insertSysMessage(SysMessage sysMessage);

    public int batchInsert(@Param("list") List<SysMessage> list);

    /**
     * 修改消息
     *
     * @param sysMessage 消息
     * @return 结果
     */
    public int updateSysMessage(SysMessage sysMessage);

    /**
     * 删除消息
     *
     * @param id 消息主键
     * @return 结果
     */
    public int deleteSysMessageById(Long id);

    /**
     * 批量删除消息
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysMessageByIds(Long[] ids);

    int updateByReceiverId(SysMessage updateParam);

    Integer getUnreadCount(@Param("receiverId") Long userId);
}
