package com.soft863.system.service.impl;

import com.alibaba.fastjson2.JSON;
import com.soft863.common.constant.Constants;
import com.soft863.common.enums.MessageType;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.weixin.cp.WxCpUtil;
import com.soft863.common.utils.weixin.cp.WxMaUtil;
import com.soft863.system.domain.SysMessage;
import com.soft863.system.domain.SysMessageSettings;
import com.soft863.system.domain.SysWxMaMessageRecord;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.mapper.SysMessageMapper;
import com.soft863.system.mapper.SysMessageSettingsMapper;
import com.soft863.system.mapper.SysWxMaMessageRecordMapper;
import com.soft863.system.service.IPush;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.common.error.WxMaErrorMsgEnum;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/4/23 15:55
 * @Description 推送服务实现类
 */
@Service
public class PushImpl implements IPush {
    private static final Logger logger= LoggerFactory.getLogger(PushImpl.class);
    @Autowired
    private WxMaUtil wxMaUtil;
    @Autowired
    private WxCpUtil wxCpUtil;
    @Resource
    private SysMessageSettingsMapper sysMessageSettingsMapper;
    @Resource
    private SysMessageMapper sysMessageMapper;
    @Resource
    private SysWxMaMessageRecordMapper sysWxMaMessageRecordMapper;


    /**
     * 发消息
     *
     * @param pushVo
     */
    @Override
    public void push(PushVo pushVo) {
        SysMessageSettings clientMessageSettings = sysMessageSettingsMapper.selectByCode(pushVo.getTemplateEnum().getCode());
        if(clientMessageSettings != null){
            if (String.valueOf(Constants.NUM_ZERO).equals(clientMessageSettings.getStatus())) {
                return;
            }
            clientMessageSettings.setTemplateContent(clientMessageSettings.getTemplateContent()+(StringUtils.isBlank(pushVo.getExtraContent())?StringUtils.EMPTY:pushVo.getExtraContent()));
            //保存站内信
            saveMessage(pushVo, clientMessageSettings);
            //发送小程序消息
            sendWxMaMessage(pushVo, clientMessageSettings);
            //发送企业微信消息
            sendWxCpMessage(pushVo, clientMessageSettings);
        }
    }

    /**
     * 发送企业微信消息
     * @param pushVo
     * @param clientMessageSettings
     */
    private void sendWxCpMessage(PushVo pushVo, SysMessageSettings clientMessageSettings) {
        if (String.valueOf(Constants.NUM_ZERO).equals(clientMessageSettings.getWxCpFlag())) {
            return;
        }
        for (PushVo.TargetUserInfo targetUserInfo : pushVo.getTargetUserInfoList()) {
            try {
                if (StringUtils.isBlank(targetUserInfo.getMobile())||!targetUserInfo.getMessageTypeList().contains(MessageType.WE_COM_MESSAGE)){
                    continue;
                }
                wxCpUtil.sendTextMessage(clientMessageSettings.getTemplateContent(), targetUserInfo.getMobile());
            } catch (Exception e) {
                logger.error("\n发送企业微信消息失败\n发送信息:{}\n异常信息",JSON.toJSONString(pushVo),e);
            }
        }
    }

