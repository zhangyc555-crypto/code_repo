package com.soft863.common.enums;

import java.math.BigDecimal;

/**
 * 面积区间枚举
 *
 * @author sys
 */
public enum AreaRangeEnum {
    BELOW_SIXTY("1", "60㎡以下",BigDecimal.ZERO, new BigDecimal(60) ),
    SIXTY_TO_EIGHTY("2", "60-80㎡", new BigDecimal(60), new BigDecimal(80)),
    EIGHTY_TO_ONE_HUNDRED("3", "80-100㎡", new BigDecimal(80), new BigDecimal(100)),
    ONE_HUNDRED_TO_ONE_HUNDRED_TWENTY("4", "100-120㎡", new BigDecimal(100), new BigDecimal(120)),
    MORE_THAN_ONE_HUNDRED_TWENTY("5", "120㎡以上", new BigDecimal(120), null),
    ;

    private final String code;
    private final String desc;
    private final BigDecimal min;
    private final BigDecimal max;

    AreaRangeEnum(String code, String desc, BigDecimal min, BigDecimal max) {
        this.code = code;
        this.desc = desc;
        this.max = max;
        this.min = min;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }

    public BigDecimal getMax() {
        return max;
    }

    public BigDecimal getMin() {
        return min;
    }

    public static AreaRangeEnum getByCode(String code) {
        for (AreaRangeEnum item : values()) {
            if (item.getCode().equals(code)){
                return item;
            }
        }
        return null;
    }
}
