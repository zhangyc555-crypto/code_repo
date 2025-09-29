package com.soft863.biz.service;

import com.soft863.biz.domain.SysSupplier;

import java.util.List;

/**
 * 供应商Service接口
 *
 * @author soft863
 * @date 2025-03-21
 */
public interface ISysSupplierService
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

    public int editEnable(SysSupplier sysSupplier);

    /**
     * 批量删除供应商
     *
     * @param ids 需要删除的供应商主键集合
     * @return 结果
     */
    public int deleteSysSupplierByIds(Long[] ids);

    /**
     * 删除供应商信息
     *
     * @param id 供应商主键
     * @return 结果
     */
    public int deleteSysSupplierById(Long id);

    public int auditSupplier(SysSupplier sysSupplier);

    /**
     * 根据手机号获取供应商信息
     * @param phoneNumber
     * @return
     */
    SysSupplier getSupplierByPhoneNumber(String phoneNumber);
}
