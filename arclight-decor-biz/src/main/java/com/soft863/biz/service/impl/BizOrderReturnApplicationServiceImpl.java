package com.soft863.biz.service.impl;

import com.soft863.biz.domain.*;
import com.soft863.biz.domain.request.BizOrderReturnApplicationDisposeVO;
import com.soft863.biz.domain.request.BizOrderReturnApplicationQueryVo;
import com.soft863.biz.domain.response.BizOrderReturnApplicationStatisticsVo;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizOrderReturnApplicationService;
import com.soft863.common.constant.Constants;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import com.soft863.common.utils.bean.BeanUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import javax.annotation.Resource;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 订单退货申请Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-14
 */
@Service
public class BizOrderReturnApplicationServiceImpl implements IBizOrderReturnApplicationService {
    @Resource
    private BizOrderReturnApplicationMapper bizOrderReturnApplicationMapper;
    @Resource
    private BizOrderMapper bizOrderMapper;

    @Value("${role.supplier:}")
    private String supplier;
    @Resource
    private BizOrderProductMapper bizOrderProductMapper;
    @Resource
    private BizOrderOperationRecordMapper bizOrderOperationRecordMapper;
    @Resource
    private BizProductMapper bizProductMapper;

    /**
     * 查询订单退货申请
     *
     * @param id 订单退货申请主键
     * @return 订单退货申请
     */
    @Override
    public BizOrderReturnApplication selectBizOrderReturnApplicationById(Long id) {
        return bizOrderReturnApplicationMapper.selectBizOrderReturnApplicationById(id);
    }

    /**
     * 退货申请详细信息
     * @param id
     * @return
     */
    @Override
    public BizOrderReturnApplication returnApplicationDetail(Long id) {
        //退货申请详细信息
        BizOrderReturnApplication returnApplication = bizOrderReturnApplicationMapper.selectDetailById(id);
        if(returnApplication != null){
            //订单商品信息
            returnApplication.setOrderProductList(bizOrderProductMapper.selectListByOrderNoList(Collections.singletonList(returnApplication.getOrderNo())));
        }
        return returnApplication;
    }

    /**
     * 查询订单退货申请列表
     *
     * @param queryVo 订单退货申请
     * @return 订单退货申请
     */
    @Override
    public List<BizOrderReturnApplication> selectBizOrderReturnApplicationList(BizOrderReturnApplicationQueryVo queryVo) {
        if (SecurityUtils.haveRole(supplier)){
            //供应商只能看自己的
            queryVo.setSupplierUserId(SecurityUtils.getUserId());
        }
        if (queryVo.getEndDate()!=null){
            queryVo.setEndDate(queryVo.getEndDate().plusDays(1));
        }
        List<BizOrderReturnApplication> list = bizOrderReturnApplicationMapper.selectList(queryVo);
        if (CollectionUtils.isEmpty(list)){
            return list;
        }
        List<BizOrderProduct> orderProductList = bizOrderProductMapper.selectListByOrderNoList(list.stream().map(BizOrderReturnApplication::getOrderNo).collect(Collectors.toList()));
        Map<String, List<BizOrderProduct>> orderProductMap = orderProductList.stream().collect(Collectors.groupingBy(BizOrderProduct::getOrderNo));
        list.forEach(p->p.setOrderProductList(orderProductMap.getOrDefault(p.getOrderNo(),new ArrayList<>())));
        return list;
    }

    /**
     * 退货申请统计
     * @param queryVo
     * @return
     */
    @Override
    public BizOrderReturnApplicationStatisticsVo statistics(BizOrderReturnApplicationQueryVo queryVo) {
        if (SecurityUtils.haveRole(supplier)){
            //供应商只能看自己的
            queryVo.setSupplierUserId(SecurityUtils.getUserId());
        }
        if (queryVo.getEndDate()!=null){
            queryVo.setEndDate(queryVo.getEndDate().plusDays(1));
        }
        return bizOrderReturnApplicationMapper.statistics(queryVo);
    }

