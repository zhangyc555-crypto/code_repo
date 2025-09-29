package com.soft863.biz.service;

import com.soft863.biz.domain.BizSetBuildWorker;

import java.util.List;

/**
 * 项目施工计划_设置施工负责人Service接口
 * 
 * @author soft863
 * @date 2025-04-01
 */
public interface IBizSetBuildWorkerService 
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
     * 批量删除项目施工计划_设置施工负责人
     * 
     * @param ids 需要删除的项目施工计划_设置施工负责人主键集合
     * @return 结果
     */
    public int deleteBizSetBuildWorkerByIds(Long[] ids);

    /**
     * 删除项目施工计划_设置施工负责人信息
     * 
     * @param id 项目施工计划_设置施工负责人主键
     * @return 结果
     */
    public int deleteBizSetBuildWorkerById(Long id);
}
