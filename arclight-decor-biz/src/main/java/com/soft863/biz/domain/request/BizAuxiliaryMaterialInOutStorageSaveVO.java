package com.soft863.biz.domain.request;

import com.soft863.biz.domain.BizAuxiliaryMaterialInOutStorage;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * 保存辅材出入库请求参数
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@Data
@ApiModel(description = "保存辅材出入库请求参数")
public class BizAuxiliaryMaterialInOutStorageSaveVO{

    @ApiModelProperty("辅材出入库列表")
    private List<BizAuxiliaryMaterialInOutStorage> inOutStorageList;

}
