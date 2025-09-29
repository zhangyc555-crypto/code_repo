package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizAuxiliaryMaterialClassification;

import java.util.List;

/**
 * 辅材分类Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-25
 */
public interface BizAuxiliaryMaterialClassificationMapper {
    /**
     * 查询辅材分类
     *
     * @param id 辅材分类主键
     * @return 辅材分类
     */
    public BizAuxiliaryMaterialClassification selectBizAuxiliaryMaterialClassificationById(Long id);

    /**
     * 查询辅材分类列表
     *
     * @param bizAuxiliaryMaterialClassification 辅材分类
     * @return 辅材分类集合
     */
    public List<BizAuxiliaryMaterialClassification> selectBizAuxiliaryMaterialClassificationList(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification);


    public List<BizAuxiliaryMaterialClassification> getBizAuxiliaryMaterialClassificationList(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification);


    public List<BizAuxiliaryMaterialClassification> selectAll(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification);

    /**
     * 新增辅材分类
     *
     * @param bizAuxiliaryMaterialClassification 辅材分类
     * @return 结果
     */
    public int insertBizAuxiliaryMaterialClassification(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification);

    /**
     * 修改辅材分类
     *
     * @param bizAuxiliaryMaterialClassification 辅材分类
     * @return 结果
     */
    public int updateBizAuxiliaryMaterialClassification(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification);

    public int updateByParentId(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification);

    /**
     * 删除辅材分类
     *
     * @param id 辅材分类主键
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialClassificationById(Long id);

    /**
     * 批量删除辅材分类
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialClassificationByIds(Long[] ids);

    /**
     * 辅材分类下拉列表
     * @param bizAuxiliaryMaterialClassification
     * @return
     */
    List<BizAuxiliaryMaterialClassification> getList(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification);

}
