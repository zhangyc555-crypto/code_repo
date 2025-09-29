package com.soft863.biz.service.impl;

import com.alibaba.fastjson2.JSON;
import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.domain.BizProductClassification;
import com.soft863.biz.domain.BizProductInOutStorage;
import com.soft863.biz.domain.request.BizProductInOutStorageSaveVO;
import com.soft863.biz.mapper.BizProductClassificationMapper;
import com.soft863.biz.mapper.BizProductInOutStorageMapper;
import com.soft863.biz.mapper.BizProductMapper;
import com.soft863.biz.mapper.BizShoppingCartMapper;
import com.soft863.biz.service.IBizProductService;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.StringUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.mapper.SysUserMapper;
import com.soft863.system.service.IPush;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 商品Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-06
 */
@Service
public class BizProductServiceImpl implements IBizProductService {
    private final static Logger logger = LoggerFactory.getLogger(BizProductServiceImpl.class);

    @Resource
    private BizProductMapper bizProductMapper;
    @Value("${role.supplier:}")
    private String supplier;
    @Resource
    private BizProductInOutStorageMapper bizProductInOutStorageMapper;
    @Resource
    private BizProductClassificationMapper bizProductClassificationMapper;
    @Resource
    private BizShoppingCartMapper bizShoppingCartMapper;

    @Value("${role.operate:}")
    private String operate;

    @Resource
    private SysUserMapper sysUserMapper;

    @Autowired
    private IPush push;
    /**
     * 查询商品
     *
     * @param id 商品主键
     * @return 商品
     */
    @Override
    public BizProduct selectBizProductById(Long id) {
        return bizProductMapper.selectBizProductDetail(id);
    }

    /**
     * 客户获取商品详细信息
     * @param id
     * @return
     */
    @Override
    public BizProduct selectProductInfo(Long id) {
        Long clientId=null;
        try {
            clientId = SecurityUtils.getLoginUser().getClientId();;
        } catch (Exception ignored) {
        }
        BizProduct bizProduct = bizProductMapper.selectProductInfo(id,clientId);
        if (bizProduct==null){
            throw new ServiceException("商品不存在");
        }
        if (clientId==null){
            return bizProduct;
        }
        //获取购物车商品数量
        bizProduct.setShoppingCartProductCount(bizShoppingCartMapper.selectShoppingCartProductCount(clientId));
        return bizProduct;
    }

    /**
     * 查询商品列表
     *
     * @param bizProduct 商品
     * @return 商品
     */
    @Override
    public List<BizProduct> selectBizProductList(BizProduct bizProduct) {
        if (SecurityUtils.haveRole(supplier)){
            //供应商只能看自己的
            bizProduct.setSupplierUserId(SecurityUtils.getUserId());
        }
        return bizProductMapper.selectBizProductList(bizProduct);
    }

    /**
     * 供应商查询商品列表
     * @param bizProduct 商品
     * @return
     */
    @Override
    public List<BizProduct> getList(BizProduct bizProduct) {
        if (SecurityUtils.haveRole(supplier)){
            //供应商只能看自己的
            bizProduct.setSupplierUserId(SecurityUtils.getUserId());
        }
        return bizProductMapper.selectBizProductList(bizProduct);
    }

    @Override
    public List<BizProduct> getProductList(BizProduct bizProduct) {
        //供应商只能看自己的
        bizProduct.setSupplierUserId(SecurityUtils.getUserId());
        return bizProductMapper.getProductList(bizProduct);
    }

    /**
     * 新增商品
     *
     * @param bizProduct 商品
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizProduct(BizProduct bizProduct) {
        EntityUtils.setCreate(bizProduct);
        //商品编号
        bizProduct.setProductNo(getCode());
        //获取供应商用户userId和供应商id
        SysUser user = SecurityUtils.getLoginUser().getUser();
        bizProduct.setSupplierUserId(user.getUserId());
        bizProduct.setSupplierId(user.getSupplierId());
        int result = bizProductMapper.insertBizProduct(bizProduct);
        if (result>0){
            productAddPush(bizProduct);
        }
        return result;
    }

    /**
     * 商品新增发送消息提醒
     * @param bizProduct
     */
    private void productAddPush(BizProduct bizProduct) {
        try {
            List<SysUser> operateUserList = sysUserMapper.selectUserListByRoleName(operate,null);
            if (CollectionUtils.isEmpty(operateUserList)){
                return;
            }
            PushVo pushVo = PushVo.builder()
                    .templateEnum(MessageTemplateEnum.PRODUCT_ADD).senderId(SecurityUtils.getUserId())
                    .extraContent(String.format("商品编号：%s",bizProduct.getProductNo()))
                    .build();
            List<PushVo.TargetUserInfo> targetUserInfoList = operateUserList.stream().map(p-> new PushVo.TargetUserInfo(p.getOpenId(),p.getUserId(),p.getPhonenumber(),null, MessageTargetUserType.OPERATE, Collections.singletonList(MessageType.NOTICE))).collect(Collectors.toList());
            pushVo.setTargetUserInfoList(targetUserInfoList);
            push.push(pushVo);
        } catch (Exception e) {
            logger.error("商品新增提醒发送消息失败,商品:{}", JSON.toJSONString(bizProduct), e);
        }
    }

