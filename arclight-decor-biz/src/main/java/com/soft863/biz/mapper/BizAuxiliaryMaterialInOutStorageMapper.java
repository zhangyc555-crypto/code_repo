package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizAuxiliaryMaterialInOutStorage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 辅材出入库Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-31
 */
public interface BizAuxiliaryMaterialInOutStorageMapper {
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

    public int batchInsertBizAuxiliaryMaterialInOutStorage(@Param("list") List<BizAuxiliaryMaterialInOutStorage> list);

    /**
     * 修改辅材出入库
     *
     * @param bizAuxiliaryMaterialInOutStorage 辅材出入库
     * @return 结果
     */
    public int updateBizAuxiliaryMaterialInOutStorage(BizAuxiliaryMaterialInOutStorage bizAuxiliaryMaterialInOutStorage);

    /**
     * 删除辅材出入库
     *
     * @param id 辅材出入库主键
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialInOutStorageById(Long id);

    /**
     * 批量删除辅材出入库
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialInOutStorageByIds(Long[] ids);
}
