package com.soft863.common.enums;

/**
 * 订单操作枚举
 *
 * @author sys
 */
public enum OrderOperateDescEnum {
    CLIENT_SUBMIT( "1","顾客提交订单"),
    PLATFORM_SUBMIT( "2","平台提交订单"),
    SUPPLIER_CONFIRM( "3","商家确认订单"),
    CLIENT_CANCEL( "4","顾客取消订单"),
    SUPPLIER_CANCEL( "5","商家取消订单"),
    CLIENT_PAY( "6","客户上传付款凭证"),
    SUPPLIER_PRODUCE( "7","商家上传生产凭证"),
    SUPPLIER_SENT( "8","商家确认发货"),
    CLIENT_CONFIRM_RECEIPT( "9","顾客确认收货"),
    SUPPLIER_HAS_DELIVERY( "10","商家上传送货凭证"),
    SUPPLIER_HAS_INSTALL( "11","商家上传安装凭证"),
    SUPPLIER_APPLY_CLIENT_CHECK("12", "商家上传验收凭证"),
    CLIENT_CHECK( "13","顾客验收通过"),
    CLIENT_REJECT_CHECK( "14","顾客验收拒绝"),
    CLIENT_APPLY_RETURN( "15","顾客申请退货"),
    SUPPLIER_CONFIRM_RETURN( "16","商家确认退货"),
    SUPPLIER_REJECT_RETURN( "17","商家拒绝退货"),
    SUPPLIER_CONFIRM_RECEIPT( "18","商家确认收货"),
    SYS_AUTOMATIC_DELIVERY( "19","系统自动确认收货"),
    ;

    private final String code;
    private final String value;

    OrderOperateDescEnum(String code, String value) {
        this.value = value;
        this.code = code;
    }

    public String getValue() {
        return value;
    }

    public String getCode() {
        return code;
    }
}
