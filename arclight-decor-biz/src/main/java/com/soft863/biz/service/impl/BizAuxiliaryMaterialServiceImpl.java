package com.soft863.biz.service.impl;

import com.alibaba.fastjson2.JSON;
import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.BizAuxiliaryMaterialClassification;
import com.soft863.biz.domain.BizAuxiliaryMaterialInOutStorage;
import com.soft863.biz.domain.request.BizAuxiliaryMaterialInOutStorageSaveVO;
import com.soft863.biz.mapper.BizAuxiliaryMaterialClassificationMapper;
import com.soft863.biz.mapper.BizAuxiliaryMaterialInOutStorageMapper;
import com.soft863.biz.mapper.BizAuxiliaryMaterialMapper;
import com.soft863.biz.service.IBizAuxiliaryMaterialService;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.SecurityUtils;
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
 * 辅材Service业务层处理
 *
 * @author tianyakun
 * @date 2025-03-26
 */
@Service
public class BizAuxiliaryMaterialServiceImpl implements IBizAuxiliaryMaterialService {
    private final static Logger logger = LoggerFactory.getLogger(BizAuxiliaryMaterialServiceImpl.class);
    @Resource
    private BizAuxiliaryMaterialMapper bizAuxiliaryMaterialMapper;

    @Resource
    private BizAuxiliaryMaterialInOutStorageMapper bizAuxiliaryMaterialInOutStorageMapper;

    @Resource
    private BizAuxiliaryMaterialClassificationMapper bizAuxiliaryMaterialClassificationMapper;


    @Value("${role.supplier:}")
    private String supplier;

    @Value("${role.operate:}")
    private String operate;

    @Resource
    private SysUserMapper sysUserMapper;
    @Autowired
    private IPush push;
    /**
     * 查询辅材
     *
     * @param id 辅材主键
     * @return 辅材
     */
    @Override
    public BizAuxiliaryMaterial selectBizAuxiliaryMaterialById(Long id) {
        return bizAuxiliaryMaterialMapper.selectBizAuxiliaryMaterialDetail(id);
    }

