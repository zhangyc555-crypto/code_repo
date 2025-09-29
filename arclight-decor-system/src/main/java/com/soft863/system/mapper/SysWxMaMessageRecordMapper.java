package com.soft863.system.mapper;

import com.soft863.system.domain.SysWxMaMessageRecord;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 微信小程序消息记录Mapper接口
 *
 * @author soft863
 * @date 2025-04-23
 */
public interface SysWxMaMessageRecordMapper {
    /**
     * 查询微信小程序消息记录
     *
     * @param id 微信小程序消息记录主键
     * @return 微信小程序消息记录
     */
    public SysWxMaMessageRecord selectSysWxMaMessageRecordById(Long id);

    /**
     * 查询微信小程序消息记录列表
     *
     * @param sysWxMaMessageRecord 微信小程序消息记录
     * @return 微信小程序消息记录集合
     */
    public List<SysWxMaMessageRecord> selectSysWxMaMessageRecordList(SysWxMaMessageRecord sysWxMaMessageRecord);

    /**
     * 新增微信小程序消息记录
     *
     * @param sysWxMaMessageRecord 微信小程序消息记录
     * @return 结果
     */
    public int insertSysWxMaMessageRecord(SysWxMaMessageRecord sysWxMaMessageRecord);

    public int batchInsert(@Param("list") List<SysWxMaMessageRecord> list);

    /**
     * 修改微信小程序消息记录
     *
     * @param sysWxMaMessageRecord 微信小程序消息记录
     * @return 结果
     */
    public int updateSysWxMaMessageRecord(SysWxMaMessageRecord sysWxMaMessageRecord);

    /**
     * 删除微信小程序消息记录
     *
     * @param id 微信小程序消息记录主键
     * @return 结果
     */
    public int deleteSysWxMaMessageRecordById(Long id);

    /**
     * 批量删除微信小程序消息记录
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysWxMaMessageRecordByIds(Long[] ids);
}
