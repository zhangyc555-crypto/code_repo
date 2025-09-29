package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.project.BizProjectEffect;
import com.soft863.biz.mapper.BizProjectEffectMapper;
import com.soft863.biz.service.IBizProjectEffectService;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目管理_效果图Service业务层处理
 *
 * @author soft863
 * @date 2025-03-28
 */
@Service
public class BizProjectEffectServiceImpl implements IBizProjectEffectService
{
    @Autowired
    private BizProjectEffectMapper bizProjectEffectMapper;

    /**
     * 查询项目管理_效果图
     *
     * @param id 项目管理_效果图主键
     * @return 项目管理_效果图
     */
    @Override
    public BizProjectEffect selectBizProjectEffectById(Long id)
    {
        return bizProjectEffectMapper.selectBizProjectEffectById(id);
    }

    /**
     * 查询项目管理_效果图列表
     *
     * @param bizProjectEffect 项目管理_效果图
     * @return 项目管理_效果图
     */
    @Override
    public List<BizProjectEffect> selectBizProjectEffectList(BizProjectEffect bizProjectEffect)
    {
        return bizProjectEffectMapper.selectBizProjectEffectList(bizProjectEffect);
    }

    /**
     * 新增项目管理_效果图
     *
     * @param bizProjectEffect 项目管理_效果图
     * @return 结果
     */
    @Override
    public int insertBizProjectEffect(BizProjectEffect bizProjectEffect)
    {
        EntityUtils.setUpdate(bizProjectEffect);
        return bizProjectEffectMapper.insertBizProjectEffect(bizProjectEffect);
    }

    /**
     * 修改项目管理_效果图
     *
     * @param bizProjectEffect 项目管理_效果图
     * @return 结果
     */
    @Override
    public int updateBizProjectEffect(BizProjectEffect bizProjectEffect)
    {
        EntityUtils.setUpdate(bizProjectEffect);
        return bizProjectEffectMapper.updateBizProjectEffect(bizProjectEffect);
    }

    /**
     * 批量删除项目管理_效果图
     *
     * @param ids 需要删除的项目管理_效果图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectEffectByIds(Long[] ids)
    {
        return bizProjectEffectMapper.deleteBizProjectEffectByIds(ids);
    }

    /**
     * 删除项目管理_效果图信息
     *
     * @param id 项目管理_效果图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectEffectById(Long id)
    {
        return bizProjectEffectMapper.deleteBizProjectEffectById(id);
    }
}
