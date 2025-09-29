package com.soft863.common.enums;

/**
 * 微信小程序类型
 *
 * @author sys
 */
public enum WeiXinMpType {
    /**
     * 客户小程序
     */
   CLIENT("1"),

    /**
     * 服务小程序
     */
    SERVER("2"),
    ;

    private final String code;

    WeiXinMpType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
