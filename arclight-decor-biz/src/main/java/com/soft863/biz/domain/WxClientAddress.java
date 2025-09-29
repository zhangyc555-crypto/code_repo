package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 客户地址对象 wx_client_address
 *
 * @author tianyakun
 * @date 2025-04-07
 */
@Data
@ApiModel(description = "装修地址")
public class WxClientAddress extends BaseEntity {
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
     * 客户id
     */
    @Excel(name = "客户id")
    @ApiModelProperty("客户id")
    private Long clientId;

    /**
     * 电话号码
     */
    @Excel(name = "电话号码")
    @ApiModelProperty("电话号码")
    private String phone;

    /**
     * 联系人
     */
    @Excel(name = "联系人")
    @ApiModelProperty("联系人")
    private String nickName;

    /**
     * 性别
     */
    @Excel(name = "性别")
    @ApiModelProperty("性别")
    private String sex;

    /**
     * 详细地址
     */
    @Excel(name = "详细地址")
    @ApiModelProperty("详细地址")
    private String detailedAddress;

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
     * 是否默认地址 0:否 1:是
     */
    @Excel(name = "是否默认地址 0:否 1:是")
    @ApiModelProperty("是否默认地址 0:否 1:是")
    private String defaultFlag;


}
