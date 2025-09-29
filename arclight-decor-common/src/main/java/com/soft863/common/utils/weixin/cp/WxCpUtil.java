package com.soft863.common.utils.weixin.cp;

import com.soft863.common.config.weixin.cp.WxCpConfiguration;
import com.soft863.common.config.weixin.cp.WxCpProperties;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.StringUtils;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import me.chanjar.weixin.cp.api.WxCpService;
import me.chanjar.weixin.cp.bean.message.WxCpMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @Author tianyakun
 * @Date 2025/3/10 16:32
 * @Description 企业微信工具类
 */
@Component
@Slf4j
public class WxCpUtil {
    @Autowired
    private WxCpProperties properties;

    /**
     * 发送企业微信文本消息
     * @param content
     * @param mobile
     */
    public void sendTextMessage( String content, String mobile) {
        WxCpProperties.AppConfig appConfig = properties.getAppConfigs().get(0);
        Integer agentId = appConfig.getAgentId();
        WxCpService cpService = WxCpConfiguration.getCpService(appConfig.getCorpId(), agentId);
        try {
            String userId = StringUtils.isBlank(mobile)?null:cpService.getUserService().getUserId(mobile);
            WxCpMessage wxCpMessage = WxCpMessage
                    .TEXT()
                    // 企业号应用ID
                    .agentId(agentId)
                    //非必填，UserID列表（消息接收者，多个接收者用‘|’分隔）。特殊情况：指定为@all，则向关注该企业应用的全部成员发送
                    .toUser(StringUtils.isBlank(userId)? "@all":userId)
                    //非必填，PartyID列表，多个接受者用‘|’分隔。当touser为@all时忽略本参数
                    .toParty(null)
                    //非必填，TagID列表，多个接受者用‘|’分隔。当touser为@all时忽略本参数
                    .toTag(null)
                    .content(content)
                    .build();
            cpService.getMessageService().send(wxCpMessage);
        } catch (WxErrorException e) {
            log.error(e.getMessage(), e);
            throw new ServiceException("发送消息失败,"+e.getMessage());
        }
    }

}
