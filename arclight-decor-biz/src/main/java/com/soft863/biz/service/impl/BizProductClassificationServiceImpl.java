package com.soft863.biz.service.impl;

import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.BizProductClassification;
import com.soft863.biz.mapper.BizProductClassificationMapper;
import com.soft863.biz.mapper.BizProductMapper;
import com.soft863.biz.service.IBizProductClassificationService;
import com.soft863.common.enums.AuxiliaryMaterialStatusEnum;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.List;

/**
 * 商品分类Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-06
 */
@Service
public class BizProductClassificationServiceImpl implements IBizProductClassificationService {
    @Resource
    private BizProductClassificationMapper bizProductClassificationMapper;
    @Resource
    private BizProductMapper bizProductMapper;

    /**
     * 查询商品分类
     *
     * @param id 商品分类主键
     * @return 商品分类
     */
    @Override
    public BizProductClassification selectBizProductClassificationById(Long id) {
        return bizProductClassificationMapper.selectBizProductClassificationById(id);
    }

    /**
     * 查询商品分类列表
     *
     * @param bizProductClassification 商品分类
     * @return 商品分类
     */
    @Override
    public List<BizProductClassification> selectBizProductClassificationList(BizProductClassification bizProductClassification) {
        return bizProductClassificationMapper.selectBizProductClassificationList(bizProductClassification);
    }

    /**
     * 商品分类下拉列表
     * @param bizProductClassification
     * @return
     */
    @Override
    public List<BizProductClassification> getList(BizProductClassification bizProductClassification) {
        bizProductClassification.setStatus(AuxiliaryMaterialStatusEnum.ENABLE.getCode());
        return bizProductClassificationMapper.selectBizProductClassificationList(bizProductClassification);
    }

    /**
     * 新增商品分类
     *
     * @param bizProductClassification 商品分类
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizProductClassification(BizProductClassification bizProductClassification) {
        //校验重复
        verifyRepeat(bizProductClassification);
        EntityUtils.setCreate(bizProductClassification);
        return bizProductClassificationMapper.insertBizProductClassification(bizProductClassification);
    }

    /**
     * 校验重复
     * @param bizProductClassification
     */
    private void verifyRepeat(BizProductClassification bizProductClassification) {
        List<BizProductClassification> list = bizProductClassificationMapper.getBizProductClassificationList(bizProductClassification);
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        throw new ServiceException("商品分类已存在");
    }

    /**
     * 修改商品分类
     *
     * @param bizProductClassification 商品分类
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizProductClassification(BizProductClassification bizProductClassification) {
        //校验重复
        verifyRepeat(bizProductClassification);
        BizProductClassification oldClassification = bizProductClassificationMapper.selectBizProductClassificationById(bizProductClassification.getId());
        //状态从启用改为停用时,对应的商品要下架
        if (AuxiliaryMaterialStatusEnum.ENABLE.getCode().equals(oldClassification.getStatus())
                && AuxiliaryMaterialStatusEnum.DISABLE.getCode().equals(bizProductClassification.getStatus())){
            updateProductStatus(bizProductClassification);
        }
        EntityUtils.setUpdate(bizProductClassification);
        return bizProductClassificationMapper.updateBizProductClassification(bizProductClassification);
    }

    /**
     * 修改商品分类状态
     * @param bizProductClassification
     */
    private void updateProductStatus(BizProductClassification bizProductClassification) {
        BizProduct bizProduct=new BizProduct();
        bizProduct.setClassificationId(bizProductClassification.getId());
        bizProduct.setStatus(AuxiliaryMaterialStatusEnum.DISABLE.getCode());
        bizProductMapper.updateByClassification(bizProduct);
    }

    /**
     * 修改商品分类状态
     * @param bizProductClassification
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateStatus(BizProductClassification bizProductClassification) {
        BizProductClassification oldClassification = bizProductClassificationMapper.selectBizProductClassificationById(bizProductClassification.getId());
        //状态从启用改为停用时,对应的商品要下架
        if (AuxiliaryMaterialStatusEnum.ENABLE.getCode().equals(oldClassification.getStatus())
                && AuxiliaryMaterialStatusEnum.DISABLE.getCode().equals(bizProductClassification.getStatus())){
            BizProduct bizProduct=new BizProduct();
            bizProduct.setClassificationId(bizProductClassification.getId());
            bizProduct.setStatus(AuxiliaryMaterialStatusEnum.DISABLE.getCode());
            bizProductMapper.updateByClassification(bizProduct);
        }
        EntityUtils.setUpdate(bizProductClassification);
        return bizProductClassificationMapper.updateBizProductClassification(bizProductClassification);
    }

    /**
     * 批量删除商品分类
     *
     * @param ids 需要删除的商品分类主键
     * @return 结果
     */
    @Override
    public int deleteBizProductClassificationByIds(Long[] ids) {
        return bizProductClassificationMapper.deleteBizProductClassificationByIds(ids);
    }

    /**
     * 删除商品分类信息
     *
     * @param id 商品分类主键
     * @return 结果
     */
    @Override
    public int deleteBizProductClassificationById(Long id) {
        return bizProductClassificationMapper.deleteBizProductClassificationById(id);
    }
}
