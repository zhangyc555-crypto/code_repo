package com.soft863.biz.service;

import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.request.BizAuxiliaryMaterialInOutStorageSaveVO;

import java.util.List;

/**
 * 辅材Service接口
 *
 * @author tianyakun
 * @date 2025-03-26
 */
public interface IBizAuxiliaryMaterialService
{
    /**
     * 查询辅材
     *
     * @param id 辅材主键
     * @return 辅材
     */
    public BizAuxiliaryMaterial selectBizAuxiliaryMaterialById(Long id);

    /**
     * 查询辅材列表
     *
     * @param bizAuxiliaryMaterial 辅材
     * @return 辅材集合
     */
    public List<BizAuxiliaryMaterial> selectBizAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    public List<BizAuxiliaryMaterial> getList(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    public List<BizAuxiliaryMaterial> getAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    /**
     * 新增辅材
     *
     * @param bizAuxiliaryMaterial 辅材
     * @return 结果
     */
    public int insertBizAuxiliaryMaterial(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    /**
     * 修改辅材
     *
     * @param bizAuxiliaryMaterial 辅材
     * @return 结果
     */
    public int updateBizAuxiliaryMaterial(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    public int updateStatus(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    /**
     * 批量删除辅材
     *
     * @param ids 需要删除的辅材主键集合
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialByIds(Long[] ids);

    /**
     * 删除辅材信息
     *
     * @param id 辅材主键
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialById(Long id);

    /**
     * 保存出入库
     * @param bizAuxiliaryMaterialInOutStorageSaveVO
     * @return
     */
    int saveInOutStorage(BizAuxiliaryMaterialInOutStorageSaveVO bizAuxiliaryMaterialInOutStorageSaveVO);
}
