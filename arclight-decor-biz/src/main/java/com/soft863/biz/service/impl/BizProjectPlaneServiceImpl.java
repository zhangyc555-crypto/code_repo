package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.project.BizProjectPlane;
import com.soft863.biz.mapper.BizProjectPlaneMapper;
import com.soft863.biz.service.IBizProjectPlaneService;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 项目管理_平面图Service业务层处理
 *
 * @author soft863
 * @date 2025-03-28
 */
@Service
public class BizProjectPlaneServiceImpl implements IBizProjectPlaneService
{
    @Autowired
    private BizProjectPlaneMapper bizProjectPlaneMapper;

    /**
     * 查询项目管理_平面图
     *
     * @param id 项目管理_平面图主键
     * @return 项目管理_平面图
     */
    @Override
    public BizProjectPlane selectBizProjectPlaneById(Long id)
    {
        return bizProjectPlaneMapper.selectBizProjectPlaneById(id);
    }

    /**
     * 查询项目管理_平面图列表
     *
     * @param bizProjectPlane 项目管理_平面图
     * @return 项目管理_平面图
     */
    @Override
    public List<BizProjectPlane> selectBizProjectPlaneList(BizProjectPlane bizProjectPlane)
    {
        return bizProjectPlaneMapper.selectBizProjectPlaneList(bizProjectPlane);
    }

    /**
     * 新增项目管理_平面图
     *
     * @param bizProjectPlane 项目管理_平面图
     * @return 结果
     */
    @Override
    public int insertBizProjectPlane(BizProjectPlane bizProjectPlane)
    {
        EntityUtils.setCreate(bizProjectPlane);
        return bizProjectPlaneMapper.insertBizProjectPlane(bizProjectPlane);
    }

    /**
     * 修改项目管理_平面图
     *
     * @param bizProjectPlane 项目管理_平面图
     * @return 结果
     */
    @Override
    public int updateBizProjectPlane(BizProjectPlane bizProjectPlane)
    {
        EntityUtils.setUpdate(bizProjectPlane);
        return bizProjectPlaneMapper.updateBizProjectPlane(bizProjectPlane);
    }

    /**
     * 批量删除项目管理_平面图
     *
     * @param ids 需要删除的项目管理_平面图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectPlaneByIds(Long[] ids)
    {
        return bizProjectPlaneMapper.deleteBizProjectPlaneByIds(ids);
    }

    /**
     * 删除项目管理_平面图信息
     *
     * @param id 项目管理_平面图主键
     * @return 结果
     */
    @Override
    public int deleteBizProjectPlaneById(Long id)
    {
        return bizProjectPlaneMapper.deleteBizProjectPlaneById(id);
    }
}