    /**
     * 处理
     * @param disposeVO
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int dispose(BizOrderReturnApplicationDisposeVO disposeVO) {
        BizOrderReturnApplication returnApplication = bizOrderReturnApplicationMapper.selectBizOrderReturnApplicationById(disposeVO.getId());
        if (returnApplication==null){
            throw new ServiceException("退货申请不存在");
        }
        if (!ReturnApplicationStatusEnum.TO_BE_PROCESSED.getCode().equals(returnApplication.getApplicationStatus())){
            throw new ServiceException("操作失败,只有待处理的申请可以操作");
        }
        BeanUtils.copyBeanProp(returnApplication,disposeVO);
        returnApplication.setApplicationStatus(String.valueOf(Constants.NUM_ONE).equals(disposeVO.getPassFlag())?ReturnApplicationStatusEnum.BEING_RETURNED.getCode():ReturnApplicationStatusEnum.HAS_REJECT.getCode());
        returnApplication.setDisposeBy(SecurityUtils.getNickName());
        returnApplication.setDisposeTime(new Date());
        EntityUtils.setUpdate(returnApplication);
        int result = bizOrderReturnApplicationMapper.updateBizOrderReturnApplication(returnApplication);
        if (result >0){
            //保存订单操作记录
            BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(returnApplication.getOrderNo());
            //修改订单退货状态
            order.setReturnStatus(String.valueOf(Constants.NUM_ONE).equals(disposeVO.getPassFlag())?OrderReturnStatusEnum.BEING_RETURNED.getCode():OrderReturnStatusEnum.HAS_REJECT.getCode());
            EntityUtils.setUpdate(order);
            bizOrderMapper.updateBizOrder(order);
            /**操作记录，判断是否退货**/
            if(String.valueOf(Constants.NUM_ONE).equals(disposeVO.getPassFlag())){
                /**确认退货**/
                order.setStatus("9");
            }else {
                /**拒绝退货**/
                order.setStatus("10");
            }
            saveOrderOperationRecord(order,disposeVO.getDisposeRemark(), OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),null,String.valueOf(Constants.NUM_ONE).equals(disposeVO.getPassFlag())?OrderOperateDescEnum.SUPPLIER_CONFIRM_RETURN.getCode():OrderOperateDescEnum.SUPPLIER_REJECT_RETURN.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 确认收货
     * @param disposeVO
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int confirmReceipt(BizOrderReturnApplicationDisposeVO disposeVO) {
        BizOrderReturnApplication returnApplication = bizOrderReturnApplicationMapper.selectBizOrderReturnApplicationById(disposeVO.getId());
        if (returnApplication==null){
            throw new ServiceException("退货申请不存在");
        }
        if (!ReturnApplicationStatusEnum.BEING_RETURNED.getCode().equals(returnApplication.getApplicationStatus())){
            throw new ServiceException("操作失败,只有退货中的申请可以确认收货");
        }
        returnApplication.setApplicationStatus(ReturnApplicationStatusEnum.COMPLETED.getCode());
        returnApplication.setReceiveBy(SecurityUtils.getNickName());
        returnApplication.setReceiveTime(new Date());
        returnApplication.setReceiveRemark(disposeVO.getReceiveRemark());
        EntityUtils.setUpdate(returnApplication);
        int result = bizOrderReturnApplicationMapper.updateBizOrderReturnApplication(returnApplication);
        if (result >0){
            BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(returnApplication.getOrderNo());
            //修改订单状态为已完成,退货状态改为已完成
            updateOrder(order);
            //修改商品库存和销量
            updateProduct(order.getOrderNo());
            //保存订单操作记录（供应商确认收货）
            order.setStatus("5");
            saveOrderOperationRecord(order,disposeVO.getReceiveRemark(), OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),null,OrderOperateDescEnum.SUPPLIER_CONFIRM_RECEIPT.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 修改商品库存和销量 扣掉的库存加回去,增加的销量减掉
     * @param orderNo
     */
    private void updateProduct(String orderNo){
        List<BizOrderProduct> bizOrderProductList = bizOrderProductMapper.selectListByOrderNoList(Collections.singletonList(orderNo));
        List<BizProduct> bizProductList=bizOrderProductList.stream().map(bizOrderProduct -> {
            BizProduct bizProduct=new BizProduct();
            bizProduct.setProductCount(bizOrderProduct.getProductCount());
            bizProduct.setProductNo(bizOrderProduct.getProductNo());
            return bizProduct;
        }).collect(Collectors.toList());
        bizProductMapper.batchUpdateByParam(bizProductList,SecurityUtils.getNickName());
    }

    private void updateOrder(BizOrder order) {
        order.setStatus(OrderStatusEnum.COMPLETED.getCode());
        order.setReturnStatus(OrderReturnStatusEnum.COMPLETED.getCode());
        EntityUtils.setUpdate(order);
        bizOrderMapper.updateBizOrder(order);
    }

    /**
     * 新增订单退货申请
     *
     * @param bizOrderReturnApplication 订单退货申请
     * 1、定制产品 上传生产凭证之后不能退货
     * 2、非定制产品 （需要安装）安装之后不能退货
     * 3、非定制产品 （不需要安装）确认收货不能退货
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int insertBizOrderReturnApplication(BizOrderReturnApplication bizOrderReturnApplication) {
        //校验是否已申请退货
        BizOrderReturnApplication selectParam=new BizOrderReturnApplication();
        selectParam.setOrderNo(bizOrderReturnApplication.getOrderNo());
        selectParam.setApplicationStatusList(Arrays.asList(ReturnApplicationStatusEnum.TO_BE_PROCESSED.getCode()
                                            ,ReturnApplicationStatusEnum.BEING_RETURNED.getCode()
                                            ,ReturnApplicationStatusEnum.COMPLETED.getCode()));
        List<BizOrderReturnApplication> applicationList = bizOrderReturnApplicationMapper.selectBizOrderReturnApplicationList(selectParam);
        if (!CollectionUtils.isEmpty(applicationList)){
            throw new ServiceException("订单已申请退货");
        }
        //校验订单状态是否可以申请退货
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderReturnApplication.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (OrderProductTypeEnum.AUXILIARY_MATERIAL.getCode().equals(order.getProductType())){
            throw new ServiceException("辅材订单不能退货");
        }
        if (OrderStatusEnum.TO_BE_CONFIRM.getCode().equals(order.getStatus())|| OrderStatusEnum.CANCELLED.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,订单不能退货");
        }
        if (String.valueOf(Constants.NUM_ONE).equals(order.getCustomFlag())&& Integer.parseInt(OrderStatusEnum.TO_SENT.getCode())<=Integer.parseInt(order.getStatus())){
            throw new ServiceException("操作失败,定制产品上传生产凭证之后不能退货");
        }
        if (String.valueOf(Constants.NUM_ZERO).equals(order.getCustomFlag())){
            if (String.valueOf(Constants.NUM_ONE).equals(order.getInstallFlag())&& Integer.parseInt(OrderStatusEnum.TO_CHECK.getCode())<=Integer.parseInt(order.getStatus())){
                throw new ServiceException("操作失败,非定制产品（需要安装）安装之后不能退货");
            }else if (String.valueOf(Constants.NUM_ZERO).equals(order.getInstallFlag())&& Integer.parseInt(OrderStatusEnum.COMPLETED.getCode())<=Integer.parseInt(order.getStatus())){
                throw new ServiceException("操作失败,非定制产品（不需要安装）确认收货不能退货");
            }
        }
        bizOrderReturnApplication.setReturnAmount(order.getOrderAmount());
        bizOrderReturnApplication.setClientId(SecurityUtils.getLoginUser().getClientId());
        EntityUtils.setCreate(bizOrderReturnApplication);
        int result = bizOrderReturnApplicationMapper.insertBizOrderReturnApplication(bizOrderReturnApplication);
        if (result >0){
            //修改订单退货状态为待处理
            order.setReturnStatus(OrderReturnStatusEnum.TO_BE_PROCESSED.getCode());
            EntityUtils.setUpdate(order);
            bizOrderMapper.updateBizOrder(order);
            //保存订单操作记录
            order.setStatus("11");
            saveOrderOperationRecord(order, bizOrderReturnApplication.getDescription() , OrderOperatorEnum.CLIENT.getValue(),SecurityUtils.getLoginUser().getClientId(),null,OrderOperateDescEnum.CLIENT_APPLY_RETURN.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 保存订单操作记录
     * @param bizOrder
     */
    private void saveOrderOperationRecord(BizOrder bizOrder,String remark,String operator,Long operatorUserId,String imageUrl,String operateType){
        BizOrderOperationRecord operationRecord = new BizOrderOperationRecord();
        operationRecord.setOrderNo(bizOrder.getOrderNo());
        operationRecord.setProofUrl(imageUrl);
        operationRecord.setStatus(bizOrder.getStatus());
        operationRecord.setOperator(operator);
        operationRecord.setOperatorUserId(operatorUserId);
        operationRecord.setRemark(remark);
        operationRecord.setOperateType(operateType);
        EntityUtils.setCreate(operationRecord);
        bizOrderOperationRecordMapper.insertBizOrderOperationRecord(operationRecord);
    }

    /**
     * 修改订单退货申请
     *
     * @param bizOrderReturnApplication 订单退货申请
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizOrderReturnApplication(BizOrderReturnApplication bizOrderReturnApplication) {
        bizOrderReturnApplication.setUpdateTime(DateUtils.getNowDate());
        return bizOrderReturnApplicationMapper.updateBizOrderReturnApplication(bizOrderReturnApplication);
    }

    /**
     * 批量删除订单退货申请
     *
     * @param ids 需要删除的订单退货申请主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizOrderReturnApplicationByIds(Long[] ids) {
        return bizOrderReturnApplicationMapper.deleteBizOrderReturnApplicationByIds(ids);
    }

    /**
     * 删除订单退货申请信息
     *
     * @param id 订单退货申请主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizOrderReturnApplicationById(Long id) {
        return bizOrderReturnApplicationMapper.deleteBizOrderReturnApplicationById(id);
    }


}
