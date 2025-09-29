package com.soft863.common.enums;

/**
 * 订单状态枚举
 *
 * @author sys
 */
public enum OrderStatusEnum {
    TO_BE_CONFIRM("0", "待确认"),
    TO_UPLOAD_PROOF("1", "待上传付款凭证"),
    TO_PRODUCE("2", "待生产"),
    TO_SENT("3", "待发货"),
    TO_RECEIVE("4", "待收货"),
    TO_INSTALL("5", "待安装"),
    TO_CHECK("6", "待验收"),
    COMPLETED("7", "已完成"),
    CANCELLED("8", "已取消"),
    ;

    private final String code;
    private final String desc;

    OrderStatusEnum(String code, String desc) {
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
