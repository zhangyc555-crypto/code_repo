package com.soft863.biz.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * 辅材出入库对象 biz_auxiliary_material_in_out_storage
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@Data
@ApiModel(description = "辅材出入库")
public class BizAuxiliaryMaterialInOutStorage extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 主键
     */
    @ApiModelProperty("主键")
    private Long id;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 辅材id
     */
    @Excel(name = "辅材id")
    @ApiModelProperty("辅材id")
    private Long auxiliaryMaterialId;

    /**
     * 入库数量
     */
    @Excel(name = "入库数量")
    @ApiModelProperty("入库数量")
    private Long inStorageQuantity=0L;

    /**
     * 出库数量
     */
    @Excel(name = "出库数量")
    @ApiModelProperty("出库数量")
    private Long outStorageQuantity=0L;


}
