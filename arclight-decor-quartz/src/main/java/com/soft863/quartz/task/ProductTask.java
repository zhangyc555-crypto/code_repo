package com.soft863.quartz.task;

import com.soft863.biz.domain.BizAuxiliaryMaterial;
import com.soft863.biz.domain.BizProduct;
import com.soft863.biz.mapper.BizAuxiliaryMaterialMapper;
import com.soft863.biz.mapper.BizProductMapper;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.enums.MessageTargetUserType;
import com.soft863.common.enums.MessageTemplateEnum;
import com.soft863.common.enums.MessageType;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.StringUtils;
import com.soft863.system.domain.vo.PushVo;
import com.soft863.system.mapper.SysUserMapper;
import com.soft863.system.service.IPush;
import com.soft863.system.service.ISysConfigService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/**
 * @Author tianyakun
 * @Date 2025/4/16 10:28
 * @Description 商品任务调度
 */
@Component("productTask")
public class ProductTask {

    private static final Logger logger = LoggerFactory.getLogger(ProductTask.class);


    @Resource
    private BizProductMapper bizProductMapper;
    @Resource
    private BizAuxiliaryMaterialMapper bizAuxiliaryMaterialMapper;
    @Autowired
    private IPush push;
    @Autowired
    private ISysConfigService configService;
    @Resource
    private SysUserMapper sysUserMapper;
    /**
     * 库存预警定时任务
     * 0 0 10 * * ?
     * 每天10:00执行
     */
    public void inventoryWarning(){
        logger.info("库存预警定时任务开始执行");
        String warningStocksStr = configService.selectConfigByKey(Constants.inventoryWarningItemKey);
        if (StringUtils.isBlank(warningStocksStr)){
            logger.info("未获取到库存预警参数,任务不执行");
            return;
        }
        Integer warningStocks;
        try {
            warningStocks = Integer.valueOf(warningStocksStr);
        } catch (NumberFormatException e) {
            logger.error("库存预警参数设置错误,当前设置值:{}",warningStocksStr);
            return;
        }
        if (warningStocks<0){
            logger.error("库存预警参数设置错误,当前设置值:{}",warningStocks);
            return;
        }
        //商品
        List<BizProduct> productList= bizProductMapper.selectByStocks(warningStocks);
        List<BizAuxiliaryMaterial> auxiliaryMaterialList= bizAuxiliaryMaterialMapper.selectByStocks(warningStocks);
        if (CollectionUtils.isEmpty(productList)&&CollectionUtils.isEmpty(auxiliaryMaterialList)){
            logger.info("库存预警定时任务执行完成,没有需要预警的商品");
            return;
        }
        for (BizProduct bizProduct : productList) {
            logger.info("开始执行发送商品库存预警消息\n商品编号:{}",bizProduct.getProductNo());
            try {
                msgPush(bizProduct.getProductName(),bizProduct.getSupplierUserId(),bizProduct.getStocks());
            } catch (Exception e) {
                logger.error("发送商品库存预警消息失败\n商品编号:{}\nmsg:{}\n",bizProduct.getProductNo(),e.getMessage(),e);
            }
        }
        for (BizAuxiliaryMaterial bizAuxiliaryMaterial : auxiliaryMaterialList) {
            logger.info("开始执行发送辅材库存预警消息\n辅材编号:{}",bizAuxiliaryMaterial.getAuxiliaryMaterialNo());
            try {
                msgPush(bizAuxiliaryMaterial.getAuxiliaryMaterialName(),bizAuxiliaryMaterial.getSupplierUserId(),bizAuxiliaryMaterial.getStocks());
            } catch (Exception e) {
                logger.error("发送辅材库存预警消息失败\n辅材编号:{}\nmsg:{}\n",bizAuxiliaryMaterial.getAuxiliaryMaterialNo(),e.getMessage(),e);
            }
        }
        logger.info("库存预警定时任务执行完成");
    }

    private void msgPush(String productName,Long supplierUserId,Long stocks) {
        SysUser supplierUser = sysUserMapper.selectUserByUserId(supplierUserId);
        if (supplierUser==null){
            throw new ServiceException("供应商不存在或已禁用");
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.INVENTORY_WARNING)
                .build();
        List<PushVo.TargetUserInfo> targetUserInfoList = Collections.singletonList(
                new PushVo.TargetUserInfo(supplierUser.getOpenId(),supplierUserId, supplierUser.getPhonenumber(), null, MessageTargetUserType.SUPPLIER, Arrays.asList(MessageType.NOTICE,MessageType.WE_COM_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        pushVo.setExtraContent(String.format("商品名称:%s；剩余库存量：%d",productName,stocks));
        push.push(pushVo);
    }
}
