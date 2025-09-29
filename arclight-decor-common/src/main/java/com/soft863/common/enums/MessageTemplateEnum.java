package com.soft863.common.enums;

/**
 * 消息配置模板枚举
 *
 * @author sys
 */
public enum MessageTemplateEnum {
    /**
     * 预约成功通知_客户
     */
    APPOINT_SUCCESS_CLIENT("M00001", "预约成功通知","8YKYOOT0k8fJeeAleVAZq1GStuzSwAkRNkn4UHgZnRs"),
    /**
     * 预约提醒_客户
     */
    APPOINT_REMIND_CLIENT("M00002", "预约提醒","aawOPszAH_EV8zbr-uZANqgvaoYLJVSTN9g0-PD2kKM"),
    /**
     * 预约取消通知_客户
     */
    APPOINT_CANCEL_CLIENT("M00003", "预约取消通知","Z8G7FhSlf3RRdH7k8OaKyzsU_MXcL-30L9ah-oc7qPE"),
    /**
     * 预约量房服务完成通知_客户
     */
    MEASURE_COMPLETE_CLIENT("M00004", "服务完成通知","_XrYbW69KrwTvOBfD_x3K6pbIJDpXCjzJNOOaId6gc8"),
    /**
     * 预约成功通知_设计师
     */
    APPOINT_SUCCESS_ARCHITECT("M00005", "预约成功通知","q6J0uHPl00yXcXPGGh3zfKRORhHaQa6JEsuUpdrIW1E"),
    /**
     * 预约提醒_设计师
     */
    APPOINT_REMIND_ARCHITECT("M00006", "预约提醒","mHlKR4UO-MrQSScgzeJCt2KCkOisJzzYx1QJwBzo8Aw"),
    /**
     * 预约取消通知_设计师
     */
    APPOINT_CANCEL_ARCHITECT("M00007", "预约取消通知","U7V3CriWhbLWSGD22h1AktoqYo_DKhxouTcMa7Pp06o"),
    /**
     * 预约量房服务完成通知_设计师
     */
    MEASURE_COMPLETE_ARCHITECT("M00008", "服务完成通知","zEX2kyZLqOZ5Pn8ISWqW3Sa4aI8xHAEA2BUut59IkQo"),
    /**
     * 项目立项确认通知_客户
     */
    PROJECT_CONFIRM_CLIENT("M00009", "项目立项确认通知","x-YzSOeaYK_9HsmhF-wVuGGcbB0I4a8-Oee782giKMM"),
    /**
     * 项目立项确认通知_服务端
     */
    PROJECT_CONFIRM_CLIENT_Service("M00009", "项目立项确认通知","3QX4WqsWrfdfLnMQHe0ahQwZLo7wEUDRoQmRnDYEJQE"),

    /**
     * 邀请加入装修项目提醒_管家
     */
    INVITE_JOIN_PROJECT_MAJORDOMO("M00010", "邀请加入装修项目提醒","N4A7vnoL14Q_S-dn5bgWHGsrF0gXlNvgGp3e71MvDj8"),
    /**
     * 邀请加入装修项目提醒_团队
     */
    INVITE_JOIN_PROJECT_TEAM("M00011", "邀请加入装修项目提醒","N4A7vnoL14Q_S-dn5bgWHGsrF0gXlNvgGp3e71MvDj8"),
    /**
     * 项目开工日期确认通知
     */
    PROJECT_COMMENCEMENT_DATE_CONFIRM("M00012", "项目开工日期确认通知",""),
    /**
     * 项目施工排期确认通知
     */
    PROJECT_SCHEDULE_CONFIRM("M00013", "项目施工排期确认通知",""),
    /**
     * 装修阶段提醒_客户端
     */
    FITMENT_STAGE_REMIND("M00014", "装修阶段提醒","3zr4qV-kYqxPTE0RkPhIbbuXv9FaIY2jovnwHFhwlj4"),
    /**
     * 装修阶段提醒_服务端
     */
    FITMENT_STAGE_REMIND_Service("M00014", "装修阶段提醒","3zr4qV-kYqxPTE0RkPhIbbuXv9FaIY2jovnwHFhwlj4"),

    /**
     * 施工进度提醒_客户端
     */
    CONSTRUCTION_PROGRESS("M00015", "施工进度提醒","82VjN3Mrtf_FwyjnHon0yEdpNWNDHShHZKS-BifdcYI"),
    /**
     * 施工进度提醒_服务端
     */
    CONSTRUCTION_PROGRESS_Service("M00015", "施工进度提醒","82VjN3Mrtf_FwyjnHon0yEdpNWNDHShHZKS-BifdcYI"),

