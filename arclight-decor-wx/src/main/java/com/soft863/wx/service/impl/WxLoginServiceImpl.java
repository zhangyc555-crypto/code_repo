package com.soft863.wx.service.impl;

import com.soft863.common.constant.CacheConstants;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.core.domain.model.LoginUser;
import com.soft863.common.core.redis.RedisCache;
import com.soft863.common.utils.ServletUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.ip.AddressUtils;
import com.soft863.common.utils.ip.IpUtils;
import com.soft863.common.utils.uuid.IdUtils;
import com.soft863.system.service.ISysUserService;
import com.soft863.wx.service.IWxClientService;
import com.soft863.wx.service.IWxLoginService;
import eu.bitwalker.useragentutils.UserAgent;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

@Service
public class WxLoginServiceImpl implements IWxLoginService {

    @Autowired
    private ISysUserService userService;
    @Autowired
    private IWxClientService clientService;
    @Autowired
    private RedisCache redisCache;

    private static final Long MILLIS_MINUTE_TWENTY = 20 * 60 * 1000L;
    protected static final long MILLIS_SECOND = 1000;
    protected static final long MILLIS_MINUTE = 60 * MILLIS_SECOND;

    // 令牌秘钥
    @Value("${token.secret}")
    private String secret;

    // 令牌有效期（默认30分钟）
    @Value("${token.expireTime}")
    private int expireTime;

    @Override
    public String wxLogin(String openId,String type) {

        SysUser user = new SysUser();
        //依据openid查询用户信息
        if(type.equals("0")){
            user = userService.getUserByOpenId(openId);
            if(user != null){
                /**被禁用的用户**/
                if(user.getStatus().equals("1")){
                    return "-1";
                }
            }
        }else {
            WxClient client = clientService.selectWxClientByOpenId(openId);
            if(client != null){
                user.setUserName(client.getUserName());
                user.setUserId(client.getId());
                user.setClientId(client.getId());
                user.setNickName(client.getNickName());
                user.setPhonenumber(client.getPhone());
                user.setOpenId(openId);
                /**被禁用的用户**/
                if(client.getStatus().equals("1")){
                    return "-1";
                }
            }
        }
        if(user != null){
            //使得代码通过getLoginUser（）的方法进行全局调用
            LoginUser loginUser = new LoginUser();
            loginUser.setOpenId(openId);
            //假如有的话设置
            loginUser.setUser(user);
            if(StringUtils.isNotNull(user.getClientId())){
                loginUser.setClientId(user.getClientId());
            }
            loginUser.setUserId(user.getUserId());
            // 生成token
            return createToken(loginUser);
        }else {
            return "用户不存在！！！";
        }
    }

    /**
     * 创建令牌
     *
     * @param loginUser 用户信息
     * @return 令牌
     */
    public String createToken(LoginUser loginUser)
    {
        String token = IdUtils.fastUUID();
        loginUser.setToken(token);
        setUserAgent(loginUser);
        refreshToken(loginUser);

        Map<String, Object> claims = new HashMap<>();
        claims.put(Constants.LOGIN_USER_KEY, token);
        claims.put(Constants.JWT_USERNAME, loginUser.getUsername());
        return createToken(claims);
    }

    private String createToken(Map<String, Object> claims)
    {
        String token = Jwts.builder()
                .setClaims(claims)
                .signWith(SignatureAlgorithm.HS512, secret).compact();
        return token;
    }

    /**
     * 设置用户代理信息
     *
     * @param loginUser 登录信息
     */
    public void setUserAgent(LoginUser loginUser)
    {
        UserAgent userAgent = UserAgent.parseUserAgentString(ServletUtils.getRequest().getHeader("User-Agent"));
        String ip = IpUtils.getIpAddr();
        loginUser.setIpaddr(ip);
        loginUser.setLoginLocation(AddressUtils.getRealAddressByIP(ip));
        loginUser.setBrowser(userAgent.getBrowser().getName());
        loginUser.setOs(userAgent.getOperatingSystem().getName());
    }

    /**
     * 刷新令牌有效期
     *
     * @param loginUser 登录信息
     */
    public void refreshToken(LoginUser loginUser)
    {
        loginUser.setLoginTime(System.currentTimeMillis());
        loginUser.setExpireTime(loginUser.getLoginTime() + expireTime * MILLIS_MINUTE);
        // 根据uuid将loginUser缓存
        String userKey = getTokenKey(loginUser.getToken());
        redisCache.setCacheObject(userKey, loginUser, expireTime, TimeUnit.MINUTES);
    }

    private String getTokenKey(String uuid)
    {
        return CacheConstants.LOGIN_TOKEN_KEY + uuid;
    }

}
