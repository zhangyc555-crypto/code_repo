package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.BizOrderProduct;
import com.soft863.biz.domain.project.BizProjectOfferDetail;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 辅材Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-26
 */
public interface BizAuxiliaryMaterialMapper {
    /**
     * 查询辅材
     *
     * @param id 辅材主键
     * @return 辅材
     */
    public BizAuxiliaryMaterial selectBizAuxiliaryMaterialById(Long id);

    public BizAuxiliaryMaterial selectBizAuxiliaryMaterialDetail(Long id);

    /**
     * 查询辅材列表
     *
     * @param bizAuxiliaryMaterial 辅材
     * @return 辅材集合
     */
    public List<BizAuxiliaryMaterial> selectBizAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    public List<BizAuxiliaryMaterial> getBizAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    public List<BizAuxiliaryMaterial> getAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    public BizAuxiliaryMaterial getAuxiliaryInfo(@Param("supplierId") Long supplierId,
                                                 @Param("materialName") String materialName);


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

    public int updateBySelectionTypeId(BizAuxiliaryMaterial bizAuxiliaryMaterial);

    /**
     * 删除辅材
     *
     * @param id 辅材主键
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialById(Long id);

    /**
     * 批量删除辅材
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizAuxiliaryMaterialByIds(Long[] ids);

    Long selectCount();

    List<BizAuxiliaryMaterial> selectListByParam(@Param("list") List<BizProjectOfferDetail> auxiliaryMaterialList);


    int batchUpdate(@Param("list") List<BizOrderProduct> bizProductList, @Param("updateBy")String updateBy);

    List<BizAuxiliaryMaterial> selectByStocks(@Param("warningStocks")Integer warningStocks);
}