    /**
     * 发送小程序消息
     * @param pushVo
     * @param clientMessageSettings
     */
    private void sendWxMaMessage(PushVo pushVo, SysMessageSettings clientMessageSettings) {
        if (String.valueOf(Constants.NUM_ZERO).equals(clientMessageSettings.getWxMaFlag())) {
            return;
        }
        List<SysWxMaMessageRecord> wxMaMessageRecordList=new ArrayList<>();
        for (PushVo.TargetUserInfo targetUserInfo : pushVo.getTargetUserInfoList()) {
            if (StringUtils.isBlank(targetUserInfo.getOpenId())||!targetUserInfo.getMessageTypeList().contains(MessageType.MINI_APP_MESSAGE)){
                continue;
            }
            SysWxMaMessageRecord sysWxMaMessageRecord = SysWxMaMessageRecord.builder().msgCode(pushVo.getTemplateEnum().getCode())
                    .templateId(pushVo.getTemplateEnum().getTemplateId())
                    .dataJson(JSON.toJSONString(pushVo.getDataList()))
                    .receiverId(targetUserInfo.getUserId())
                    .senderId(pushVo.getSenderId())
                    .type(targetUserInfo.getWeiXinMpType().getCode())
                    .build();
            try {
                wxMaUtil.sendSubscribeMsg(pushVo.getDataList(), pushVo.getTemplateEnum().getTemplateId(), targetUserInfo.getOpenId(),targetUserInfo.getWeiXinMpType());
                sysWxMaMessageRecord.setSuccessFlag(String.valueOf(Constants.NUM_ONE));
            } catch (WxErrorException e) {
                int errorCode = e.getError().getErrorCode();
                sysWxMaMessageRecord.setErrcode(errorCode);
                String errorMsg = WxMaErrorMsgEnum.findMsgByCode(errorCode);
                sysWxMaMessageRecord.setErrmsg(errorMsg);
                sysWxMaMessageRecord.setSuccessFlag(String.valueOf(Constants.NUM_ZERO));
                logger.error("\n发送小程序消息失败\n发送信息:{}\nerrcode:{}\nerrorMsg:{}\n异常信息:",JSON.toJSONString(pushVo), errorCode,errorMsg,e);
            }catch (Exception e) {
                logger.error("\n发送小程序消息失败\n发送信息:{}\n异常信息:{}",JSON.toJSONString(pushVo),e);
                sysWxMaMessageRecord.setErrmsg(e.getMessage());
                sysWxMaMessageRecord.setSuccessFlag(String.valueOf(Constants.NUM_ZERO));
            }
            try {
                sysWxMaMessageRecord.setCreateBy(SecurityUtils.getNickName());
                sysWxMaMessageRecord.setUpdateBy(SecurityUtils.getNickName());
            } catch (Exception e) {
                logger.info("没有登录用户");
            }
            sysWxMaMessageRecord.setCreateTime(DateUtils.getNowDate());
            sysWxMaMessageRecord.setUpdateTime(DateUtils.getNowDate());
            wxMaMessageRecordList.add(sysWxMaMessageRecord);
        }
        if (!CollectionUtils.isEmpty(wxMaMessageRecordList)){
            sysWxMaMessageRecordMapper.batchInsert(wxMaMessageRecordList);
        }
    }

    /**
     * 保存站内信
     * @param pushVo
     * @param clientMessageSettings
     */
    private void saveMessage(PushVo pushVo, SysMessageSettings clientMessageSettings) {
        if (String.valueOf(Constants.NUM_ZERO).equals(clientMessageSettings.getMessageFlag())) {
            return;
        }
        List<SysMessage> sysMessageList=new ArrayList<>();
        for (PushVo.TargetUserInfo targetUserInfo : pushVo.getTargetUserInfoList()) {
            if (targetUserInfo.getUserId()==null||!targetUserInfo.getMessageTypeList().contains(MessageType.NOTICE)){
                continue;
            }
            SysMessage sysMessage = SysMessage.builder().title(pushVo.getTemplateEnum().getTitle())
                    .type(targetUserInfo.getMessageType().getCode())
                    .content(clientMessageSettings.getTemplateContent())
                    .receiverId(targetUserInfo.getUserId())
                    .sender(pushVo.getSenderId()).build();
            try {
                sysMessage.setCreateBy(SecurityUtils.getNickName());
                sysMessage.setUpdateBy(SecurityUtils.getNickName());
            } catch (Exception e) {
                logger.info("没有登录用户");
            }
            sysMessage.setCreateTime(DateUtils.getNowDate());
            sysMessage.setUpdateTime(DateUtils.getNowDate());
            sysMessageList.add(sysMessage);
        }
        if (!CollectionUtils.isEmpty(sysMessageList)){
            sysMessageMapper.batchInsert(sysMessageList);
        }
    }
}
