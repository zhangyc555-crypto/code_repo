package com.soft863.system.domain.response;

import com.soft863.common.constant.Constants;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/4/1 9:25
 * @Description 设计师列表返回参数
 */
@Data
@ApiModel(description = "设计师列表返回参数")
public class ArchitectVO {

    @ApiModelProperty("userId")
    private Long userId;

    @ApiModelProperty("姓名")
    private String nickName;

    @ApiModelProperty("头像")
    private String avatar;

    @ApiModelProperty("性别")
    private String sex;

    @ApiModelProperty("项目数量")
    private Long projectCount;

    @ApiModelProperty("年龄")
    private Integer age;

    @ApiModelProperty("从业年限")
    private Long workingYear;

    @ApiModelProperty("收藏数量")
    private Long collectCount;

    @ApiModelProperty("是否收藏 0:否 1:是")
    private String collectFlag= String.valueOf(Constants.NUM_ZERO);

    @ApiModelProperty("备注")
    private String remark;

    @ApiModelProperty("装修风格")
    private String fitmentStyle;


    @ApiModelProperty("收藏人列表")
    private List<String> userAvatarList;
}
