package com.soft863.common.enums;

/**
 * 辅材/商品状态枚举
 *
 * @author sys
 */
public enum AuxiliaryMaterialStatusEnum {
    ENABLE("1", "启用"),
    DISABLE("0", "停用"),
    ;

    private final String code;
    private final String desc;

    AuxiliaryMaterialStatusEnum(String code, String info) {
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
