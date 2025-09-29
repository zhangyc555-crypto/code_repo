package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.BizAuxiliaryMaterialClassification;
import com.soft863.biz.mapper.BizAuxiliaryMaterialClassificationMapper;
import com.soft863.biz.mapper.BizAuxiliaryMaterialMapper;
import com.soft863.biz.service.IBizAuxiliaryMaterialClassificationService;
import com.soft863.common.constant.Constants;
import com.soft863.common.enums.AuxiliaryMaterialStatusEnum;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 辅材分类Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-25
 */
@Service
public class BizAuxiliaryMaterialClassificationServiceImpl implements IBizAuxiliaryMaterialClassificationService {
    @Resource
    private BizAuxiliaryMaterialClassificationMapper bizAuxiliaryMaterialClassificationMapper;
    @Resource
    private BizAuxiliaryMaterialMapper bizAuxiliaryMaterialMapper;

    /**
     * 查询辅材分类
     *
     * @param id 辅材分类主键
     * @return 辅材分类
     */
    @Override
    public BizAuxiliaryMaterialClassification selectBizAuxiliaryMaterialClassificationById(Long id) {
        return bizAuxiliaryMaterialClassificationMapper.selectBizAuxiliaryMaterialClassificationById(id);
    }

    /**
     * 查询辅材分类列表
     *
     * @return 辅材分类
     * @param bizAuxiliaryMaterialClassification
     */
    @Override
    public List<BizAuxiliaryMaterialClassification> selectBizAuxiliaryMaterialClassificationList(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        return bizAuxiliaryMaterialClassificationMapper.selectAll(bizAuxiliaryMaterialClassification);
    }

    /**
     * 新增辅材分类
     *
     * @param bizAuxiliaryMaterialClassification 辅材分类
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizAuxiliaryMaterialClassification(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        //校验重复
        verifyRepeat(bizAuxiliaryMaterialClassification);
        EntityUtils.setCreate(bizAuxiliaryMaterialClassification);
        if (bizAuxiliaryMaterialClassification.getParentId()!=null&&!Long.valueOf(Constants.NUM_NEG_ONE).equals(bizAuxiliaryMaterialClassification.getParentId())){
            //层级默认为1级,parentId不为null并且不为-1,层级为二级
            bizAuxiliaryMaterialClassification.setLevel(Constants.NUM_TWO);
        }
        return bizAuxiliaryMaterialClassificationMapper.insertBizAuxiliaryMaterialClassification(bizAuxiliaryMaterialClassification);
    }

    /**
     * 校验重复
     * @param bizAuxiliaryMaterialClassification
     */
    private void verifyRepeat(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        List<BizAuxiliaryMaterialClassification> list = bizAuxiliaryMaterialClassificationMapper.getBizAuxiliaryMaterialClassificationList(bizAuxiliaryMaterialClassification);
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        throw new ServiceException("辅材分类已存在");
    }

    /**
     * 修改辅材分类
     *
     * @param bizAuxiliaryMaterialClassification 辅材分类
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizAuxiliaryMaterialClassification(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        BizAuxiliaryMaterialClassification oldClassification = bizAuxiliaryMaterialClassificationMapper.selectBizAuxiliaryMaterialClassificationById(bizAuxiliaryMaterialClassification.getId());
        //校验重复
        verifyRepeat(bizAuxiliaryMaterialClassification);
        EntityUtils.setUpdate(bizAuxiliaryMaterialClassification);
        int result = bizAuxiliaryMaterialClassificationMapper.updateBizAuxiliaryMaterialClassification(bizAuxiliaryMaterialClassification);
        if (result<=0){
            return result;
        }
        //状态从启用改为停用时,下级分类也要停用,对应的辅材要下架
        if (AuxiliaryMaterialStatusEnum.ENABLE.getCode().equals(oldClassification.getStatus())
        && AuxiliaryMaterialStatusEnum.DISABLE.getCode().equals(bizAuxiliaryMaterialClassification.getStatus())){
            //停用下级分类
            if (Constants.NUM_ONE.equals(oldClassification.getLevel())){
                BizAuxiliaryMaterialClassification updateParam=new BizAuxiliaryMaterialClassification();
                updateParam.setStatus(AuxiliaryMaterialStatusEnum.DISABLE.getCode());
                updateParam.setParentId(bizAuxiliaryMaterialClassification.getId());
                bizAuxiliaryMaterialClassificationMapper.updateByParentId(updateParam);
            }
            //下架辅材
            BizAuxiliaryMaterial auxiliaryMaterial=new BizAuxiliaryMaterial();
            auxiliaryMaterial.setSelectionTypeId(bizAuxiliaryMaterialClassification.getId());
            auxiliaryMaterial.setStatus(AuxiliaryMaterialStatusEnum.DISABLE.getCode());
            bizAuxiliaryMaterialMapper.updateBySelectionTypeId(auxiliaryMaterial);
        }
        return result;
    }

    /**
     * 批量删除辅材分类
     *
     * @param ids 需要删除的辅材分类主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizAuxiliaryMaterialClassificationByIds(Long[] ids) {
        return bizAuxiliaryMaterialClassificationMapper.deleteBizAuxiliaryMaterialClassificationByIds(ids);
    }

    /**
     * 删除辅材分类信息
     *
     * @param id 辅材分类主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizAuxiliaryMaterialClassificationById(Long id) {
        return bizAuxiliaryMaterialClassificationMapper.deleteBizAuxiliaryMaterialClassificationById(id);
    }

    /**
     * 辅材分类下拉列表
     * @param bizAuxiliaryMaterialClassification
     * @return
     */
    @Override
    public List<BizAuxiliaryMaterialClassification> getList(BizAuxiliaryMaterialClassification bizAuxiliaryMaterialClassification) {
        bizAuxiliaryMaterialClassification.setStatus(AuxiliaryMaterialStatusEnum.ENABLE.getCode());
        return bizAuxiliaryMaterialClassificationMapper.getList(bizAuxiliaryMaterialClassification);
    }
}
