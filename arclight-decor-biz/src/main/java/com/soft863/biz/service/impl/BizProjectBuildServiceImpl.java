package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.project.BizProjectBuild;
import com.soft863.biz.mapper.BizProjectBuildMapper;
import com.soft863.biz.service.IBizProjectBuildService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目管理_施工图Service业务层处理
 *
 * @author soft863
 * @date 2025-03-31
 */
@Service
public class BizProjectBuildServiceImpl implements IBizProjectBuildService
{
    @Autowired
    private BizProjectBuildMapper bizProjectBuildMapper;

    /**
     * 查询项目管理_施工图
     *
     * @param id 项目管理_施工图主键
     * @return 项目管理_施工图
     */
    @Override
    public BizProjectBuild selectBizProjectBuildById(Long id)
    {
        return bizProjectBuildMapper.selectBizProjectBuildById(id);
    }

    /**
     * 查询项目管理_施工图列表
     *
     * @param bizProjectBuild 项目管理_施工图
     * @return 项目管理_施工图
     */
    @Override
    public List<BizProjectBuild> selectBizProjectBuildList(BizProjectBuild bizProjectBuild)
    {
        return bizProjectBuildMapper.selectBizProjectBuildList(bizProjectBuild);
    }

    /**
     * 新增项目管理_施工图
     *
     * @param bizProjectBuild 项目管理_施工图
     * @return 结果
     */
    @Override
    public int insertBizProjectBuild(BizProjectBuild bizProjectBuild)
    {
        EntityUtils.setCreate(bizProjectBuild);
        return bizProjectBuildMapper.insertBizProjectBuild(bizProjectBuild);
    }

    /**
     * 修改项目管理_施工图
     *
     * @param bizProjectBuild 项目管理_施工图
     * @return 结果
     */
    @Override
    public int updateBizProjectBuild(BizProjectBuild bizProjectBuild)
    {
        EntityUtils.setUpdate(bizProjectBuild);
        return bizProjectBuildMapper.updateBizProjectBuild(bizProjectBuild);
    }

    /**
     * 批量删除项目管理_施工图
     *
     * @param ids 需要删除的项目管理_施工图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectBuildByIds(Long[] ids)
    {
        return bizProjectBuildMapper.deleteBizProjectBuildByIds(ids);
    }

    /**
     * 删除项目管理_施工图信息
     *
     * @param id 项目管理_施工图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectBuildById(Long id)
    {
        return bizProjectBuildMapper.deleteBizProjectBuildById(id);
    }
}
