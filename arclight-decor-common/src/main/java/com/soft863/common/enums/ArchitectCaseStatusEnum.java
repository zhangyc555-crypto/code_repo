package com.soft863.common.enums;

/**
 * 设计师案例状态枚举
 *
 * @author sys
 */
public enum ArchitectCaseStatusEnum {
    NOT_SUBMITTED("0", "未提交"),
    TO_AUDIT("1", "待审核"),
    AUDIT_PASS("2", "审核通过"),
    AUDIT_REJECT("3", "审核不通过"),
    ;

    private final String code;
    private final String desc;

    ArchitectCaseStatusEnum(String code, String info) {
        this.code = code;
        this.desc = info;
    }

    public String getCode() {
        return code;
    }

    public String getDesc() {
        return desc;
    }
}
