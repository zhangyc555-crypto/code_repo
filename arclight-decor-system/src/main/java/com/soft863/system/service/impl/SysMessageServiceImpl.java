package com.soft863.system.service.impl;

import com.soft863.common.constant.Constants;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.mapper.SysMessageMapper;
import com.soft863.system.service.ISysMessageService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Date;
import java.util.List;

/**
 * 消息Service业务层处理
 *
 * @author soft863
 * @date 2025-04-01
 */
@Service
public class SysMessageServiceImpl implements ISysMessageService {
    @Resource
    private SysMessageMapper sysMessageMapper;

    @Value("${role.supplier:}")
    private String supplier;
    /**
     * 查询消息
     *
     * @param id 消息主键
     * @return 消息
     */
    @Override
    public SysMessage selectSysMessageById(Long id) {
        SysMessage sysMessage = sysMessageMapper.selectSysMessageById(id);
        //修改状态为已读
        sysMessage.setStatus(String.valueOf(Constants.NUM_ONE));
        EntityUtils.setUpdate(sysMessage);
        sysMessageMapper.updateSysMessage(sysMessage);
        return sysMessage;
    }

    /**
     * 查询消息列表
     *
     * @param sysMessage 消息
     * @return 消息
     */
    @Override
    public List<SysMessage> selectSysMessageList(SysMessage sysMessage) {
        return sysMessageMapper.selectSysMessageList(sysMessage);
    }

    /**
     * pc端查询消息列表,获取列表时把消息状态改为已读
     * @param sysMessage
     * @return
     */
    @Override
    public List<SysMessage> selectList(SysMessage sysMessage) {
        sysMessage.setReceiverId(SecurityUtils.getUserId());
        List<SysMessage> messageList = sysMessageMapper.selectSysMessageList(sysMessage);
        if (!CollectionUtils.isEmpty(messageList)){
            SysMessage updateParam=new SysMessage();
            updateParam.setReceiverId(SecurityUtils.getUserId());
            updateParam.setStatus(String.valueOf(Constants.NUM_ONE));
            EntityUtils.setUpdate(updateParam);
            sysMessageMapper.updateByReceiverId(updateParam);
        }
        return messageList;
    }

    /**
     * 新增消息
     *
     * @param sysMessage 消息
     * @return 结果
     */
    @Override
    public int insertSysMessage(SysMessage sysMessage) {
        sysMessage.setCreateTime(new Date());
        sysMessage.setCreateBy("系统");
        return sysMessageMapper.insertSysMessage(sysMessage);
    }

    /**
     * 修改消息
     *
     * @param sysMessage 消息
     * @return 结果
     */
    @Override
    public int updateSysMessage(SysMessage sysMessage) {
        EntityUtils.setUpdate(sysMessage);
        return sysMessageMapper.updateSysMessage(sysMessage);
    }

    /**
     * 批量删除消息
     *
     * @param ids 需要删除的消息主键
     * @return 结果
     */
    @Override
    public int deleteSysMessageByIds(Long[] ids) {
        return sysMessageMapper.deleteSysMessageByIds(ids);
    }

    /**
     * 删除消息信息
     *
     * @param id 消息主键
     * @return 结果
     */
    @Override
    public int deleteSysMessageById(Long id) {
        return sysMessageMapper.deleteSysMessageById(id);
    }

    /**
     * 获取未读消息数量
     * @return
     */
    @Override
    public Integer getUnreadCount() {
        return sysMessageMapper.getUnreadCount(SecurityUtils.getUserId());
    }
}
