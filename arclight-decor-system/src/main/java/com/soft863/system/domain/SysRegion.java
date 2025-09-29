package com.soft863.system.domain;

import com.soft863.common.annotation.Excel;
import com.soft863.common.core.domain.BaseEntity;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

/**
 * 地区对象 sys_region
 *
 * @author soft863
 * @date 2025-05-22
 */
@Data
public class SysRegion extends BaseEntity {
    private static final long serialVersionUID = 1L;

    /**
     * 地区编码
     */
    private String adcode;

    /**
     * 地区名称
     */
    @Excel(name = "地区名称")
    private String name;

    /**
     * 中心点经纬度
     */
    @Excel(name = "中心点经纬度")
    private String center;

    /**
     * 级别 province:省 city:市 district:区县
     */
    @Excel(name = "级别 province:省 city:市 district:区县")
    private String level;

    /**
     * 父级地区编码
     */
    @Excel(name = "父级地区编码")
    private String parentCode;

    /**
     * 删除标志
     */
    private String delFlag;

    /**
     * 子级地区列表
     */
    private List<SysRegion> districts=new ArrayList<>();

}
