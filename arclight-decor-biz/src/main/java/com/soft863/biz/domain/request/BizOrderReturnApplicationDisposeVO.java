package com.soft863.biz.domain.request;

import com.soft863.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * 订单退货申请对象 biz_order_return_application
 *
 * @author tianyakun
 * @date 2025-04-14
 */
@Data
@ApiModel(description = "退货申请处理请求参数")
public class BizOrderReturnApplicationDisposeVO{

    @ApiModelProperty("主键")
    private Long id;


    @ApiModelProperty("处理备注")
    private String disposeRemark;


    @ApiModelProperty("联系电话")
    private String recipientPhone;

    @ApiModelProperty("收货人姓名")
    private String recipientName;

    @ApiModelProperty("收货人性别")
    private String recipientSex;

    @ApiModelProperty("详细地址")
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



    @ApiModelProperty("退款金额")
    private BigDecimal returnAmount;


    @ApiModelProperty("操作类型 0:拒绝退货 1:确认退货")
    private String passFlag;


    @ApiModelProperty("收货备注")
    private String receiveRemark;
}
