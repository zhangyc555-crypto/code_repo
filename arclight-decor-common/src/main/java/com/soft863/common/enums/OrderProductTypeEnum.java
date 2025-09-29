package com.soft863.common.enums;

/**
 * 订单商品类型枚举
 *
 * @author sys
 */
public enum OrderProductTypeEnum {
    PRODUCT("1", "商品"),
    AUXILIARY_MATERIAL("2", "辅材"),
    ;

    private final String code;
    private final String desc;

    OrderProductTypeEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
