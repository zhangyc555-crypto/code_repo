package com.soft863.common.utils.weixin.cp;

import cn.binarywang.wx.miniapp.api.WxMaService;
import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.common.config.weixin.ma.WxMaProperties;
import com.soft863.common.enums.WeiXinMpType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import me.chanjar.weixin.common.error.WxErrorException;
import org.springframework.stereotype.Component;

import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/3/10 16:32
 * @Description 企业微信工具类
 */
@Component
@Slf4j
@AllArgsConstructor
@Data
public class WxMaUtil {
    private final WxMaProperties properties;

    private final WxMaService wxMaService;

    public void sendSubscribeMsg(List<WxMaSubscribeMessage.MsgData> dataList, String templateId, String openId, WeiXinMpType weiXinMpType) throws WxErrorException {
        WxMaProperties.Config config;
        if (weiXinMpType == null) {
            return;
        }
        switch (weiXinMpType) {
            case CLIENT:
                config = properties.getConfigs().get(0);
                break;
            case SERVER:
                config = properties.getConfigs().get(1);
                break;
            default:
                return;
        }
        if (!wxMaService.switchover(config.getAppid())) {
            throw new IllegalArgumentException(String.format("未找到对应appid=[%s]的配置，请核实！", config.getAppid()));
        }
        wxMaService.getMsgService().sendSubscribeMsg(WxMaSubscribeMessage.builder()
                .toUser(openId)
                .data(dataList)
                .templateId(templateId)
                .build());
    }

}
