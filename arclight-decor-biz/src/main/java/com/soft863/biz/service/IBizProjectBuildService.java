package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizProjectBuild;

import java.util.List;

/**
 * 项目管理_施工图Service接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface IBizProjectBuildService 
{
    /**
     * 查询项目管理_施工图
     * 
     * @param id 项目管理_施工图主键
     * @return 项目管理_施工图
     */
    public BizProjectBuild selectBizProjectBuildById(Long id);

    /**
     * 查询项目管理_施工图列表
     * 
     * @param bizProjectBuild 项目管理_施工图
     * @return 项目管理_施工图集合
     */
    public List<BizProjectBuild> selectBizProjectBuildList(BizProjectBuild bizProjectBuild);

    /**
     * 新增项目管理_施工图
     * 
     * @param bizProjectBuild 项目管理_施工图
     * @return 结果
     */
    public int insertBizProjectBuild(BizProjectBuild bizProjectBuild);

    /**
     * 修改项目管理_施工图
     * 
     * @param bizProjectBuild 项目管理_施工图
     * @return 结果
     */
    public int updateBizProjectBuild(BizProjectBuild bizProjectBuild);

    /**
     * 批量删除项目管理_施工图
     * 
     * @param ids 需要删除的项目管理_施工图主键集合
     * @return 结果
     */
    public int deleteBizProjectBuildByIds(Long[] ids);

    /**
     * 删除项目管理_施工图信息
     * 
     * @param id 项目管理_施工图主键
     * @return 结果
     */
    public int deleteBizProjectBuildById(Long id);
}