    /**
     * 商品变更发送消息提醒
     * @param bizProduct
     */
    private void productUpdatePush(BizProduct bizProduct) {
        try {
            List<SysUser> operateUserList = sysUserMapper.selectUserListByRoleName(operate,null);
            if (CollectionUtils.isEmpty(operateUserList)){
                return;
            }
            PushVo pushVo = PushVo.builder()
                    .templateEnum(MessageTemplateEnum.PRODUCT_UPDATE).senderId(SecurityUtils.getUserId())
                    .extraContent(String.format("商品编号：%s",bizProduct.getProductNo()))
                    .build();
            List<PushVo.TargetUserInfo> targetUserInfoList = operateUserList.stream().map(p-> new PushVo.TargetUserInfo(p.getOpenId(),p.getUserId(),p.getPhonenumber(),null, MessageTargetUserType.OPERATE, Collections.singletonList(MessageType.NOTICE))).collect(Collectors.toList());
            pushVo.setTargetUserInfoList(targetUserInfoList);
            push.push(pushVo);
        } catch (Exception e) {
            logger.error("商品变更提醒发送消息失败,商品:{}", JSON.toJSONString(bizProduct), e);
        }
    }

    /**
     * 生成商品编号
     * @return
     */
    private String getCode(){
        Long count= bizProductMapper.selectCount();
        return String.format(CodeFormatEnum.PRODUCT_NO.getCode(), count+1);
    }

    /**
     * 修改商品
     *
     * @param bizProduct 商品
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizProduct(BizProduct bizProduct) {
        EntityUtils.setUpdate(bizProduct);
        int result = bizProductMapper.updateBizProduct(bizProduct);
        if (result>0){
            productUpdatePush(bizProduct);
        }
        return result;
    }

    /**
     * 商品上下架
     * @param bizProduct
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateStatus(BizProduct bizProduct) {
        //商品分类的状态为下架,商品状态不能改为上架
        if (AuxiliaryMaterialStatusEnum.ENABLE.getCode().equals(bizProduct.getStatus())){
            BizProductClassification productClassification = bizProductClassificationMapper.selectBizProductClassificationById(bizProductMapper.selectBizProductById(bizProduct.getId()).getClassificationId());
            if (AuxiliaryMaterialStatusEnum.DISABLE.getCode().equals(productClassification.getStatus())){
                throw new ServiceException("商品分类状态为下架,商品状态不能改为上架");
            }
        }
        EntityUtils.setUpdate(bizProduct);
        return bizProductMapper.updateBizProduct(bizProduct);
    }

    /**
     * 客户查询商品列表
     * @param bizProduct
     * @return
     */
    @Override
    public List<BizProduct> productList(BizProduct bizProduct) {
        if (!StringUtils.isBlank(bizProduct.getPriceRange())){
            ProductPriceRangeEnum priceRangeEnum = ProductPriceRangeEnum.getByCode(bizProduct.getPriceRange());
            if (priceRangeEnum!=null){
                bizProduct.setPriceMax(priceRangeEnum.getMax());
                bizProduct.setPriceMin(priceRangeEnum.getMin());
            }
        }
        return bizProductMapper.productList(bizProduct);
    }

    /**
     * 供应商列表
     * @return
     */
    @Override
    public List<BizProduct> supplierList() {
        return bizProductMapper.supplierList();
    }

    /**
     * 批量删除商品
     *
     * @param ids 需要删除的商品主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizProductByIds(Long[] ids) {
        return bizProductMapper.deleteBizProductByIds(ids);
    }

    /**
     * 删除商品信息
     *
     * @param id 商品主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizProductById(Long id) {
        return bizProductMapper.deleteBizProductById(id);
    }

    /**
     * 保存出入库
     * @param bizProductInOutStorageSaveVO
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int saveInOutStorage(BizProductInOutStorageSaveVO bizProductInOutStorageSaveVO) {
        BizProduct searchParam=new BizProduct();
        List<BizProductInOutStorage> inOutStorageList = bizProductInOutStorageSaveVO.getInOutStorageList();
        searchParam.setIdList(inOutStorageList.stream().map(BizProductInOutStorage::getProductId).collect(Collectors.toList()));
        List<BizProduct> productList = bizProductMapper.getProductList(searchParam);
        if (CollectionUtils.isEmpty(productList)){
            throw new ServiceException("商品不存在");
        }
        //商品信息map key:商品id value:商品信息
        Map<Long, BizProduct> productMap = productList.stream().collect(Collectors.toMap(BizProduct::getId, v -> v));
        for (BizProductInOutStorage inOutStorage : inOutStorageList) {
            if (!productMap.containsKey(inOutStorage.getProductId())){
                throw new ServiceException("商品不存在");
            }
            //校验出入库数量
            if (inOutStorage.getInStorageQuantity()==0&&inOutStorage.getOutStorageQuantity()==0){
                continue;
            }
            BizProduct product = productMap.get(inOutStorage.getProductId());
            if (product.getStocks()+inOutStorage.getInStorageQuantity() < inOutStorage.getOutStorageQuantity()){
                throw new ServiceException("操作失败,库存数量不能小于0");
            }
            product.setStocks(product.getStocks()+inOutStorage.getInStorageQuantity()-inOutStorage.getOutStorageQuantity());
            //编辑商品库存
            updateBizProduct(product);
        }
        inOutStorageList.forEach(EntityUtils::setCreate);
        //保存出入库记录
        if (!CollectionUtils.isEmpty(inOutStorageList)){
            inOutStorageList.forEach(EntityUtils::setCreate);
            //保存出入库记录
            return bizProductInOutStorageMapper.batchInsertBizProductInOutStorage(inOutStorageList);
        }
        return Constants.NUM_ONE;
    }

    @Override
    /**收藏的商品列表**/
    public List<BizProduct> getCollectProductList(Long clientId){
        return bizProductMapper.getCollectProductList(clientId);
    }
}
