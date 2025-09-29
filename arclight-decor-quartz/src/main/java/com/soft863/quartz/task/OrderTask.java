package com.soft863.quartz.task;

import com.alibaba.fastjson2.JSON;
import com.soft863.biz.domain.BizOrder;
import com.soft863.biz.domain.BizOrderOperationRecord;
import com.soft863.biz.mapper.BizOrderMapper;
import com.soft863.biz.mapper.BizOrderOperationRecordMapper;
import com.soft863.common.constant.Constants;
import com.soft863.common.enums.OrderOperateDescEnum;
import com.soft863.common.enums.OrderOperatorEnum;
import com.soft863.common.enums.OrderStatusEnum;
import com.soft863.common.utils.uuid.EntityUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.time.LocalDate;
import java.time.ZoneId;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @Author tianyakun
 * @Date 2025/4/16 10:28
 * @Description 订单任务调度
 */
@Component("orderTask")
public class OrderTask {

    private static final Logger logger = LoggerFactory.getLogger(OrderTask.class);


    @Resource
    private BizOrderMapper bizOrderMapper;
    @Resource
    private BizOrderOperationRecordMapper bizOrderOperationRecordMapper;

    /**
     * 订单自动收货任务 商品订单在商家上传送货凭证x天后，自动收货(x是商品品类的默认自动收货时间)
     * 0 2 0 * * ?
     * 每天凌晨00:02执行
     */
    public void automaticDelivery(){
        logger.info("订单自动收货任务开始执行");
        List<BizOrder> orderList = bizOrderMapper.selectOrderList();
        if (CollectionUtils.isEmpty(orderList)){
            logger.info("订单自动收货任务执行完成");
            return;
        }
        LocalDate now = LocalDate.now();
        List<BizOrder> updateList = orderList.stream().filter(p-> !p.getDeliveryDate().toInstant().atZone(ZoneId.systemDefault()).toLocalDate().plusDays(p.getAutomaticDeliveryDate()).isAfter(now)).collect(Collectors.toList());
        if (CollectionUtils.isEmpty(orderList)){
            logger.info("订单自动收货任务执行完成");
            return;
        }
        Date nowDate =new Date();
        for (BizOrder bizOrder : updateList) {
            //修改订单状态
            logger.info("执行修改订单状态,订单修改前信息:{}", JSON.toJSONString(bizOrder));
            //需要安装,订单状态改为待安装,否则改为已完成
            if (String.valueOf(Constants.NUM_ONE).equals(bizOrder.getInstallFlag())){
                bizOrder.setStatus(OrderStatusEnum.TO_INSTALL.getCode());
            }else {
                bizOrder.setStatus(OrderStatusEnum.COMPLETED.getCode());
            }
            bizOrder.setUpdateBy("定时任务");
            bizOrder.setUpdateTime(nowDate);
            bizOrderMapper.updateByOrderNo(bizOrder);
            //保存订单操作记录
            saveOrderOperationRecord(bizOrder);
        }
        logger.info("订单自动收货任务执行完成,订单编号:{}", JSON.toJSONString(updateList.stream().map(BizOrder::getOrderNo).collect(Collectors.toList())));
    }

    private void saveOrderOperationRecord(BizOrder bizOrder){
        BizOrderOperationRecord operationRecord = new BizOrderOperationRecord();
        operationRecord.setOrderNo(bizOrder.getOrderNo());
        operationRecord.setStatus(bizOrder.getStatus());
        operationRecord.setOperator(OrderOperatorEnum.PLATFORM.getValue());
        operationRecord.setOperatorUserId(1L);
        operationRecord.setOperateType(OrderOperateDescEnum.SYS_AUTOMATIC_DELIVERY.getCode());
        EntityUtils.setCreate(operationRecord);
        bizOrderOperationRecordMapper.insertBizOrderOperationRecord(operationRecord);
    }
}
