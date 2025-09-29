package com.soft863.quartz.task;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.alibaba.fastjson2.JSON;
import com.soft863.biz.domain.BizMeasureHouseAppoint;
import com.soft863.biz.mapper.BizMeasureHouseAppointMapper;
import com.soft863.biz.mapper.WxClientAddressMapper;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.enums.*;
import com.soft863.common.utils.DateUtils;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.mapper.SysUserMapper;
import com.soft863.system.service.IPush;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/4/16 10:28
 * @Description 量房预约任务调度
 */
@Component("measureHouseAppointTask")
public class MeasureHouseAppointTask {

    private static final Logger logger = LoggerFactory.getLogger(MeasureHouseAppointTask.class);


    @Resource
    private BizMeasureHouseAppointMapper bizMeasureHouseAppointMapper;

    @Resource
    private SysUserMapper sysUserMapper;
    @Resource
    private WxClientAddressMapper wxClientAddressMapper;

    @Autowired
    private IPush push;

    /**
     * 量房预约提醒定时任务
     * 每天上午8:00执行
     * cron表达式:0 0 8 * * ?
     */
    public void appointRemindClient(){
        logger.info("量房预约提醒开始执行");
        //查询需要发送提醒消息的预约记录(取量房时间为当天的)
        BizMeasureHouseAppoint measureHouseAppoint=new BizMeasureHouseAppoint();
        measureHouseAppoint.setAppointDate(LocalDate.now());
        measureHouseAppoint.setStatus(MeasureHouseAppointStatusEnum.NOT_START.getCode());
        List<BizMeasureHouseAppoint> houseAppointList = bizMeasureHouseAppointMapper.selectBizMeasureHouseAppointList(measureHouseAppoint);
        if (CollectionUtils.isEmpty(houseAppointList)){
            logger.info("量房预约提醒执行完成");
            return;
        }
        for (BizMeasureHouseAppoint bizMeasureHouseAppoint : houseAppointList) {
            logger.info("开始执行发送消息\n量房预约编号:{}",bizMeasureHouseAppoint.getAppointNo());
            //发送消息
            try {
                msgPush(bizMeasureHouseAppoint);
            } catch (Exception e) {
                logger.error("量房预约成功后发送消息失败,预约信息:{}", JSON.toJSONString(bizMeasureHouseAppoint), e);
            }
        }
        logger.info("量房预约提醒执行完成");
    }

    /**
     * 发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给设计师保存站内消息,发送小程序消息
     *
     * @param bizMeasureHouseAppoint
     */
    private void msgPush(BizMeasureHouseAppoint bizMeasureHouseAppoint) {
        SysUser architectUser = sysUserMapper.selectUserByUserId(bizMeasureHouseAppoint.getArchitectUserId());
        WxClient wxClient = wxClientAddressMapper.selectClientByClientId(bizMeasureHouseAppoint.getClientId());
        msgPushToClient(bizMeasureHouseAppoint,architectUser,wxClient);
        msgPushToArchitect(bizMeasureHouseAppoint,architectUser,wxClient);
    }

    /**
     * 给客户发信息
     * @param bizMeasureHouseAppoint
     */
    private void msgPushToClient(BizMeasureHouseAppoint bizMeasureHouseAppoint, SysUser architectUser, WxClient wxClient) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.APPOINT_REMIND_CLIENT).senderId(bizMeasureHouseAppoint.getClientId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("name1", architectUser.getNickName())
                , new WxMaSubscribeMessage.MsgData("time10", String.format("%s %s-%s", bizMeasureHouseAppoint.getAppointDate().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD))
                        , bizMeasureHouseAppoint.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")), bizMeasureHouseAppoint.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm"))))
                , new WxMaSubscribeMessage.MsgData("thing12", bizMeasureHouseAppoint.getLayoutName())
                , new WxMaSubscribeMessage.MsgData("phone_number",architectUser.getPhonenumber())
                , new WxMaSubscribeMessage.MsgData("thing11", bizMeasureHouseAppoint.getAddress())
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(wxClient.getOpenId(), wxClient.getId(), wxClient.getPhone(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.NOTICE,MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        push.push(pushVo);
    }

    /**
     * 给设计师发信息
     * @param bizMeasureHouseAppoint
     */
    private void msgPushToArchitect(BizMeasureHouseAppoint bizMeasureHouseAppoint,SysUser architectUser,WxClient wxClient) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.APPOINT_REMIND_ARCHITECT).senderId(bizMeasureHouseAppoint.getClientId())
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("name1", wxClient.getNickName())
                , new WxMaSubscribeMessage.MsgData("time10", String.format("%s %s-%s", bizMeasureHouseAppoint.getAppointDate().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD))
                        , bizMeasureHouseAppoint.getStartTime().format(DateTimeFormatter.ofPattern("HH:mm")), bizMeasureHouseAppoint.getEndTime().format(DateTimeFormatter.ofPattern("HH:mm"))))
                , new WxMaSubscribeMessage.MsgData("thing12", bizMeasureHouseAppoint.getLayoutName())
                , new WxMaSubscribeMessage.MsgData("phone_number14",wxClient.getPhone())
                , new WxMaSubscribeMessage.MsgData("thing11", bizMeasureHouseAppoint.getAddress())
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(architectUser.getOpenId(), architectUser.getUserId(), architectUser.getPhonenumber(), WeiXinMpType.SERVER, MessageTargetUserType.ARCHITECT, Arrays.asList(MessageType.NOTICE,MessageType.MINI_APP_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        push.push(pushVo);
    }
}
