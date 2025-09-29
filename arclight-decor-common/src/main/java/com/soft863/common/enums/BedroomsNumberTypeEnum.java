package com.soft863.common.enums;

/**
 * 卧室数量枚举
 *
 * @author sys
 */
public enum BedroomsNumberTypeEnum {
    ONE("1",1, "一居"),
    TWO("2",2, "二居"),
    THREE("3",3, "三居"),
    FOUR("4",4, "四居及以上"),
    ;

    private final String code;
    private final Integer number;
    private final String desc;

    BedroomsNumberTypeEnum(String code, Integer number, String desc) {
        this.code = code;
        this.number = number;
        this.desc = desc;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public Integer getNumber() {
        return number;
    }

    public static BedroomsNumberTypeEnum getByCode(String code) {
        for (BedroomsNumberTypeEnum item : BedroomsNumberTypeEnum.values()) {
            if (item.getCode().equals(code)) {
                return item;
            }
        }
        return null;
    }
}
