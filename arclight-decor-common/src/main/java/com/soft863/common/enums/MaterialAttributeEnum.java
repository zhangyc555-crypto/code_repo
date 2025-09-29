package com.soft863.common.enums;

/**
 * 材料属性枚举
 *
 * @author sys
 */
public enum MaterialAttributeEnum {
    PRINCIPAL_MATERIAL("1", "主材"),
    AUXILIARY_MATERIAL("0", "辅材"),
    MANUAL_WORK("2", "人工"),
    ;

    private final String code;
    private final String desc;

    MaterialAttributeEnum(String code, String desc) {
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
