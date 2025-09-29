package com.soft863.common.enums;

/**
 * 订单来源枚举
 *
 * @author sys
 */
public enum OrderSourceEnum {
    CLIENT("1", "客户下单"),
    PLATFORM("2", "平台下单"),
    LEADER_ADD("3", "团队负责人增材"),
    ;

    private final String code;
    private final String desc;

    OrderSourceEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static String getDesc(String code) {
        for (OrderSourceEnum orderSourceEnum : OrderSourceEnum.values()) {
            if (orderSourceEnum.getCode().equals(code)) {
                return orderSourceEnum.getDesc();
            }
        }
        return null;
    }
}