    /**
     * 延期申请待审批通知
     */
    POSTPONE_APPLY_TO_AUDIT("M00016", "待审批通知",""),
    /**
     * 延期申请审核结果通知
     */
    POSTPONE_APPLY_AUDIT_RESULT("M00017", "审核结果通知",""),
    /**
     * 增材申请待审批通知
     */
    ADD_MATERIALS_APPLY_TO_AUDIT("M00018", "待审批通知",""),
    /**
     * 增材申请审核结果通知
     */
    ADD_MATERIALS_APPLY_AUDIT_RESULT("M00019", "审核结果通知",""),
    /**
     * 反馈受理通知_客户端
     */
    FEEDBACK_DISPOSE("M00020", "反馈受理通知","1cA1j7XLlBV-ayxiox8FS8fgiEMgfCRURaD1bnxCt1M"),
    /**
     * 反馈受理通知_服务端
     */
    FEEDBACK_DISPOSE_Service("M00020", "反馈受理通知","qabIuHMQcUlUgb5uiF3pYhixTBdV6HRXEpXD-e6q1mQ"),
    /**
     * 验收申请待审批通知_客户端
     */
    PROJECT_CHECK_APPLY_TO_AUDIT("M00021", "待审批通知","MmUp3msE2lkweyMRUv4N0pO8ehvu18TkzFInL9z08B0-k-O2rQGhk"),
    /**
     * 验收申请待审批通知_服务端
     */
    PROJECT_CHECK_APPLY_TO_AUDIT_Service("M00021", "待审批通知","FAmGNIbOU0q7phlbl0Orwc5RQeSgIQK76ef-O2rQGhk"),

    /**
     * 验收申请审核结果通知_客户端
     */
    PROJECT_CHECK_APPLY_AUDIT_RESULT("M00022", "审核结果通知","p7FdSmTnp4nqK2sXnNoiI6bVtlwUKAqRd8ioHRo4z-k"),

    /**
     * 验收申请审核结果通知_服务端
     */
    PROJECT_CHECK_APPLY_AUDIT_RESULT_Service("M00022", "审核结果通知","n6d72miAeK9GmW0gwLUqnPjC2i2Uj7T1IN8ECSNYOoM"),
    /**
     * 施工评价完成通知_客户端
     */
    BUILD_EVALUATE("M00023", "评价完成通知","OqKRlACSFUcE9Xl64cFkxhfL7kRJXURZsdbQojr0ZjU"),
    /**
     * 施工评价完成通知_服务端
     */
    BUILD_EVALUATE_Service("M00023", "评价完成通知","oBC5vnJInrn9zP-vK9I844P5rhYV7P-8rXAlkek1xq0"),
    /**
     * 新订单提醒
     */
    NEW_ORDER_REMIND("M00024", "新订单提醒","dw4KOfUGXTGJ2jTWt29G8nNEXGf4DJNMEqGEt_WbHYg"),
    /**
     * 订单确认通知
     */
    ORDER_CONFIRM("M00025", "订单确认通知","QUT3vUdcPvQaIYPmH-4LnvBBwwGt6bZq1nd55qJacVM"),
    /**
     * 订单取消通知
     */
    ORDER_CANCEL("M00026", "订单取消通知","E-2iO8HcgrJw56icOz5JEcBuXWMyw2BEx-urAYYHQP4"),
    /**
     * 库存预警通知
     */
    INVENTORY_WARNING("M00027", "库存预警通知",null),
    /**
     * 供应商资质审核提醒
     */
    SUPPLIER_AUDIT("M00028", "供应商资质审核提醒",null),
    /**
     * 供应商资质审核提醒
     */
    PROJECT_CREATE("M00029", "项目创建提醒",null),
    /**
     * 设计师案例审核提醒
     */
    ARCHITECT_CASE_AUDIT("M00030", "设计师案例审核提醒",null),
    /**
     * 辅材新增提醒
     */
    AUXILIARY_MATERIAL_ADD("M00031", "辅材新增提醒",null),
    /**
     * 辅材变更提醒
     */
    AUXILIARY_MATERIAL_UPDATE("M00032", "辅材变更提醒",null),
    /**
     * 商品新增提醒
     */
    PRODUCT_ADD("M00033", "商品新增提醒",null),
    /**
     * 商品变更提醒
     */
    PRODUCT_UPDATE("M00034", "商品变更提醒",null),
    /**
     * 辅材订单提醒
     */
    AUXILIARY_MATERIAL_ORDER("M00035", "辅材订单提醒",null),
    /**
     * 商品订单提醒
     */
    PRODUCT_ORDER("M00036", "商品订单提醒",null),
    ;
    /**
     * 编码
     */
    private final String code;
    /**
     * 标题
     */
    private final String title;
    /**
     * 模板id
     */
    private final String templateId;

    MessageTemplateEnum(String code, String title, String templateId) {
        this.code = code;
        this.title = title;
        this.templateId = templateId;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getTemplateId() {
        return templateId;
    }
}
