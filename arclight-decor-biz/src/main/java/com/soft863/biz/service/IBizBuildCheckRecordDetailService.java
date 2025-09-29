package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizBuildCheckRecordDetail;

import java.util.List;

/**
 * 项目管理_验收记录详情Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizBuildCheckRecordDetailService 
{
    /**
     * 查询项目管理_验收记录详情
     * 
     * @param id 项目管理_验收记录详情主键
     * @return 项目管理_验收记录详情
     */
    public BizBuildCheckRecordDetail selectBizBuildCheckRecordDetailById(Long id);

    /**
     * 查询项目管理_验收记录详情列表
     * 
     * @param bizBuildCheckRecordDetail 项目管理_验收记录详情
     * @return 项目管理_验收记录详情集合
     */
    public List<BizBuildCheckRecordDetail> selectBizBuildCheckRecordDetailList(BizBuildCheckRecordDetail bizBuildCheckRecordDetail);

    /**
     * 新增项目管理_验收记录详情
     * 
     * @param bizBuildCheckRecordDetail 项目管理_验收记录详情
     * @return 结果
     */
    public int insertBizBuildCheckRecordDetail(BizBuildCheckRecordDetail bizBuildCheckRecordDetail);

    /**
     * 修改项目管理_验收记录详情
     * 
     * @param bizBuildCheckRecordDetail 项目管理_验收记录详情
     * @return 结果
     */
    public int updateBizBuildCheckRecordDetail(BizBuildCheckRecordDetail bizBuildCheckRecordDetail);

    /**
     * 批量删除项目管理_验收记录详情
     * 
     * @param ids 需要删除的项目管理_验收记录详情主键集合
     * @return 结果
     */
    public int deleteBizBuildCheckRecordDetailByIds(Long[] ids);

    /**
     * 删除项目管理_验收记录详情信息
     * 
     * @param id 项目管理_验收记录详情主键
     * @return 结果
     */
    public int deleteBizBuildCheckRecordDetailById(Long id);

    public List<BizBuildCheckRecordDetail> getCheckRecordDetailList(Long checkId);
}
