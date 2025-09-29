package com.soft863.common.enums;

/**
 * 地址是否默认枚举
 *
 * @author sys
 */
public enum AddressDefaultEnum {
    DEFAULT("1", "是"),
    NOT_DEFAULT("0", "否"),
    ;

    private final String code;
    private final String desc;

    AddressDefaultEnum(String code, String info) {
        this.code = code;
        this.desc = info;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
