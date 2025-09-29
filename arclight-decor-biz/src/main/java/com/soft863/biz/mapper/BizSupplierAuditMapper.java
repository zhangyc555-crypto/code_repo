package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizSupplierAudit;

import java.util.List;

/**
 * 供应商资质审核Mapper接口
 * 
 * @author soft863
 * @date 2025-04-14
 */
public interface BizSupplierAuditMapper 
{
    /**
     * 查询供应商资质审核
     * 
     * @param id 供应商资质审核主键
     * @return 供应商资质审核
     */
    public BizSupplierAudit selectBizSupplierAuditById(Long id);

    /**
     * 查询供应商资质审核列表
     * 
     * @param bizSupplierAudit 供应商资质审核
     * @return 供应商资质审核集合
     */
    public List<BizSupplierAudit> selectBizSupplierAuditList(BizSupplierAudit bizSupplierAudit);

    /**
     * 新增供应商资质审核
     * 
     * @param bizSupplierAudit 供应商资质审核
     * @return 结果
     */
    public int insertBizSupplierAudit(BizSupplierAudit bizSupplierAudit);

    /**
     * 修改供应商资质审核
     * 
     * @param bizSupplierAudit 供应商资质审核
     * @return 结果
     */
    public int updateBizSupplierAudit(BizSupplierAudit bizSupplierAudit);

    /**
     * 删除供应商资质审核
     * 
     * @param id 供应商资质审核主键
     * @return 结果
     */
    public int deleteBizSupplierAuditById(Long id);

    /**
     * 批量删除供应商资质审核
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizSupplierAuditByIds(Long[] ids);
}
