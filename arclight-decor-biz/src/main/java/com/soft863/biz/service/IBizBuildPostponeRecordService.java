package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizBuildPostponeRecord;

import java.util.List;

/**
 * 项目管理_项目延期记录Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizBuildPostponeRecordService 
{
    /**
     * 查询项目管理_项目延期记录
     * 
     * @param id 项目管理_项目延期记录主键
     * @return 项目管理_项目延期记录
     */
    public BizBuildPostponeRecord selectBizBuildPostponeRecordById(Long id);

    /**
     * 查询项目管理_项目延期记录列表
     * 
     * @param bizBuildPostponeRecord 项目管理_项目延期记录
     * @return 项目管理_项目延期记录集合
     */
    public List<BizBuildPostponeRecord> selectBizBuildPostponeRecordList(BizBuildPostponeRecord bizBuildPostponeRecord);

    /**
     * 新增项目管理_项目延期记录
     * 
     * @param bizBuildPostponeRecord 项目管理_项目延期记录
     * @return 结果
     */
    public int insertBizBuildPostponeRecord(BizBuildPostponeRecord bizBuildPostponeRecord);

    /**
     * 修改项目管理_项目延期记录
     * 
     * @param bizBuildPostponeRecord 项目管理_项目延期记录
     * @return 结果
     */
    public int updateBizBuildPostponeRecord(BizBuildPostponeRecord bizBuildPostponeRecord);

    /**
     * 批量删除项目管理_项目延期记录
     * 
     * @param ids 需要删除的项目管理_项目延期记录主键集合
     * @return 结果
     */
    public int deleteBizBuildPostponeRecordByIds(Long[] ids);

    /**
     * 删除项目管理_项目延期记录信息
     * 
     * @param id 项目管理_项目延期记录主键
     * @return 结果
     */
    public int deleteBizBuildPostponeRecordById(Long id);
}
