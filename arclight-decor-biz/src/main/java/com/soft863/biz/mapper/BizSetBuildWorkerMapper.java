package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizSetBuildWorker;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目施工计划_设置施工负责人Mapper接口
 * 
 * @author soft863
 * @date 2025-04-01
 */
public interface BizSetBuildWorkerMapper 
{
    /**
     * 查询项目施工计划_设置施工负责人
     * 
     * @param id 项目施工计划_设置施工负责人主键
     * @return 项目施工计划_设置施工负责人
     */
    public BizSetBuildWorker selectBizSetBuildWorkerById(Long id);

    /**
     * 查询项目施工计划_设置施工负责人列表
     * 
     * @param bizSetBuildWorker 项目施工计划_设置施工负责人
     * @return 项目施工计划_设置施工负责人集合
     */
    public List<BizSetBuildWorker> selectBizSetBuildWorkerList(BizSetBuildWorker bizSetBuildWorker);

    /**
     * 新增项目施工计划_设置施工负责人
     * 
     * @param bizSetBuildWorker 项目施工计划_设置施工负责人
     * @return 结果
     */
    public int insertBizSetBuildWorker(BizSetBuildWorker bizSetBuildWorker);

    /**
     * 修改项目施工计划_设置施工负责人
     * 
     * @param bizSetBuildWorker 项目施工计划_设置施工负责人
     * @return 结果
     */
    public int updateBizSetBuildWorker(BizSetBuildWorker bizSetBuildWorker);

    /**
     * 删除项目施工计划_设置施工负责人
     * 
     * @param id 项目施工计划_设置施工负责人主键
     * @return 结果
     */
    public int deleteBizSetBuildWorkerById(Long id);

    /**
     * 批量删除项目施工计划_设置施工负责人
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizSetBuildWorkerByIds(Long[] ids);

    /**根据排期内容id删除设置的施工人信息**/
    public int deleteBuildWorkerByScheduleId(Long scheduleId);

    public List<BizSetBuildWorker> getListByScheduleId(@Param("scheduleId") Long scheduleId);

}
