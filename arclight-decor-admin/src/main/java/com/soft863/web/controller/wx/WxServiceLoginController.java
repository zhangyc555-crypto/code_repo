package com.soft863.web.controller.wx;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.controller.BaseController;
import com.soft863.common.core.domain.AjaxResult;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.wx.service.IWxLoginService;
import com.soft863.system.service.ISysUserService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.Date;
import java.util.Map;

/**
 * 微信小程序_授权登录Controller
 *
 * @author soft863
 * @date 2025-03-20
 */
@RestController
@Api(tags = "wx_授权登录（服务人员端）")
@RequestMapping("/wx/serviceAccredit")
public class WxServiceLoginController extends BaseController
{
    @Value("${wxService.appid}")
    private String appId;

    @Value("${wxService.secret}")
    private String secret;

    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWxLoginService loginService;

    /**
     * 授权登录
     * @return
     */
    @ApiOperation("小程序授权登录_获取openId等信息")
    @GetMapping("/getCompareCode")
    public AjaxResult getCompareCode(@RequestParam(name = "code") String code) throws Exception {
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

    /**获取客户手机等信息**/
    @ApiOperation("小程序获取客户手机等信息")
    @GetMapping("/getClientPhone")
    public AjaxResult getClientPhone(@RequestParam(name = "code") String code,
                                     @RequestParam(name = "openId") String openId) throws Exception {
        /**根据openId获取用户信息**/
        SysUser user = userService.getUserByOpenId(openId);
        if(user != null){
            return AjaxResult.success(user.getPhonenumber());
        }
        Date date = new Date();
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
        /**判断该手机号是否已经存在**/
        SysUser addUser = userService.selectUserByUserName(phone);
        if(addUser != null){
            return AjaxResult.error(phone+",该手机号已被使用！");
        }
        /**新增小程序服务人员信息信息**/
        SysUser sysUser = new SysUser();
        sysUser.setUserName(phone);
        sysUser.setPassword(SecurityUtils.encryptPassword(phone.substring(phone.length()-6)));
        sysUser.setNickName(phone);
        sysUser.setPhonenumber(phone);
        sysUser.setUserType("02");
        sysUser.setOpenId(openId);
        sysUser.setCreateBy("admin");
        sysUser.setCreateTime(date);
        sysUser.setUpdateTime(date);
        sysUser.setUpdateBy("admin");
        userService.insertUser(sysUser);
        return AjaxResult.success(phone);
    }

    /**快速获取手机号**/
    private String parsePhoneResponse(String responseJson) throws Exception {
            JsonNode root = new ObjectMapper().readTree(responseJson);
            JsonNode phoneInfo = root.path("phone_info");
            return phoneInfo.path("phoneNumber").asText();
    }

    /**判断服务人员是否存在**/
    @ApiOperation("根据openId获取服务人员信息")
    @GetMapping("/getUserInfo")
    public AjaxResult getUserInfo(@RequestParam(name = "openId") String openId){
        return AjaxResult.success(userService.getUserByOpenId(openId));
    }

    @ApiOperation("获取服务人员token")
    @GetMapping("/getUserToken")
    public AjaxResult getUserToken(@RequestParam(name = "openId") String openId){
        //获取token
        String token = loginService.wxLogin(openId,"0");
        AjaxResult ajax = AjaxResult.success();
        ajax.put(Constants.TOKEN, token);
        return ajax;
    }
}
