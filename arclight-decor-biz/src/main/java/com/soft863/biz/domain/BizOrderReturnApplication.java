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
 * 订单退货申请对象 biz_order_return_application
 *
 * @author tianyakun
 * @date 2025-04-14
 */
@Data
@ApiModel(description = "退货申请")
public class BizOrderReturnApplication extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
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
     * 申请状态 0:待处理 1:退货中 2:已完成 3:已拒绝
     */
    @Excel(name = "申请状态 0:待处理 1:退货中 2:已完成 3:已拒绝")
    @ApiModelProperty("申请状态 0:待处理 1:退货中 2:已完成 3:已拒绝")
    private String applicationStatus;

    /**
     * 退货原因
     */
    @Excel(name = "退货原因")
    @ApiModelProperty("退货原因")
    private String returnReason;

    /**
     * 描述
     */
    @Excel(name = "描述")
    @ApiModelProperty("描述")
    private String description;

    /**
     * 图片url
     */
    @Excel(name = "图片url")
    @ApiModelProperty("图片url")
    private String imageUrl;

    /**
     * 处理备注
     */
    @Excel(name = "处理备注")
    @ApiModelProperty("处理备注")
    private String disposeRemark;

    /**
     * 处理人
     */
    @Excel(name = "处理人")
    @ApiModelProperty("处理人")
    private String disposeBy;

    /**
     * 处理时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    @Excel(name = "处理时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty("处理时间")
    private Date disposeTime;

    /**
     * 收货备注
     */
    @Excel(name = "收货备注")
    @ApiModelProperty("收货备注")
    private String receiveRemark;

    /**
     * 收货人
     */
    @Excel(name = "收货人")
    @ApiModelProperty("收货人")
    private String receiveBy;

    /**
     * 收货时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd", timezone = "GMT+8")
    @Excel(name = "收货时间", width = 30, dateFormat = "yyyy-MM-dd")
    @ApiModelProperty("收货时间")
    private Date receiveTime;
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
     * 省编码
     */
    @Excel(name = "省编码")
    @ApiModelProperty("省编码")
    private String provinceCode;

    /**
     * 省
     */
    @Excel(name = "省")
    @ApiModelProperty("省")
    private String province;

    /**
     * 市编码
     */
    @Excel(name = "市编码")
    @ApiModelProperty("市编码")
    private String cityCode;

    /**
     * 市
     */
    @Excel(name = "市")
    @ApiModelProperty("市")
    private String city;

    /**
     * 区县编码
     */
    @Excel(name = "区县编码")
    @ApiModelProperty("区县编码")
    private String districtCode;

    /**
     * 区县
     */
    @Excel(name = "区县")
    @ApiModelProperty("区县")
    private String district;

    /**
     * 退货状态列表
     */
    private List<String> applicationStatusList;


    @ApiModelProperty("用户账号")
    private String clientUserName;


    @ApiModelProperty("订单金额")
    private BigDecimal orderAmount;


    @ApiModelProperty("联系人")
    private String clientName;
    private String clientPhone;

    @ApiModelProperty("退款金额")
    private BigDecimal returnAmount;

    @ApiModelProperty("客户id")
    private Long clientId;


    @ApiModelProperty("订单商品列表")
    private List<BizOrderProduct> orderProductList;

    @ApiModelProperty("供应商")
    private String supplierName;

    @ApiModelProperty("供应商联系人")
    private String contactPerson;

    @ApiModelProperty("供应商联系电话")
    private String supplierPhone;

    @ApiModelProperty("供应商地址")
    private String supplierAddress;
}