    /**
     * 查询辅材列表
     *
     * @param bizAuxiliaryMaterial 辅材
     * @return 辅材
     */
    @Override
    public List<BizAuxiliaryMaterial> selectBizAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        //供应商只能看自己的
        if (SecurityUtils.haveRole(supplier)){
            bizAuxiliaryMaterial.setSupplierUserId(SecurityUtils.getUserId());
        }
        return bizAuxiliaryMaterialMapper.selectBizAuxiliaryMaterialList(bizAuxiliaryMaterial);
    }

    /**
     * 供应商查询辅材列表
     * @param bizAuxiliaryMaterial
     * @return
     */
    @Override
    public List<BizAuxiliaryMaterial> getList(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        //供应商只能看自己的
        bizAuxiliaryMaterial.setSupplierUserId(SecurityUtils.getUserId());
        return bizAuxiliaryMaterialMapper.selectBizAuxiliaryMaterialList(bizAuxiliaryMaterial);
    }

    /**
     * 库存管理获取辅材列表
     * @param bizAuxiliaryMaterial
     * @return
     */
    @Override
    public List<BizAuxiliaryMaterial> getAuxiliaryMaterialList(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        //供应商只能看自己的
        bizAuxiliaryMaterial.setSupplierUserId(SecurityUtils.getUserId());
        return bizAuxiliaryMaterialMapper.getAuxiliaryMaterialList(bizAuxiliaryMaterial);
    }

    /**
     * 新增辅材
     *
     * @param bizAuxiliaryMaterial 辅材
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizAuxiliaryMaterial(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        EntityUtils.setCreate(bizAuxiliaryMaterial);
        //辅材编号
        bizAuxiliaryMaterial.setAuxiliaryMaterialNo(getCode());
        //获取供应商用户userId和供应商id
        SysUser user = SecurityUtils.getLoginUser().getUser();
        bizAuxiliaryMaterial.setSupplierUserId(user.getUserId());
        bizAuxiliaryMaterial.setSupplierId(user.getSupplierId());
        int result = bizAuxiliaryMaterialMapper.insertBizAuxiliaryMaterial(bizAuxiliaryMaterial);
        if (result>0){
            //发送消息
            auxiliaryMaterialAddPush(bizAuxiliaryMaterial);
        }
        return result;
    }

    /**
     * 辅材新增发送消息提醒
     * @param bizAuxiliaryMaterial
     */
    private void auxiliaryMaterialAddPush(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        try {
            List<SysUser> operateUserList = sysUserMapper.selectUserListByRoleName(operate,null);
            if (CollectionUtils.isEmpty(operateUserList)){
                return;
            }
            PushVo pushVo = PushVo.builder()
                    .templateEnum(MessageTemplateEnum.AUXILIARY_MATERIAL_ADD).senderId(SecurityUtils.getUserId())
                    .extraContent(String.format("辅材编号：%s",bizAuxiliaryMaterial.getAuxiliaryMaterialNo()))
                    .build();
            List<PushVo.TargetUserInfo> targetUserInfoList = operateUserList.stream().map(p-> new PushVo.TargetUserInfo(p.getOpenId(),p.getUserId(),p.getPhonenumber(),null, MessageTargetUserType.OPERATE, Collections.singletonList(MessageType.NOTICE))).collect(Collectors.toList());
            pushVo.setTargetUserInfoList(targetUserInfoList);
            push.push(pushVo);
        } catch (Exception e) {
            logger.error("辅材新增提醒发送消息失败,辅材:{}", JSON.toJSONString(bizAuxiliaryMaterial), e);
        }
    }

    /**
     * 辅材变更发送消息提醒
     * @param bizAuxiliaryMaterial
     */
    private void auxiliaryMaterialUpdatePush(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        try {
            List<SysUser> operateUserList = sysUserMapper.selectUserListByRoleName(operate,null);
            if (CollectionUtils.isEmpty(operateUserList)){
                return;
            }
            PushVo pushVo = PushVo.builder()
                    .templateEnum(MessageTemplateEnum.AUXILIARY_MATERIAL_UPDATE).senderId(SecurityUtils.getUserId())
                    .extraContent(String.format("辅材编号：%s",bizAuxiliaryMaterial.getAuxiliaryMaterialNo()))
                    .build();
            List<PushVo.TargetUserInfo> targetUserInfoList = operateUserList.stream().map(p-> new PushVo.TargetUserInfo(p.getOpenId(),p.getUserId(),p.getPhonenumber(),null, MessageTargetUserType.OPERATE, Collections.singletonList(MessageType.NOTICE))).collect(Collectors.toList());
            pushVo.setTargetUserInfoList(targetUserInfoList);
            push.push(pushVo);
        } catch (Exception e) {
            logger.error("辅材变更提醒发送消息失败,辅材:{}", JSON.toJSONString(bizAuxiliaryMaterial), e);
        }
    }

    /**
     * 生成辅材编号
     * @return
     */
    private String getCode(){
        Long count= bizAuxiliaryMaterialMapper.selectCount();
        return String.format(CodeFormatEnum.AUXILIARY_MATERIAL_NO.getCode(), count+1);
    }

    /**
     * 校验重复
     *
     * @param bizAuxiliaryMaterial
     */
    private void verifyRepeat(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        List<BizAuxiliaryMaterial> list = bizAuxiliaryMaterialMapper.getBizAuxiliaryMaterialList(bizAuxiliaryMaterial);
        if (CollectionUtils.isEmpty(list)) {
            return;
        }
        throw new ServiceException("商品名称已存在");
    }

    /**
     * 修改辅材
     *
     * @param bizAuxiliaryMaterial 辅材
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizAuxiliaryMaterial(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        EntityUtils.setUpdate(bizAuxiliaryMaterial);
        int result = bizAuxiliaryMaterialMapper.updateBizAuxiliaryMaterial(bizAuxiliaryMaterial);
        if (result>0){
            //发送消息
            auxiliaryMaterialUpdatePush(bizAuxiliaryMaterial);
        }
        return result;
    }

    /**
     * 辅材上下架
     * @param bizAuxiliaryMaterial
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateStatus(BizAuxiliaryMaterial bizAuxiliaryMaterial) {
        //辅材采购选材/分类的状态为下架,辅材状态不能改为上架
        if (AuxiliaryMaterialStatusEnum.ENABLE.getCode().equals(bizAuxiliaryMaterial.getStatus())){
            BizAuxiliaryMaterial auxiliaryMaterial = bizAuxiliaryMaterialMapper.selectBizAuxiliaryMaterialById(bizAuxiliaryMaterial.getId());
            BizAuxiliaryMaterialClassification selectionType = bizAuxiliaryMaterialClassificationMapper.selectBizAuxiliaryMaterialClassificationById(auxiliaryMaterial.getSelectionTypeId());
            if (AuxiliaryMaterialStatusEnum.DISABLE.getCode().equals(selectionType.getStatus())){
                throw new ServiceException("采购选材状态为下架,辅材状态不能改为上架");
            }
            BizAuxiliaryMaterialClassification classification = bizAuxiliaryMaterialClassificationMapper.selectBizAuxiliaryMaterialClassificationById(auxiliaryMaterial.getClassificationId());
            if (AuxiliaryMaterialStatusEnum.DISABLE.getCode().equals(classification.getStatus())){
                throw new ServiceException("辅材分类状态为下架,辅材状态不能改为上架");
            }
        }
        EntityUtils.setUpdate(bizAuxiliaryMaterial);
        return bizAuxiliaryMaterialMapper.updateBizAuxiliaryMaterial(bizAuxiliaryMaterial);
    }

    /**
     * 批量删除辅材
     *
     * @param ids 需要删除的辅材主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizAuxiliaryMaterialByIds(Long[] ids) {
        return bizAuxiliaryMaterialMapper.deleteBizAuxiliaryMaterialByIds(ids);
    }

    /**
     * 删除辅材信息
     *
     * @param id 辅材主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizAuxiliaryMaterialById(Long id) {
        return bizAuxiliaryMaterialMapper.deleteBizAuxiliaryMaterialById(id);
    }

    /**
     * 保存出入库
     * @param bizAuxiliaryMaterialInOutStorageSaveVO
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int saveInOutStorage(BizAuxiliaryMaterialInOutStorageSaveVO bizAuxiliaryMaterialInOutStorageSaveVO) {
        BizAuxiliaryMaterial searchParam=new BizAuxiliaryMaterial();
        List<BizAuxiliaryMaterialInOutStorage> inOutStorageList = bizAuxiliaryMaterialInOutStorageSaveVO.getInOutStorageList();
        searchParam.setIdList(inOutStorageList.stream().map(BizAuxiliaryMaterialInOutStorage::getAuxiliaryMaterialId).collect(Collectors.toList()));
        List<BizAuxiliaryMaterial> auxiliaryMaterialList = bizAuxiliaryMaterialMapper.getAuxiliaryMaterialList(searchParam);
        if (CollectionUtils.isEmpty(auxiliaryMaterialList)){
            throw new ServiceException("辅材不存在");
        }
        //辅材信息map key:辅材id value:辅材信息
        Map<Long, BizAuxiliaryMaterial> auxiliaryMaterialMap = auxiliaryMaterialList.stream().collect(Collectors.toMap(BizAuxiliaryMaterial::getId, v -> v));
        for (BizAuxiliaryMaterialInOutStorage inOutStorage : inOutStorageList) {
            if (!auxiliaryMaterialMap.containsKey(inOutStorage.getAuxiliaryMaterialId())){
                throw new ServiceException("辅材不存在");
            }
            //校验出入库数量
            if (inOutStorage.getInStorageQuantity()==0&&inOutStorage.getOutStorageQuantity()==0){
                continue;
            }
            BizAuxiliaryMaterial auxiliaryMaterial = auxiliaryMaterialMap.get(inOutStorage.getAuxiliaryMaterialId());
            if (auxiliaryMaterial.getStocks()+inOutStorage.getInStorageQuantity() < inOutStorage.getOutStorageQuantity()){
                throw new ServiceException("操作失败,库存数量不能小于0");
            }
            auxiliaryMaterial.setStocks(auxiliaryMaterial.getStocks()+inOutStorage.getInStorageQuantity()-inOutStorage.getOutStorageQuantity());
            /**出库数量**/
            auxiliaryMaterial.setSales(auxiliaryMaterial.getSales()+inOutStorage.getOutStorageQuantity());
            //编辑辅材库存
            updateBizAuxiliaryMaterial(auxiliaryMaterial);
        }
        if (!CollectionUtils.isEmpty(inOutStorageList)){
            inOutStorageList.forEach(EntityUtils::setCreate);
            //保存出入库记录
            return bizAuxiliaryMaterialInOutStorageMapper.batchInsertBizAuxiliaryMaterialInOutStorage(inOutStorageList);
        }
        return Constants.NUM_ONE;
    }
}
