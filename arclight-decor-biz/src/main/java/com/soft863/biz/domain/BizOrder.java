package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

/**
 * 订单对象 biz_order
 *
 * @author tianyakun
 * @date 2025-04-10
 */
@Data
@ApiModel(description = "订单")
public class BizOrder extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("id")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 订单编号
     */
    @Excel(name = "订单编号")
    @ApiModelProperty("订单编号")
    private String orderNo;

    /**
     * 订单状态
     */
    @Excel(name = "订单状态")
    @ApiModelProperty("订单状态 0:待确认,1:待上传付款凭证,2:待生产,3:待发货," +
            "4:待收货,5:待安装,6:待验收,7:已完成,8:已取消")
    private String status;

    /**
     * 用户账号
     */
    @Excel(name = "用户账号")
    @ApiModelProperty("用户账号")
    private String clientUserName;

    /**
     * 订单金额
     */
    @Excel(name = "订单金额")
    @ApiModelProperty("订单金额")
    private BigDecimal orderAmount;

    /**
     * 客户user_id
     */
    @Excel(name = "客户id")
    @ApiModelProperty("客户id")
    private Long clientId;

    /**
     * 客户姓名
     */
    @Excel(name = "客户姓名")
    @ApiModelProperty("客户姓名")
    private String clientNickName;

    /**
     * 订单来源 1:客户下单 2:平台下单
     */
    @Excel(name = "订单来源 1:客户下单 2:平台下单")
    @ApiModelProperty("订单来源 1:客户下单 2:平台下单")
    private String orderSource;

    /**
     * 期望到货日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @Excel(name = "期望到货日期", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty("期望到货日期")
    private Date expectedArrivalDate;

    /**
     * 配送方式
     */
    @Excel(name = "配送方式")
    @ApiModelProperty("配送方式")
    private String deliveryType;

    /**
     * 物流单号
     */
    @Excel(name = "物流单号")
    @ApiModelProperty("物流单号")
    private String trackingNumber;

    /**
     * 收货人手机号
     */
    @Excel(name = "收货人手机号")
    @ApiModelProperty("收货人手机号")
    private String recipientPhone;

    /**
     * 收货人
     */
    @Excel(name = "收货人")
    @ApiModelProperty("收货人")
    private String recipientName;

    /**
     * 收货人性别
     */
    @Excel(name = "收货人性别")
    @ApiModelProperty("收货人性别")
    private String recipientSex;

    /**
     * 收货地址
     */
    @Excel(name = "收货地址")
    @ApiModelProperty("收货地址")
    private String deliveryAddress;

    /**
     * 供应商id
     */
    @Excel(name = "供应商id")
    @ApiModelProperty("供应商id")
    private Long supplierId;

    /**
     * 供应商userId
     */
    @Excel(name = "供应商userId")
    @ApiModelProperty("供应商userId")
    private Long supplierUserId;

    /**
     * 供应商联系电话
     */
    @Excel(name = "供应商联系电话")
    @ApiModelProperty("供应商联系电话")
    private String supplierPhone;

    /**
     * 供应商联系人
     */
    @Excel(name = "供应商联系人")
    @ApiModelProperty("供应商联系人")
    private String supplierContactPerson;

    /**
     * 供应商名称
     */
    @Excel(name = "供应商名称")
    @ApiModelProperty("供应商名称")
    private String supplierName;

    /**
     * 供应商公司地址
     */
    @Excel(name = "供应商公司地址")
    @ApiModelProperty("供应商公司地址")
    private String supplierAddress;

    /**
     * 商品类型 1:商品 2:辅材
     */
    @Excel(name = "商品类型 1:商品 2:辅材")
    @ApiModelProperty("商品类型 1:商品 2:辅材")
    private String productType;


    @ApiModelProperty("商品数量")
    private Long productCount;

    @ApiModelProperty("订单商品列表")
    private List<BizOrderProduct> orderProductList;

    @ApiModelProperty("订单操作记录列表")
    private List<BizOrderOperationRecord> operationRecordList;

    @ApiModelProperty("是否安装 0:否 1:是")
    private String installFlag;

    @ApiModelProperty("是否定制 0:否 1:是")
    private String customFlag;


    @ApiModelProperty("商家是否已验收 0:否 1:是")
    private String supplierCheckFlag;


    @ApiModelProperty("商家是否已送货 0:否 1:是")
    private String supplierDeliveryFlag;

    /**
     * 退货状态 0:默认 1:待处理 2:退货中 3:已完成 4:已拒绝
     */
    private String returnStatus;

    private List<String> returnStatusList;

    /**
     * 退货状态(用于客户小程序我的订单获取退货中/已退货订单)
     */
    @ApiModelProperty("退货状态 1:退货中 2:已退货")
    private String returnState;

    @ApiModelProperty("自动收货时间(供应商上传送货凭证后天数)")
    private Integer automaticDeliveryDate;

    @ApiModelProperty("项目编号")
    private String projectCode;

    @ApiModelProperty("项目名称")
    private String projectName;

    /**
     * 供应商上传送货凭证时间
     */
    private Date deliveryDate;
}
