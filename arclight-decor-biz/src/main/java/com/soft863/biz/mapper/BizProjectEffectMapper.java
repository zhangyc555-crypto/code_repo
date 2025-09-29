package com.soft863.biz.mapper;

import com.soft863.biz.domain.project.BizProjectEffect;
import com.soft863.biz.domain.project.BizProjectPlane;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 项目管理_效果图Mapper接口
 * 
 * @author soft863
 * @date 2025-03-28
 */
public interface BizProjectEffectMapper 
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
     * 删除项目管理_效果图
     * 
     * @param id 项目管理_效果图主键
     * @return 结果
     */
    public int deleteBizProjectEffectById(Long id);

    /**
     * 批量删除项目管理_效果图
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizProjectEffectByIds(Long[] ids);

    public int deleteEffectByCode(String code);

    public List<BizProjectEffect> getEffectListByCode(@Param("projectCode") String projectCode);
}
