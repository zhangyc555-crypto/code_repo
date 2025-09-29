package com.soft863.web.controller.wx;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.soft863.common.config.weixin.ma.WxMaProperties;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.utils.weixin.cp.WxSendMessageUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 微信小程序_消息发送Controller
 *
 * @author soft863
 * @date 2025-04-12
 */
@RestController
@Api(tags = "wx_小程序端消息发送")
@RequestMapping("/wx/sendMessage")
public class WxSendMessageController extends BaseController
{
    @Autowired
    private WxMaProperties properties;

    @Autowired
    private WxSendMessageUtil sendMessageUtil;

    @ApiOperation(value = "手动消息发送(type:0客户端、1服务端)")
    @PostMapping("/getEntranceWarnList")
    public AjaxResult sendMessageCustomer(@RequestParam("openId") String openId,
                                          @RequestParam("type") String type) throws IOException {
        /**模版id**/
        String templateId = "x-YzSOeaYK_9HsmhF-wVuGGcbB0I4a8-Oee782giKMM";
        /**获取token**/
        String token;
        /**客户端小程序token**/
        String grantType = "client_credential";
        /**步骤1、小程序授权AccessToken**/
        CloseableHttpClient httpClient = HttpClients.createDefault();
        /**小程序授权AccessToken**/
        HttpGet httpGet;
        /**客户端**/
        if(type.equals("0")){
            httpGet = new HttpGet("https://api.weixin.qq.com/cgi-bin/token?appid="
                    +properties.getConfigs().get(0).getAppid()+"&secret="+properties.getConfigs().get(0).getSecret()+"&grant_type="+grantType);
        }else {
            /**服务人员端**/
            httpGet = new HttpGet("https://api.weixin.qq.com/cgi-bin/token?appid="
                    +properties.getConfigs().get(1).getAppid()+"&secret="+properties.getConfigs().get(1).getSecret()+"&grant_type="+grantType);
        }
        HttpResponse res = httpClient.execute(httpGet);
        /**调用返回的结果**/
        String result = EntityUtils.toString(res.getEntity());
        System.err.println("微信API返回的结果"+result);
        /**执行请求**/
        HttpResponse response = httpClient.execute(httpGet);
        /**获取响应内容并处理**/
        String responseBody = EntityUtils.toString(response.getEntity());
        /**数据转换获取token**/
        JSONObject object = JSONObject.parseObject(responseBody);
        String dataStr = JSON.toJSONString(object.get("access_token"));
        /**截取token字符串**/
        token = dataStr.substring(1,dataStr.length()-1);
        /**发送消息url**/
        String url = "https://api.weixin.qq.com/cgi-bin/message/subscribe/send?access_token=" + token;
        /**获取需要传递的信息**/
        Map<String, Object> map = new HashMap<>();
        map.put("标题","项目立项通知");
        map.put("thing2","1111");
        map.put("thing3","1111");
        map.put("thing4","1111");
        map.put("time5",new Date());
        /**发送消息**/
        sendMessageUtil.sendWxMessage(url,map,openId,templateId);
        return AjaxResult.success();
    }

}
