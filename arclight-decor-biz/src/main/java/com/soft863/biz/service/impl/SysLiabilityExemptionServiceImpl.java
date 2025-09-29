package com.soft863.biz.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.SysLiabilityExemptionMapper;
import com.soft863.biz.domain.SysLiabilityExemption;
import com.soft863.biz.service.ISysLiabilityExemptionService;

/**
 * 免责Service业务层处理
 *
 * @author soft863
 * @date 2025-03-20
 */
@Service
public class SysLiabilityExemptionServiceImpl implements ISysLiabilityExemptionService
{
    @Autowired
    private SysLiabilityExemptionMapper sysLiabilityExemptionMapper;

    /**
     * 查询免责
     *
     * @param type 免责类型
     * @return 免责
     */
    @Override
    public SysLiabilityExemption selectSysLiabilityExemptionByType(String type)
    {
        return sysLiabilityExemptionMapper.selectSysLiabilityExemptionByType(type);
    }

    /**
     * 查询免责列表
     *
     * @param sysLiabilityExemption 免责
     * @return 免责
     */
    @Override
    public List<SysLiabilityExemption> selectSysLiabilityExemptionList(SysLiabilityExemption sysLiabilityExemption)
    {
        return sysLiabilityExemptionMapper.selectSysLiabilityExemptionList(sysLiabilityExemption);
    }

    /**
     * 新增免责
     *
     * @param sysLiabilityExemption 免责
     * @return 结果
     */
    @Override
    public int insertSysLiabilityExemption(SysLiabilityExemption sysLiabilityExemption)
    {
        EntityUtils.setCreate(sysLiabilityExemption);
        return sysLiabilityExemptionMapper.insertSysLiabilityExemption(sysLiabilityExemption);
    }

    /**
     * 修改免责
     *
     * @param sysLiabilityExemption 免责
     * @return 结果
     */
    @Override
    public int updateSysLiabilityExemption(SysLiabilityExemption sysLiabilityExemption)
    {
        EntityUtils.setUpdate(sysLiabilityExemption);
        return sysLiabilityExemptionMapper.updateSysLiabilityExemption(sysLiabilityExemption);
    }
}
