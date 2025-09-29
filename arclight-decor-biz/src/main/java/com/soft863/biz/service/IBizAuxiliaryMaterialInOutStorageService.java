package com.soft863.biz.service;

import java.util.List;
import com.soft863.biz.domain.BizAuxiliaryMaterialInOutStorage;

/**
 * 辅材出入库Service接口
 * 
 * @author tianyakun
 * @date 2025-03-31
 */
public interface IBizAuxiliaryMaterialInOutStorageService 
{
    /**
     * 查询辅材出入库
     * 
     * @param id 辅材出入库主键
     * @return 辅材出入库
     */
    public BizAuxiliaryMaterialInOutStorage selectBizAuxiliaryMaterialInOutStorageById(Long id);

    /**
     * 查询辅材出入库列表
     * 
     * @param bizAuxiliaryMaterialInOutStorage 辅材出入库
     * @return 辅材出入库集合
     */
    public List<BizAuxiliaryMaterialInOutStorage> selectBizAuxiliaryMaterialInOutStorageList(BizAuxiliaryMaterialInOutStorage bizAuxiliaryMaterialInOutStorage);

    /**
     * 新增辅材出入库
     * 
     * @param bizAuxiliaryMaterialInOutStorage 辅材出入库
     * @return 结果
     */
    public int insertBizAuxiliaryMaterialInOutStorage(BizAuxiliaryMaterialInOutStorage bizAuxiliaryMaterialInOutStorage);

    /**
     * 修改辅材出入库
     * 
     * @param bizAuxiliaryMaterialInOutStorage 辅材出入库
     * @return 结果
     */
    public int updateBizAuxiliaryMaterialInOutStorage(BizAuxiliaryMaterialInOutStorage bizAuxiliaryMaterialInOutStorage);

    /**
     * 批量删除辅材出入库
     * 
     * @param ids 需要删除的辅材出入库主键集合
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialInOutStorageByIds(Long[] ids);

    /**
     * 删除辅材出入库信息
     * 
     * @param id 辅材出入库主键
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialInOutStorageById(Long id);
}
