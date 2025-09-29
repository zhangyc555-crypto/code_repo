package com.soft863.biz.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.Date;
import java.util.List;

/**
 * 平台-合同管理对象 biz_contract
 *
 * @author tianyakun
 * @date 2025-03-24
 */
@ApiModel(description= "合同管理")
@Data
public class BizContract extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 合同编号
     */
    @Excel(name = "合同编号")
    @ApiModelProperty("合同编号")
    private String contractCode;

    /**
     * 合同名称
     */
    @Excel(name = "合同名称")
    @ApiModelProperty("合同名称")
    private String contractName;

    /**
     * 项目id
     */
    @Excel(name = "项目id")
    @ApiModelProperty("项目id")
    private Long projectId;


    @ApiModelProperty("项目名称")
    private String projectName;

    /**
     * 签订日期
     */
    @JsonFormat(pattern = "yyyy-MM-dd",timezone = "GMT+8")
    @ApiModelProperty(value = "签订日期", example = "2025-03-24")
    @Excel(name = "签订日期", width = 30, dateFormat = "yyyy-MM-dd")
    private Date signDate;

    /**
     * 客户姓名
     */
    @Excel(name = "客户姓名")
    @ApiModelProperty("客户姓名")
    private String customerName;

    @ApiModelProperty("客户id")
    private Long clientId;

    /**
     * 联系电话
     */
    @Excel(name = "联系电话")
    @ApiModelProperty("联系电话")
    private String contactPhone;


    @ApiModelProperty("合同附件列表")
    private List<BizContractFile> bizContractFileList;

}
