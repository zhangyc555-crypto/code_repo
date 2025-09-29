package com.soft863.biz.service;

import java.util.List;
import com.soft863.biz.domain.SysLiabilityExemption;

/**
 * 免责Service接口
 * 
 * @author soft863
 * @date 2025-03-20
 */
public interface ISysLiabilityExemptionService 
{
    /**
     * 查询免责
     * 
     * @param id 免责主键
     * @return 免责
     */
    public SysLiabilityExemption selectSysLiabilityExemptionByType(String type);

    /**
     * 查询免责列表
     *
     * @param sysLiabilityExemption 免责
     * @return 免责集合
     */
    public List<SysLiabilityExemption> selectSysLiabilityExemptionList(SysLiabilityExemption sysLiabilityExemption);

    /**
     * 新增免责
     * 
     * @param sysLiabilityExemption 免责
     * @return 结果
     */
    public int insertSysLiabilityExemption(SysLiabilityExemption sysLiabilityExemption);

    /**
     * 修改免责
     * 
     * @param sysLiabilityExemption 免责
     * @return 结果
     */
    public int updateSysLiabilityExemption(SysLiabilityExemption sysLiabilityExemption);
}
