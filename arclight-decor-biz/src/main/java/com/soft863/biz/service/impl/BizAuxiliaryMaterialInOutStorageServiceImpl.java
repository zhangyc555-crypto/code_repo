package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizAuxiliaryMaterialInOutStorage;
import com.soft863.biz.mapper.BizAuxiliaryMaterialInOutStorageMapper;
import com.soft863.biz.service.IBizAuxiliaryMaterialInOutStorageService;
import com.soft863.common.utils.DateUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * 辅材出入库Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-31
 */
@Service
public class BizAuxiliaryMaterialInOutStorageServiceImpl implements IBizAuxiliaryMaterialInOutStorageService
{
    @Resource
    private BizAuxiliaryMaterialInOutStorageMapper bizAuxiliaryMaterialInOutStorageMapper;

    /**
     * 查询辅材出入库
     *
     * @param id 辅材出入库主键
     * @return 辅材出入库
     */
    @Override
    public BizAuxiliaryMaterialInOutStorage selectBizAuxiliaryMaterialInOutStorageById(Long id)
    {
        return bizAuxiliaryMaterialInOutStorageMapper.selectBizAuxiliaryMaterialInOutStorageById(id);
    }

    /**
     * 查询辅材出入库列表
     *
     * @param bizAuxiliaryMaterialInOutStorage 辅材出入库
     * @return 辅材出入库
     */
    @Override
    public List<BizAuxiliaryMaterialInOutStorage> selectBizAuxiliaryMaterialInOutStorageList(BizAuxiliaryMaterialInOutStorage bizAuxiliaryMaterialInOutStorage)
    {
        return bizAuxiliaryMaterialInOutStorageMapper.selectBizAuxiliaryMaterialInOutStorageList(bizAuxiliaryMaterialInOutStorage);
    }

    /**
     * 新增辅材出入库
     *
     * @param bizAuxiliaryMaterialInOutStorage 辅材出入库
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizAuxiliaryMaterialInOutStorage(BizAuxiliaryMaterialInOutStorage bizAuxiliaryMaterialInOutStorage)
    {
        bizAuxiliaryMaterialInOutStorage.setCreateTime(DateUtils.getNowDate());
        return bizAuxiliaryMaterialInOutStorageMapper.insertBizAuxiliaryMaterialInOutStorage(bizAuxiliaryMaterialInOutStorage);
    }

    /**
     * 修改辅材出入库
     *
     * @param bizAuxiliaryMaterialInOutStorage 辅材出入库
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizAuxiliaryMaterialInOutStorage(BizAuxiliaryMaterialInOutStorage bizAuxiliaryMaterialInOutStorage)
    {
        bizAuxiliaryMaterialInOutStorage.setUpdateTime(DateUtils.getNowDate());
        return bizAuxiliaryMaterialInOutStorageMapper.updateBizAuxiliaryMaterialInOutStorage(bizAuxiliaryMaterialInOutStorage);
    }

    /**
     * 批量删除辅材出入库
     *
     * @param ids 需要删除的辅材出入库主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizAuxiliaryMaterialInOutStorageByIds(Long[] ids)
    {
        return bizAuxiliaryMaterialInOutStorageMapper.deleteBizAuxiliaryMaterialInOutStorageByIds(ids);
    }

    /**
     * 删除辅材出入库信息
     *
     * @param id 辅材出入库主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizAuxiliaryMaterialInOutStorageById(Long id)
    {
        return bizAuxiliaryMaterialInOutStorageMapper.deleteBizAuxiliaryMaterialInOutStorageById(id);
    }
}
