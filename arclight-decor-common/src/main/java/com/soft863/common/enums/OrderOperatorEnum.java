package com.soft863.common.enums;

/**
 * 订单操作人枚举
 *
 * @author sys
 */
public enum OrderOperatorEnum {
    CLIENT( "用户"),
    SUPPLIER( "供应商"),
    PLATFORM( "平台"),
    ;

    private final String value;

    OrderOperatorEnum(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
