package com.soft863.biz.domain.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.soft863.biz.domain.BizContractFile;
import com.soft863.common.annotation.Excel;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 合同列表响应
 *
 * @author tianyakun
 * @date 2025-03-24
 */
@Data
@ApiModel(description = "合同管理响应")
public class BizContractVO {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    private Long id;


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


    @ApiModelProperty("附件")
    private List<BizContractFile> bizContractFileList=new ArrayList<>();
}
