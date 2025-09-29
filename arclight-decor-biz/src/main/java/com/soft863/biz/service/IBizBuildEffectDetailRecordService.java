package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizBuildEffectDetailRecord;

import java.util.List;

/**
 * 平台_施工成果记录详情Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizBuildEffectDetailRecordService 
{
    /**
     * 查询平台_施工成果记录详情
     * 
     * @param id 平台_施工成果记录详情主键
     * @return 平台_施工成果记录详情
     */
    public BizBuildEffectDetailRecord selectBizBuildEffectDetailRecordById(Long id);

    /**
     * 查询平台_施工成果记录详情列表
     * 
     * @param bizBuildEffectDetailRecord 平台_施工成果记录详情
     * @return 平台_施工成果记录详情集合
     */
    public List<BizBuildEffectDetailRecord> selectBizBuildEffectDetailRecordList(BizBuildEffectDetailRecord bizBuildEffectDetailRecord);

    /**
     * 新增平台_施工成果记录详情
     * 
     * @param bizBuildEffectDetailRecord 平台_施工成果记录详情
     * @return 结果
     */
    public int insertBizBuildEffectDetailRecord(BizBuildEffectDetailRecord bizBuildEffectDetailRecord);

    /**
     * 修改平台_施工成果记录详情
     * 
     * @param bizBuildEffectDetailRecord 平台_施工成果记录详情
     * @return 结果
     */
    public int updateBizBuildEffectDetailRecord(BizBuildEffectDetailRecord bizBuildEffectDetailRecord);

    /**
     * 批量删除平台_施工成果记录详情
     * 
     * @param ids 需要删除的平台_施工成果记录详情主键集合
     * @return 结果
     */
    public int deleteBizBuildEffectDetailRecordByIds(Long[] ids);

    /**
     * 删除平台_施工成果记录详情信息
     * 
     * @param id 平台_施工成果记录详情主键
     * @return 结果
     */
    public int deleteBizBuildEffectDetailRecordById(Long id);
}
