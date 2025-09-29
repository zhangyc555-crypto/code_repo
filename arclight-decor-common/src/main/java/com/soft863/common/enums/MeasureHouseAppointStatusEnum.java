package com.soft863.common.enums;

/**
 * 量房预约状态枚举
 *
 * @author sys
 */
public enum MeasureHouseAppointStatusEnum {
    NOT_START("0", "未量房"),
    UNDER_WAY("1", "进行中"),
    HAS_MEASURE("2", "已量房"),
    HAS_CANCEL("3", "已取消"),
    ;

    private final String code;
    private final String desc;

    MeasureHouseAppointStatusEnum(String code, String info) {
        this.code = code;
        this.desc = info;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public static String getDesc(String code) {
        for (MeasureHouseAppointStatusEnum e : MeasureHouseAppointStatusEnum.values()) {
            if (e.getCode().equals(code)) {
                return e.getDesc();
            }
        }
        return null;
    }
}
