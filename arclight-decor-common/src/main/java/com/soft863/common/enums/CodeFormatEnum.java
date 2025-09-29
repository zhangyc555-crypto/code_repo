package com.soft863.common.enums;

/**
 * 编号生成格式
 *
 * @author sys
 */
public enum CodeFormatEnum {
    /**
     * 量房预约编号 A+年月日时+用户id后4位+2位流水号
     */
    APPOINT_NO("A%s%04d%02d"),
    /**
     * 设计师案例编号 DC+年月日+5位流水号
     */
    ARCHITECT_CASE_NO("DC%s%05d"),
    /**
     * 管家案例编号 PC+年月日+5位流水号
     */
    MAJORDOMO_CASE_NO("PC%s%05d"),
    /**
     * 团队师案例编号 TC+年月日+5位流水号
     */
    TEAM_CASE_NO("TC%s%05d"),
    /**
     * 辅材编号 AM+9位流水号
     */
    AUXILIARY_MATERIAL_NO("AM%09d"),
    /**
     * 商品编号 MM+9位流水号
     */
    PRODUCT_NO("MM%09d"),
    /**
     * 订单编号 [时间戳10位(年月日时)][用户ID后4位][2位流水号]
     */
    ORDER_NO("%s%04d%03d"),
    ;

    private final String code;

    CodeFormatEnum(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

}
