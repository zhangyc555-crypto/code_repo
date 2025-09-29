package com.soft863.biz.mapper;

import com.soft863.biz.domain.SysSupplier;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 供应商Mapper接口
 *
 * @author soft863
 * @date 2025-03-21
 */
public interface SysSupplierMapper
{
    /**
     * 查询供应商
     *
     * @param id 供应商主键
     * @return 供应商
     */
    public SysSupplier selectSysSupplierById(Long id);

    public SysSupplier getSupplierByUserId(Long userId);

    /**
     * 查询供应商列表
     *
     * @param sysSupplier 供应商
     * @return 供应商集合
     */
    public List<SysSupplier> selectSysSupplierList(SysSupplier sysSupplier);

    /**
     * 新增供应商
     *
     * @param sysSupplier 供应商
     * @return 结果
     */
    public int insertSysSupplier(SysSupplier sysSupplier);

    /**
     * 修改供应商
     *
     * @param sysSupplier 供应商
     * @return 结果
     */
    public int updateSysSupplier(SysSupplier sysSupplier);

    /**
     * 删除供应商
     *
     * @param id 供应商主键
     * @return 结果
     */
    public int deleteSysSupplierById(Long id);

    /**
     * 批量删除供应商
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteSysSupplierByIds(Long[] ids);

    public int auditSupplier(SysSupplier sysSupplier);

    public SysSupplier getSupplier(@Param("company") String company,
                                   @Param("contactPerson") String contactPerson);

    public SysSupplier getSupplierByPhone(@Param("company") String company,
                                   @Param("contactPhone") String contactPhone);

    List<SysSupplier> selectBySupplierIdList(@Param("list") List<Long> supplierIdList);
}
