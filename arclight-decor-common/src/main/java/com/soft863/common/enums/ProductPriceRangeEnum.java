package com.soft863.common.enums;

import java.math.BigDecimal;

/**
 * 价格区间枚举
 *
 * @author sys
 */
public enum ProductPriceRangeEnum {
    BELOW_FIFTY("0", "50元以下",BigDecimal.ZERO, new BigDecimal(50) ),
    FIFTY_TO_ONE_HUNDRED("1", "50-100元", new BigDecimal(50), new BigDecimal(100)),
    ONE_HUNDRED_TO_TWO_HUNDRED("2", "100-200元", new BigDecimal(100), new BigDecimal(200)),
    TWO_HUNDRED_TO_FIVE_HUNDRED("3", "200-500元", new BigDecimal(200), new BigDecimal(500)),
    FIVE_HUNDRED_TO_ONE_THOUSAND("4", "500-1000元", new BigDecimal(500), new BigDecimal(1000)),
    ONE_THOUSAND_TO_THREE_THOUSAND("5", "1000-3000元", new BigDecimal(1000), new BigDecimal(3000)),
    THREE_THOUSAND_TO_FIVE_THOUSAND("6", "3000-5000元", new BigDecimal(3000), new BigDecimal(5000)),
    MORE_THAN_FIVE_THOUSAND("7", "5000元以上", new BigDecimal(5000), null),
    ;

    private final String code;
    private final String desc;
    private final BigDecimal min;
    private final BigDecimal max;

    ProductPriceRangeEnum(String code, String desc, BigDecimal min, BigDecimal max) {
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

    public static ProductPriceRangeEnum getByCode(String code) {
        for (ProductPriceRangeEnum item : values()) {
            if (item.getCode().equals(code)){
                return item;
            }
        }
        return null;
    }
}
