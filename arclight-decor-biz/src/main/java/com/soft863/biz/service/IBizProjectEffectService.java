package com.soft863.biz.service;

import com.soft863.biz.domain.project.BizProjectEffect;

import java.util.List;

/**
 * 项目管理_效果图Service接口
 * 
 * @author soft863
 * @date 2025-03-28
 */
public interface IBizProjectEffectService 
{
    /**
     * 查询项目管理_效果图
     * 
     * @param id 项目管理_效果图主键
     * @return 项目管理_效果图
     */
    public BizProjectEffect selectBizProjectEffectById(Long id);

    /**
     * 查询项目管理_效果图列表
     * 
     * @param bizProjectEffect 项目管理_效果图
     * @return 项目管理_效果图集合
     */
    public List<BizProjectEffect> selectBizProjectEffectList(BizProjectEffect bizProjectEffect);

    /**
     * 新增项目管理_效果图
     * 
     * @param bizProjectEffect 项目管理_效果图
     * @return 结果
     */
    public int insertBizProjectEffect(BizProjectEffect bizProjectEffect);

    /**
     * 修改项目管理_效果图
     * 
     * @param bizProjectEffect 项目管理_效果图
     * @return 结果
     */
    public int updateBizProjectEffect(BizProjectEffect bizProjectEffect);

    /**
     * 批量删除项目管理_效果图
     * 
     * @param ids 需要删除的项目管理_效果图主键集合
     * @return 结果
     */
    public int deleteBizProjectEffectByIds(Long[] ids);

    /**
     * 删除项目管理_效果图信息
     * 
     * @param id 项目管理_效果图主键
     * @return 结果
     */
    public int deleteBizProjectEffectById(Long id);
}
