package com.soft863.common.enums;

/**
 * 退货申请状态枚举
 *
 * @author sys
 */
public enum OrderReturnStatusEnum {
    DEFAULT("T", "默认"),
    TO_BE_PROCESSED("0", "待处理"),
    BEING_RETURNED("1", "退货中"),
    COMPLETED("2", "已完成"),
    HAS_REJECT("3", "已拒绝"),
    ;

    private final String code;
    private final String desc;

    OrderReturnStatusEnum(String code, String desc) {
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
