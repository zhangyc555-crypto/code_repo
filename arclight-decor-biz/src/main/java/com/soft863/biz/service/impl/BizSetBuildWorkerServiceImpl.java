package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.BizSetBuildWorker;
import com.soft863.biz.mapper.BizSetBuildWorkerMapper;
import com.soft863.biz.service.IBizSetBuildWorkerService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目施工计划_设置施工负责人Service业务层处理
 *
 * @author soft863
 * @date 2025-04-01
 */
@Service
public class BizSetBuildWorkerServiceImpl implements IBizSetBuildWorkerService
{
    @Autowired
    private BizSetBuildWorkerMapper bizSetBuildWorkerMapper;

    /**
     * 查询项目施工计划_设置施工负责人
     *
     * @param id 项目施工计划_设置施工负责人主键
     * @return 项目施工计划_设置施工负责人
     */
    @Override
    public BizSetBuildWorker selectBizSetBuildWorkerById(Long id)
    {
        return bizSetBuildWorkerMapper.selectBizSetBuildWorkerById(id);
    }

    /**
     * 查询项目施工计划_设置施工负责人列表
     *
     * @param bizSetBuildWorker 项目施工计划_设置施工负责人
     * @return 项目施工计划_设置施工负责人
     */
    @Override
    public List<BizSetBuildWorker> selectBizSetBuildWorkerList(BizSetBuildWorker bizSetBuildWorker)
    {
        return bizSetBuildWorkerMapper.selectBizSetBuildWorkerList(bizSetBuildWorker);
    }

    /**
     * 新增项目施工计划_设置施工负责人
     *
     * @param bizSetBuildWorker 项目施工计划_设置施工负责人
     * @return 结果
     */
    @Override
    public int insertBizSetBuildWorker(BizSetBuildWorker bizSetBuildWorker)
    {
        int res = 0;
        EntityUtils.setCreate(bizSetBuildWorker);
        if(StringUtils.isNotNull(bizSetBuildWorker.getUserIds())){
            /**删除施工计划对应的施工负责人**/
            bizSetBuildWorkerMapper.deleteBuildWorkerByScheduleId(bizSetBuildWorker.getScheduleId());
            String[] userIds =bizSetBuildWorker.getUserIds().split(",");
            /**设置施工负责人信息**/
            for (String userId : userIds) {
                bizSetBuildWorker.setUserId(Long.parseLong(userId));
                res = bizSetBuildWorkerMapper.insertBizSetBuildWorker(bizSetBuildWorker);
            }

        }
        return res;
    }

    /**
     * 修改项目施工计划_设置施工负责人
     *
     * @param bizSetBuildWorker 项目施工计划_设置施工负责人
     * @return 结果
     */
    @Override
    public int updateBizSetBuildWorker(BizSetBuildWorker bizSetBuildWorker)
    {
        EntityUtils.setUpdate(bizSetBuildWorker);
        return bizSetBuildWorkerMapper.updateBizSetBuildWorker(bizSetBuildWorker);
    }

    /**
     * 批量删除项目施工计划_设置施工负责人
     *
     * @param ids 需要删除的项目施工计划_设置施工负责人主键
     * @return 结果
     */
    @Override
    public int deleteBizSetBuildWorkerByIds(Long[] ids)
    {
        return bizSetBuildWorkerMapper.deleteBizSetBuildWorkerByIds(ids);
    }

    /**
     * 删除项目施工计划_设置施工负责人信息
     *
     * @param id 项目施工计划_设置施工负责人主键
     * @return 结果
     */
    @Override
    public int deleteBizSetBuildWorkerById(Long id)
    {
        return bizSetBuildWorkerMapper.deleteBizSetBuildWorkerById(id);
    }
}
