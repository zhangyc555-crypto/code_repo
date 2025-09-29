package com.soft863.biz.domain.request;

import com.soft863.biz.domain.BizArchitectAppointConfig;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/3/31 15:49
 * @Description 设计师量房预约配置编辑请求参数
 */
@ApiModel(description = "设计师量房预约配置编辑请求参数")
@Data
public class BizArchitectAppointConfigUpdateVO {


    @ApiModelProperty("预约配置列表")
    private List<BizArchitectAppointConfig> configList;
}
