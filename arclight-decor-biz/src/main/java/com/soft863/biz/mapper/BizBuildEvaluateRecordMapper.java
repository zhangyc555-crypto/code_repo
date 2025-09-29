package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizBuildEvaluateRecord;

import java.util.List;

/**
 * 项目管理_施工评价记录Mapper接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface BizBuildEvaluateRecordMapper 
{
    /**
     * 查询项目管理_施工评价记录
     * 
     * @param id 项目管理_施工评价记录主键
     * @return 项目管理_施工评价记录
     */
    public BizBuildEvaluateRecord selectBizBuildEvaluateRecordById(Long id);

    /**
     * 查询项目管理_施工评价记录列表
     * 
     * @param bizBuildEvaluateRecord 项目管理_施工评价记录
     * @return 项目管理_施工评价记录集合
     */
    public List<BizBuildEvaluateRecord> selectBizBuildEvaluateRecordList(BizBuildEvaluateRecord bizBuildEvaluateRecord);

    /**
     * 新增项目管理_施工评价记录
     * 
     * @param bizBuildEvaluateRecord 项目管理_施工评价记录
     * @return 结果
     */
    public int insertBizBuildEvaluateRecord(BizBuildEvaluateRecord bizBuildEvaluateRecord);

    /**
     * 修改项目管理_施工评价记录
     * 
     * @param bizBuildEvaluateRecord 项目管理_施工评价记录
     * @return 结果
     */
    public int updateBizBuildEvaluateRecord(BizBuildEvaluateRecord bizBuildEvaluateRecord);

    /**
     * 删除项目管理_施工评价记录
     * 
     * @param id 项目管理_施工评价记录主键
     * @return 结果
     */
    public int deleteBizBuildEvaluateRecordById(Long id);

    /**
     * 批量删除项目管理_施工评价记录
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBuildEvaluateRecordByIds(Long[] ids);
}
