package com.soft863;

import me.chanjar.weixin.common.redis.RedisTemplateWxRedisOps;
import me.chanjar.weixin.common.redis.WxRedisOps;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.data.redis.core.StringRedisTemplate;

/**
 * 启动程序
 *
 * @author sys
 */
@SpringBootApplication(exclude = { DataSourceAutoConfiguration.class })
public class ArclightDecorApplication
{
    public static void main(String[] args)
    {
        // System.setProperty("spring.devtools.restart.enabled", "false");
        SpringApplication.run(ArclightDecorApplication.class, args);
        System.out.println("(♥◠‿◠)ﾉﾞ  启动成功   ლ(´ڡ`ლ)ﾞ");
    }

    @Bean
    public WxRedisOps wxRedisOps(StringRedisTemplate stringRedisTemplate){
        return new RedisTemplateWxRedisOps(stringRedisTemplate);
    }
}
