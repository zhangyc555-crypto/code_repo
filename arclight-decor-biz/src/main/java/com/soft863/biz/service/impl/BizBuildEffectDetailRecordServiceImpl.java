package com.soft863.biz.service.impl;

import java.util.List;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.soft863.biz.mapper.BizBuildEffectDetailRecordMapper;
import com.soft863.biz.domain.project.BizBuildEffectDetailRecord;
import com.soft863.biz.service.IBizBuildEffectDetailRecordService;

/**
 * 平台_施工成果记录详情Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizBuildEffectDetailRecordServiceImpl implements IBizBuildEffectDetailRecordService
{
    @Autowired
    private BizBuildEffectDetailRecordMapper bizBuildEffectDetailRecordMapper;

    /**
     * 查询平台_施工成果记录详情
     *
     * @param id 平台_施工成果记录详情主键
     * @return 平台_施工成果记录详情
     */
    @Override
    public BizBuildEffectDetailRecord selectBizBuildEffectDetailRecordById(Long id)
    {
        return bizBuildEffectDetailRecordMapper.selectBizBuildEffectDetailRecordById(id);
    }

    /**
     * 查询平台_施工成果记录详情列表
     *
     * @param bizBuildEffectDetailRecord 平台_施工成果记录详情
     * @return 平台_施工成果记录详情
     */
    @Override
    public List<BizBuildEffectDetailRecord> selectBizBuildEffectDetailRecordList(BizBuildEffectDetailRecord bizBuildEffectDetailRecord)
    {
        return bizBuildEffectDetailRecordMapper.selectBizBuildEffectDetailRecordList(bizBuildEffectDetailRecord);
    }

    /**
     * 新增平台_施工成果记录详情
     *
     * @param bizBuildEffectDetailRecord 平台_施工成果记录详情
     * @return 结果
     */
    @Override
    public int insertBizBuildEffectDetailRecord(BizBuildEffectDetailRecord bizBuildEffectDetailRecord)
    {
        EntityUtils.setCreate(bizBuildEffectDetailRecord);
        return bizBuildEffectDetailRecordMapper.insertBizBuildEffectDetailRecord(bizBuildEffectDetailRecord);
    }

    /**
     * 修改平台_施工成果记录详情
     *
     * @param bizBuildEffectDetailRecord 平台_施工成果记录详情
     * @return 结果
     */
    @Override
    public int updateBizBuildEffectDetailRecord(BizBuildEffectDetailRecord bizBuildEffectDetailRecord)
    {
        EntityUtils.setUpdate(bizBuildEffectDetailRecord);
        return bizBuildEffectDetailRecordMapper.updateBizBuildEffectDetailRecord(bizBuildEffectDetailRecord);
    }

    /**
     * 批量删除平台_施工成果记录详情
     *
     * @param ids 需要删除的平台_施工成果记录详情主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEffectDetailRecordByIds(Long[] ids)
    {
        return bizBuildEffectDetailRecordMapper.deleteBizBuildEffectDetailRecordByIds(ids);
    }

    /**
     * 删除平台_施工成果记录详情信息
     *
     * @param id 平台_施工成果记录详情主键
     * @return 结果
     */
    @Override
    public int deleteBizBuildEffectDetailRecordById(Long id)
    {
        return bizBuildEffectDetailRecordMapper.deleteBizBuildEffectDetailRecordById(id);
    }
}
