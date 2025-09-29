package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizProjectBuildHandbook;
import com.soft863.biz.domain.project.BizProjectEffect;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_施工图Mapper接口
 * 
 * @author soft863
 * @date 2025-03-31
 */
public interface BizProjectBuildHandbookMapper 
{
    /**
     * 查询项目管理_施工图
     * 
     * @param id 项目管理_施工图主键
     * @return 项目管理_施工图
     */
    public BizProjectBuildHandbook selectBizProjectBuildHandbookById(Long id);

    /**
     * 查询项目管理_施工图列表
     * 
     * @param bizProjectBuildHandbook 项目管理_施工图
     * @return 项目管理_施工图集合
     */
    public List<BizProjectBuildHandbook> selectBizProjectBuildHandbookList(BizProjectBuildHandbook bizProjectBuildHandbook);

    /**
     * 新增项目管理_施工图
     * 
     * @param bizProjectBuildHandbook 项目管理_施工图
     * @return 结果
     */
    public int insertBizProjectBuildHandbook(BizProjectBuildHandbook bizProjectBuildHandbook);

    /**
     * 修改项目管理_施工图
     * 
     * @param bizProjectBuildHandbook 项目管理_施工图
     * @return 结果
     */
    public int updateBizProjectBuildHandbook(BizProjectBuildHandbook bizProjectBuildHandbook);

    /**
     * 删除项目管理_施工图
     * 
     * @param id 项目管理_施工图主键
     * @return 结果
     */
    public int deleteBizProjectBuildHandbookById(Long id);

    /**
     * 批量删除项目管理_施工图
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProjectBuildHandbookByIds(Long[] ids);

    public int deleteHandbookByCode(String code);

    public List<BizProjectBuildHandbook> getHandbookListByCode(@Param("projectCode") String projectCode);
}
