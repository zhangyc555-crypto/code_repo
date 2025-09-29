package com.soft863.web.controller.wx;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.soft863.common.config.weixin.ma.WxMaProperties;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.wx.service.IWxClientService;
import com.soft863.wx.service.IWxLoginService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Map;


/**
 * 微信小程序_授权登录Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "wx_授权登录（客户端）")
@RequestMapping("/wx/accredit")
public class WxAccreditLoginController extends BaseController
{
    @Autowired
    private WxMaProperties properties;
    @Autowired
    private IWxClientService clientService;
    @Autowired
    private IWxLoginService loginService;

    /**
     * 授权登录
     * @return
     */
    @ApiOperation("小程序授权登录_获取openId等信息")
    @GetMapping("/getCompareCode")
    public AjaxResult getCompareCode(@RequestParam(name = "code") String code) throws Exception {
        String appId = properties.getConfigs().get(0).getAppid();
        String secret = properties.getConfigs().get(0).getSecret();
        String grantType = "authorization_code";
        /**前端返回code后执行步骤2，获取小程序信息**/
        CloseableHttpClient httpClient = HttpClients.createDefault();
        /**获取小程序信息**/
        HttpGet httpGet = new HttpGet("https://api.weixin.qq.com/sns/jscode2session?appid="
                +appId+"&secret="+secret+"&js_code="+code+"&grant_type="+grantType);
        HttpResponse res = httpClient.execute(httpGet);
        String result = EntityUtils.toString(res.getEntity());
        System.err.println(result);
        return AjaxResult.success(result);
    }

    /**小程序授权AccessToken**/
//    @ApiModelProperty("小程序授权AccessToken")
//    @GetMapping("/getAccessToken")
//    public AjaxResult getAccessToken() throws Exception {
//        String appId = properties.getConfigs().get(0).getAppid();
//        String secret = properties.getConfigs().get(0).getSecret();
//        String grantType = "client_credential";
//        /**前端返回code后执行步骤2，获取小程序信息**/
//        CloseableHttpClient httpClient = HttpClients.createDefault();
//        /**获取小程序信息**/
//        HttpGet httpGet = new HttpGet("https://api.weixin.qq.com/cgi-bin/token?appid="
//                +appId+"&secret="+secret+"&grant_type="+grantType);
//        HttpResponse res = httpClient.execute(httpGet);
//        /**调用返回的结果**/
//        String result = EntityUtils.toString(res.getEntity());
//        System.err.println("微信API返回的结果"+result);
//        /**执行请求**/
//        HttpResponse response = httpClient.execute(httpGet);
//        /**获取响应内容并处理**/
//        String responseBody = EntityUtils.toString(response.getEntity());
//        /**数据转换获取token**/
//        JSONObject object = JSONObject.parseObject(responseBody);
//        String dataStr = JSON.toJSONString(object.get("access_token"));
//        /**截取token字符串**/
//        String token = dataStr.substring(1,dataStr.length()-1);
//        System.err.println("access_token:"+token);
//        return AjaxResult.success(token);
//    }

    /**获取客户手机等信息**/
    @ApiOperation("小程序获取客户手机等信息")
    @GetMapping("/getClientPhone")
    public AjaxResult getClientPhone(@RequestParam(name = "code") String code,
                                     @RequestParam(name = "openId") String openId) throws Exception {
        /**根据openId获取用户信息**/
        WxClient client = clientService.selectWxClientByOpenId(openId);
        if(client != null){
            return AjaxResult.success(client.getPhone());
        }
        String appId = properties.getConfigs().get(0).getAppid();
        String secret = properties.getConfigs().get(0).getSecret();
        String grantType = "client_credential";
        /**步骤1、小程序授权AccessToken**/
        CloseableHttpClient httpClient = HttpClients.createDefault();
        /**小程序授权AccessToken**/
        HttpGet httpGet = new HttpGet("https://api.weixin.qq.com/cgi-bin/token?appid="
                +appId+"&secret="+secret+"&grant_type="+grantType);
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
        String token = dataStr.substring(1,dataStr.length()-1);

        /**步骤2、小程序获取客户手机等信息**/
        Map<String, String> requestBody = Collections.singletonMap("code", code);
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        HttpEntity<Map<String, String>> entity = new HttpEntity<>(requestBody, headers);

        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> phoneResponse = restTemplate.postForEntity(
                "https://api.weixin.qq.com/wxa/business/getuserphonenumber?access_token=" + token,
                entity,
                String.class
        );
        /**快速获取手机号**/
        String phone = parsePhoneResponse(phoneResponse.getBody());
        /**新增小程序客户信息**/
        WxClient wxClient = new WxClient();
        wxClient.setUserName(phone);
        wxClient.setPhone(phone);
        wxClient.setOpenId(openId);
        clientService.insertWxClient(wxClient);
        return AjaxResult.success(phone);
    }

    /**快速获取手机号**/
    private String parsePhoneResponse(String responseJson) throws Exception {
            JsonNode root = new ObjectMapper().readTree(responseJson);
            JsonNode phoneInfo = root.path("phone_info");
            return phoneInfo.path("phoneNumber").asText();
    }

    /**判断客户是否存在**/
    @ApiOperation("根据openId获取客户信息")
    @GetMapping("/getClientInfo")
    public AjaxResult getClientInfo(@RequestParam(name = "openId") String openId){
        return AjaxResult.success(clientService.selectWxClientByOpenId(openId));
    }

    @ApiOperation("获取客户token")
    @GetMapping("/getClientToken")
    public AjaxResult getClientToken(@RequestParam(name = "openId") String openId){
        //获取token
        String token = loginService.wxLogin(openId,"1");
        if(token != null & token.equals("-1")){
            return AjaxResult.error("该账户已被禁用，无权登录系统！！！");
        }
        AjaxResult ajax = AjaxResult.success();
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }

}
