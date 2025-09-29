package com.soft863.common.enums;

/**
 * 退货状态(用于客户小程序我的订单获取退货中/已退货订单)
 *
 * @author sys
 */
public enum OrderReturnStateEnum {
    BEING_RETURNED("1", "退货中"),
    COMPLETED("2", "已退货"),
    ;

    private final String code;
    private final String desc;

    OrderReturnStateEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static OrderReturnStateEnum getByCode(String code) {
        for (OrderReturnStateEnum orderReturnStateEnum : OrderReturnStateEnum.values()) {
            if (orderReturnStateEnum.getCode().equals(code)) {
                return orderReturnStateEnum;
            }
        }
        return null;
    }
}
