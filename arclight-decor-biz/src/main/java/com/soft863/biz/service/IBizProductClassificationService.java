package com.soft863.biz.service;

import com.soft863.biz.domain.BizProductClassification;

import java.util.List;

/**
 * 商品分类Service接口
 *
 * @author tianyakun
 * @date 2025-04-06
 */
public interface IBizProductClassificationService
{
    /**
     * 查询商品分类
     *
     * @param id 商品分类主键
     * @return 商品分类
     */
    public BizProductClassification selectBizProductClassificationById(Long id);

    /**
     * 查询商品分类列表
     *
     * @param bizProductClassification 商品分类
     * @return 商品分类集合
     */
    public List<BizProductClassification> selectBizProductClassificationList(BizProductClassification bizProductClassification);

    /**
     * 商品分类下拉列表
     * @param bizProductClassification
     * @return
     */
    public List<BizProductClassification> getList(BizProductClassification bizProductClassification);

    /**
     * 新增商品分类
     *
     * @param bizProductClassification 商品分类
     * @return 结果
     */
    public int insertBizProductClassification(BizProductClassification bizProductClassification);

    /**
     * 修改商品分类
     *
     * @param bizProductClassification 商品分类
     * @return 结果
     */
    public int updateBizProductClassification(BizProductClassification bizProductClassification);

    /**
     * 批量删除商品分类
     *
     * @param ids 需要删除的商品分类主键集合
     * @return 结果
     */
    public int deleteBizProductClassificationByIds(Long[] ids);

    /**
     * 删除商品分类信息
     *
     * @param id 商品分类主键
     * @return 结果
     */
    public int deleteBizProductClassificationById(Long id);

    /**
     * 修改商品分类状态
     * @param bizProductClassification
     * @return
     */
    int updateStatus(BizProductClassification bizProductClassification);
}
