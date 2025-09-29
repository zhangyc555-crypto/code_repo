package com.soft863.common.utils.weixin.cp;

import cn.hutool.http.HttpRequest;
import com.alibaba.fastjson2.JSONObject;
import com.soft863.common.config.weixin.cp.WxCpProperties;
import lombok.extern.slf4j.Slf4j;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import com.alibaba.fastjson2.JSON;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

@Component
@Slf4j
public class WxSendMessageUtil {

    /**
     * 微信小程序发送消息
     * @param baseUrl
     * @param map
     * @param openId
     * @param templateId
     */
    public void sendWxMessage(String baseUrl, Map<String, Object> map, String openId, String templateId) {
        //填写资料，对应到对应的数据上
        Map<String, Object> params = new HashMap();
        params.put("template_id", templateId);
        params.put("page", "null");
        params.put("touser", openId);
        params.put("data", map);
        params.put("miniprogram_state", "FORMAL");
        params.put("lang", "ZH_CN");
        String res = HttpRequest.post(baseUrl).body(JSON.toJSONString(params), null).execute().body();
        log.info("小程序推送结果={}", res);
    }

    //创建会话请求URL
    private final static String CREATE_SESSION_URL = "https://qyapi.weixin.qq.com/cgi-bin/message/send?access_token=";
    //获取访问权限码URL
    private final static String ACCESS_TOKEN_URL = "https://qyapi.weixin.qq.com/cgi-bin/gettoken";
    @Autowired
    private WxCpProperties wxCpProperties;

    /**
     * 企业微信发送消息
     * @param toUser
     * @param content
     * @param ACCESS_TOKEN
     */
    public void sendWeChatMessage(String toUser, String content, String ACCESS_TOKEN) {
        //请求串
        String url = CREATE_SESSION_URL + ACCESS_TOKEN;
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("touser", toUser);
        jsonObject.put("toparty", "@all");
        jsonObject.put("totag", "@all");
        jsonObject.put("msgtype", "text");
        jsonObject.put("agentid", wxCpProperties.getAppConfigs().get(0).getAgentId());
        JSONObject contentJSon = new JSONObject();
        contentJSon.put("content", content);
        jsonObject.put("text", contentJSon);
        jsonObject.put("safe", 0);
        jsonObject.put("enable_id_trans", 0);
        jsonObject.put("enable_duplicate_check", 0);
        jsonObject.put("duplicate_check_interval", 1800);

        try {
            URL postUrl = new URL(url);
            HttpURLConnection http = (HttpURLConnection) postUrl.openConnection();
            http.setRequestMethod("POST");
            http.setRequestProperty("Content-Type", "application/json;charset=UTF-8");
            http.setDoOutput(true);
            http.setDoInput(true);
            // 连接超时30秒
            System.setProperty("sun.net.client.defaultConnectTimeout", "30000");
            // 读取超时30秒
            System.setProperty("sun.net.client.defaultReadTimeout", "30000");
            http.connect();

            //写入内容
            OutputStream outputStream = http.getOutputStream();
            outputStream.write(jsonObject.toJSONString().getBytes("UTF-8"));
            InputStream inputStream = http.getInputStream();
            int size = inputStream.available();
            byte[] jsonBytes = new byte[size];
            inputStream.read(jsonBytes);
            String result = new String(jsonBytes, "UTF-8");
            JSONObject jsonObject1 = JSONObject.parseObject(result);
            int errcode = jsonObject1.getInteger("errcode");
            if (Objects.equals(42001, errcode)) {
                System.out.println("token 失效");
            }
            if (Objects.equals(0, errcode)) {
                System.out.println("消息发送成功");
            }
            System.out.println("请求返回结果:" + jsonObject1);

            //清空输出流
            outputStream.flush();
            //关闭输出通道
            outputStream.close();
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
        } catch (ProtocolException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //获取access_token
    public String getAccessToken() {
        //访问微信服务器
        String url = ACCESS_TOKEN_URL + "?corpid=" + wxCpProperties.getAppConfigs().get(0).getCorpId() + "&corpsecret=" + wxCpProperties.getAppConfigs().get(0).getSecret();
        try {
            URL getUrl = new URL(url);
            //开启连接，并返回一个URLConnection对象
            HttpURLConnection http = (HttpURLConnection) getUrl.openConnection();
            http.setRequestMethod("GET");
            http.setRequestProperty("Content-Type", "application/x-www-form-urlencoded;charset=UTF-8");
            //将URL连接用于输入和输出，一般输入默认为true，输出默认为false
            http.setDoOutput(true);
            http.setDoInput(true);
            //进行连接，不返回对象
            http.connect();

            //获得输入内容,并将其存储在缓存区
            InputStream inputStream = http.getInputStream();
            int size = inputStream.available();
            byte[] buffer = new byte[size];
            inputStream.read(buffer);
            //将内容转化为JSON代码
            String message = new String(buffer, "UTF-8");
            JSONObject json = JSONObject.parseObject(message);
            return json.getString("access_token");
        } catch (MalformedURLException e) {
            e.printStackTrace();
        } catch (IOException e) {
            e.printStackTrace();
        }

        //返回access_token码
        return null;
    }

    /**根据手机号码获取userId**/
    public String getWeChatUserId(String accessToken,String phone) throws Exception {
        CloseableHttpClient httpClient = HttpClients.createDefault();
        HttpPost httpPost = new HttpPost("https://qyapi.weixin.qq.com/cgi-bin/user/getuserid?access_token="+accessToken);
        // 设置请求头，根据实际接口需求设置
        httpPost.setHeader("Content-Type", "application/json");
        // 设置请求体，根据实际接口需求设置
        String json = "{\n" +
                "    \"mobile\": \""+phone+"\",\n" +
                "}";
        StringEntity entity = new StringEntity(json);
        httpPost.setEntity(entity);
        // 执行请求
        HttpResponse response = httpClient.execute(httpPost);
        // 获取响应内容并处理
        String responseBody = EntityUtils.toString(response.getEntity());
        JSONObject object = JSONObject.parseObject(responseBody);
        String dataStr = JSON.toJSONString(object.get("userid"));
        String userId = dataStr.substring(1,dataStr.length()-1);
        System.out.println("==="+userId);
        return userId;
    }

}
