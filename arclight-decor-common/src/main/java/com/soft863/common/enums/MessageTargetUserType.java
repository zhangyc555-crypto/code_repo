package com.soft863.common.enums;

/**
 * 消息用户类型
 *
 * @author sys
 */
public enum MessageTargetUserType {
    /**
     * 客户
     */
    CLIENT("0"),

    /**
     * 管家
     */
    MAJORDOMO("1"),
    /**
     * 团队负责人
     */
    FOREMAN("2"),
    /**
     * 工人
     */
    WORKER("3"),
    /**
     * 供应商
     */
    SUPPLIER("4"),

    /**
     * 设计师
     */
    ARCHITECT("5"),

    /**
     * 平台运营
     */
    OPERATE("6"),
    ;

    private final String code;

    MessageTargetUserType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }
}
