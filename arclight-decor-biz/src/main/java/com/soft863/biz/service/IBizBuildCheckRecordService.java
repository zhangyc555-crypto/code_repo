package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizBuildCheckRecord;
import com.soft863.biz.domain.vo.BizBuildCheckVO;

import java.util.List;

/**
 * 项目管理_验收记录Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizBuildCheckRecordService 
{
    /**
     * 查询项目管理_验收记录
     * 
     * @param id 项目管理_验收记录主键
     * @return 项目管理_验收记录
     */
    public BizBuildCheckRecord selectBizBuildCheckRecordById(Long id);

    /**
     * 查询项目管理_验收记录列表
     * 
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 项目管理_验收记录集合
     */
    public List<BizBuildCheckRecord> selectBizBuildCheckRecordList(BizBuildCheckRecord bizBuildCheckRecord);

    /**
     * 新增项目管理_验收记录
     * 
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 结果
     */
    public int insertBizBuildCheckRecord(BizBuildCheckRecord bizBuildCheckRecord);

    /**
     * 修改项目管理_验收记录
     * 
     * @param bizBuildCheckRecord 项目管理_验收记录
     * @return 结果
     */
    public int updateBizBuildCheckRecord(BizBuildCheckRecord bizBuildCheckRecord);

    /**
     * 批量删除项目管理_验收记录
     * 
     * @param ids 需要删除的项目管理_验收记录主键集合
     * @return 结果
     */
    public int deleteBizBuildCheckRecordByIds(Long[] ids);

    /**
     * 删除项目管理_验收记录信息
     * 
     * @param id 项目管理_验收记录主键
     * @return 结果
     */
    public int deleteBizBuildCheckRecordById(Long id);

    public BizBuildCheckVO getBuildCheckInfo(Long projectId,String type);

    /**判断当前阶段是否已经申请验收**/
    public List<BizBuildCheckRecord> getCheckInfoStatus(Long projectId,String type);

}
