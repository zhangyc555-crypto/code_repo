package com.soft863.system.domain.vo;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.common.enums.MessageTargetUserType;
import com.soft863.common.enums.MessageTemplateEnum;
import com.soft863.common.enums.MessageType;
import com.soft863.common.enums.WeiXinMpType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/4/23 16:08
 * @Description 推送参数
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PushVo {

    /**
     * 模板
     */
    private MessageTemplateEnum templateEnum;

    /**
     * 发送人id
     */
    private Long senderId;


    private String extraContent;

    /**
     * 发送对象信息列表
     */
    private List<TargetUserInfo> targetUserInfoList;

    /**
     * 数据列表
     */
    private List<WxMaSubscribeMessage.MsgData> dataList;



    /**
     * 发送对象信息
     */
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class TargetUserInfo implements Serializable {
        private static final long serialVersionUID = 1L;

        /**
         * 微信openid
         */
        private String openId;

        /**
         * 用户id
         */
        private Long userId;

        /**
         * 企业微信绑定手机号
         */
        private String mobile;

        /**
         * 小程序类型 1:客户小程序 2:服务小程序
         */
        private WeiXinMpType weiXinMpType;

        /**
         * 消息接收人类型 0:客户 1:管家 2:团队负责人 3:工人 4:供应商 5:设计师
         */
        private MessageTargetUserType messageType;

        /**
         * 消息类型列表  站内信 小程序消息 企业微信消息
         */
        private List<MessageType> messageTypeList=new ArrayList<>();
    }
}
