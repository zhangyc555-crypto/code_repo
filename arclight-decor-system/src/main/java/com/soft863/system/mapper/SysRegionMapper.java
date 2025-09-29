package com.soft863.system.mapper;

import com.soft863.system.domain.SysRegion;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 地区Mapper接口
 *
 * @author soft863
 * @date 2025-05-22
 */
public interface SysRegionMapper {
    /**
     * 查询地区
     *
     * @param adcode 地区主键
     * @return 地区
     */
    public SysRegion selectSysRegionByAdcode(String adcode);

    /**
     * 查询地区列表
     *
     * @param sysRegion 地区
     * @return 地区集合
     */
    public List<SysRegion> selectSysRegionList(SysRegion sysRegion);

    /**
     * 新增地区
     *
     * @param sysRegion 地区
     * @return 结果
     */
    public int insertSysRegion(SysRegion sysRegion);

    /**
     * 修改地区
     *
     * @param sysRegion 地区
     * @return 结果
     */
    public int updateSysRegion(SysRegion sysRegion);

    /**
     * 删除地区
     *
     * @param adcode 地区主键
     * @return 结果
     */
    public int deleteSysRegionByAdcode(String adcode);

    /**
     * 批量删除地区
     *
     * @param adcodes 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysRegionByAdcodes(String[] adcodes);

    List<SysRegion> selectAll();

    List<SysRegion> getListByParentCode(@Param("parentCode") String parentCode);
}
