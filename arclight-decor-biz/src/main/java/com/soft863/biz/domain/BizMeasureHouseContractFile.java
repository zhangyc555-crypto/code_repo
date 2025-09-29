package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 预约量房合同 biz_measure_house_contract_file
 *
 * @author tianyakun
 * @date 2025-04-02
 */
@Data
@ApiModel(description = "预约量房合同")
public class BizMeasureHouseContractFile extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * id
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志
     */
    @ApiModelProperty("删除标志")
    private String delFlag;

    /**
     * 量房预约id
     */
    @Excel(name = "量房预约id")
    @ApiModelProperty("量房预约id")
    private Long appointId;

    /**
     * 文件url
     */
    @Excel(name = "文件url")
    @ApiModelProperty("文件url")
    private String url;

    /**
     * 文件名称
     */
    @Excel(name = "文件名称")
    @ApiModelProperty("文件名称")
    private String fileName;


}
