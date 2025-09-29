package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.project.BizProjectBuildHandbook;
import com.soft863.biz.mapper.BizProjectBuildHandbookMapper;
import com.soft863.biz.service.IBizProjectBuildHandbookService;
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
public class BizProjectBuildHandbookServiceImpl implements IBizProjectBuildHandbookService
{
    @Autowired
    private BizProjectBuildHandbookMapper bizProjectBuildHandbookMapper;

    /**
     * 查询项目管理_施工图
     *
     * @param id 项目管理_施工图主键
     * @return 项目管理_施工图
     */
    @Override
    public BizProjectBuildHandbook selectBizProjectBuildHandbookById(Long id)
    {
        return bizProjectBuildHandbookMapper.selectBizProjectBuildHandbookById(id);
    }

    /**
     * 查询项目管理_施工图列表
     *
     * @param bizProjectBuildHandbook 项目管理_施工图
     * @return 项目管理_施工图
     */
    @Override
    public List<BizProjectBuildHandbook> selectBizProjectBuildHandbookList(BizProjectBuildHandbook bizProjectBuildHandbook)
    {
        return bizProjectBuildHandbookMapper.selectBizProjectBuildHandbookList(bizProjectBuildHandbook);
    }

    /**
     * 新增项目管理_施工图
     *
     * @param bizProjectBuildHandbook 项目管理_施工图
     * @return 结果
     */
    @Override
    public int insertBizProjectBuildHandbook(BizProjectBuildHandbook bizProjectBuildHandbook)
    {
        EntityUtils.setCreate(bizProjectBuildHandbook);
        return bizProjectBuildHandbookMapper.insertBizProjectBuildHandbook(bizProjectBuildHandbook);
    }

    /**
     * 修改项目管理_施工图
     *
     * @param bizProjectBuildHandbook 项目管理_施工图
     * @return 结果
     */
    @Override
    public int updateBizProjectBuildHandbook(BizProjectBuildHandbook bizProjectBuildHandbook)
    {
        EntityUtils.setUpdate(bizProjectBuildHandbook);
        return bizProjectBuildHandbookMapper.updateBizProjectBuildHandbook(bizProjectBuildHandbook);
    }

    /**
     * 批量删除项目管理_施工图
     *
     * @param ids 需要删除的项目管理_施工图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectBuildHandbookByIds(Long[] ids)
    {
        return bizProjectBuildHandbookMapper.deleteBizProjectBuildHandbookByIds(ids);
    }

    /**
     * 删除项目管理_施工图信息
     *
     * @param id 项目管理_施工图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectBuildHandbookById(Long id)
    {
        return bizProjectBuildHandbookMapper.deleteBizProjectBuildHandbookById(id);
    }
}
