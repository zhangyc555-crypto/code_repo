package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizSupplierAudit;
import com.soft863.biz.domain.SysSupplier;
import com.soft863.biz.mapper.BizSupplierAuditMapper;
import com.soft863.biz.mapper.SysSupplierMapper;
import com.soft863.biz.service.IBizSupplierAuditService;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 供应商资质审核Service业务层处理
 *
 * @author soft863
 * @date 2025-04-14
 */
@Service
public class BizSupplierAuditServiceImpl implements IBizSupplierAuditService
{
    @Autowired
    private BizSupplierAuditMapper bizSupplierAuditMapper;
    @Autowired
    private SysSupplierMapper supplierMapper;

    /**
     * 查询供应商资质审核
     *
     * @param id 供应商资质审核主键
     * @return 供应商资质审核
     */
    @Override
    public BizSupplierAudit selectBizSupplierAuditById(Long id)
    {
        return bizSupplierAuditMapper.selectBizSupplierAuditById(id);
    }

    /**
     * 查询供应商资质审核列表
     *
     * @param bizSupplierAudit 供应商资质审核
     * @return 供应商资质审核
     */
    @Override
    public List<BizSupplierAudit> selectBizSupplierAuditList(BizSupplierAudit bizSupplierAudit)
    {
        return bizSupplierAuditMapper.selectBizSupplierAuditList(bizSupplierAudit);
    }

    /**
     * 新增供应商资质审核
     *
     * @param bizSupplierAudit 供应商资质审核
     * @return 结果
     */
    @Override
    public int insertBizSupplierAudit(BizSupplierAudit bizSupplierAudit)
    {
        EntityUtils.setCreate(bizSupplierAudit);
        int res = bizSupplierAuditMapper.insertBizSupplierAudit(bizSupplierAudit);
        if(res > 0){
            /**更改主表的状态**/
            SysSupplier supplier = supplierMapper.selectSysSupplierById(bizSupplierAudit.getSupplierId());
            if(supplier != null){
                supplier.setAuditStatus(bizSupplierAudit.getAuditStatus());
                supplier.setAuditRemark(bizSupplierAudit.getAuditRemark());
                supplierMapper.updateSysSupplier(supplier);
            }
        }
        return res;
    }

    /**
     * 修改供应商资质审核
     *
     * @param bizSupplierAudit 供应商资质审核
     * @return 结果
     */
    @Override
    public int updateBizSupplierAudit(BizSupplierAudit bizSupplierAudit)
    {
        EntityUtils.setUpdate(bizSupplierAudit);
        return bizSupplierAuditMapper.updateBizSupplierAudit(bizSupplierAudit);
    }

    /**
     * 批量删除供应商资质审核
     *
     * @param ids 需要删除的供应商资质审核主键
     * @return 结果
     */
    @Override
    public int deleteBizSupplierAuditByIds(Long[] ids)
    {
        return bizSupplierAuditMapper.deleteBizSupplierAuditByIds(ids);
    }

    /**
     * 删除供应商资质审核信息
     *
     * @param id 供应商资质审核主键
     * @return 结果
     */
    @Override
    public int deleteBizSupplierAuditById(Long id)
    {
        return bizSupplierAuditMapper.deleteBizSupplierAuditById(id);
    }
}
