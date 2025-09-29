package com.soft863.biz.service.impl;

import cn.binarywang.wx.miniapp.bean.WxMaSubscribeMessage;
import com.soft863.biz.domain.*;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.request.BizOrderCreateProductVo;
import com.soft863.biz.domain.request.BizOrderCreateVo;
import com.soft863.biz.domain.request.BizOrderOperateVo;
import com.soft863.biz.domain.request.BizOrderQueryVo;
import com.soft863.biz.domain.response.BizOrderStatisticsVo;
import com.soft863.biz.mapper.*;
import com.soft863.biz.service.IBizOrderService;
import com.soft863.biz.service.IWxClientAddressService;
import com.soft863.common.constant.Constants;
import com.soft863.common.core.domain.entity.SysUser;
import com.soft863.common.core.domain.entity.WxClient;
import com.soft863.common.enums.*;
import com.soft863.common.exception.ServiceException;
import com.soft863.common.utils.DateUtils;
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
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

/**
 * 订单Service业务层处理
 *
 * @author tianyakun
 * @date 2025-04-10
 */
@Service
public class BizOrderServiceImpl implements IBizOrderService {
    private final static Logger logger = LoggerFactory.getLogger(BizOrderServiceImpl.class);
    @Resource
    private BizOrderMapper bizOrderMapper;
    @Resource
    private BizOrderOperationRecordMapper bizOrderOperationRecordMapper;
    @Resource
    private BizOrderProductMapper bizOrderProductMapper;
    @Resource
    private BizProductMapper bizProductMapper;
    @Resource
    private BizAuxiliaryMaterialMapper bizAuxiliaryMaterialMapper;
    @Resource
    private SysSupplierMapper sysSupplierMapper;
    @Resource
    private WxClientAddressMapper wxClientAddressMapper;
    @Autowired
    private IWxClientAddressService wxClientAddressService;
    @Resource
    private BizOrderReturnApplicationMapper bizOrderReturnApplicationMapper;
    @Resource
    private SysUserMapper sysUserMapper;
    @Autowired
    private IPush push;

    @Value("${role.supplier:}")
    private String supplier;
    /**
     * 查询订单
     *
     * @param id 订单主键
     * @return 订单
     */
    @Override
    public BizOrder selectBizOrderById(Long id) {
        return bizOrderMapper.selectBizOrderById(id);
    }

    /**
     * 订单详情
     * @param orderNo
     * @return
     */
    @Override
    public BizOrder orderDetail(String orderNo) {
        //订单信息
        BizOrder bizOrder = bizOrderMapper.selectBizOrderByOrderNo(orderNo);
        if(bizOrder != null){
            //订单商品信息
            bizOrder.setOrderProductList(bizOrderProductMapper.selectListByOrderNoList(Collections.singletonList(orderNo)));
            //订单操作记录
            bizOrder.setOperationRecordList(bizOrderOperationRecordMapper.selectListByOrderNo(orderNo));
        }
        return bizOrder;
    }

    /**
     * 查询订单列表
     *
     * @param queryVo 订单
     * @return 订单
     */
    @Override
    public List<BizOrder> selectBizOrderList(BizOrderQueryVo queryVo) {
        if (SecurityUtils.haveRole(supplier)){
            //供应商只能看自己的
            queryVo.setSupplierUserId(SecurityUtils.getUserId());
        }
        if (queryVo.getEndDate()!=null){
            queryVo.setEndDate(queryVo.getEndDate().plusDays(1));
        }
        //退货中/已退货的订单不显示
        queryVo.setReturnStatusList(Arrays.asList(OrderReturnStatusEnum.DEFAULT.getCode(),OrderReturnStatusEnum.HAS_REJECT.getCode()));
        List<BizOrder> orderList = bizOrderMapper.selectList(queryVo);
        getOrderProduct(orderList);
        return orderList;
    }

    /**
     * 订单统计
     * @param queryVo
     * @return
     */
    @Override
    public BizOrderStatisticsVo statistics(BizOrderQueryVo queryVo) {
        if (SecurityUtils.haveRole(supplier)){
            //供应商只能看自己的
            queryVo.setSupplierUserId(SecurityUtils.getUserId());
        }
        if (queryVo.getEndDate()!=null){
            queryVo.setEndDate(queryVo.getEndDate().plusDays(1));
        }
        return bizOrderMapper.statistics(queryVo);
    }

    /**
     * 确认订单
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int confirmOrder(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_BE_CONFIRM.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,只有待确认的订单才能确认订单");
        }
        order.setStatus(OrderStatusEnum.TO_UPLOAD_PROOF.getCode());
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),null,OrderOperateDescEnum.SUPPLIER_CONFIRM.getCode());
            //发送消息
            try {
                confirmOrderPush(order,bizOrderOperateVo.getRemark());
            } catch (Exception e) {
                logger.error("确认订单发送消息失败,订单信息:{}", order, e);
            }
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 确认订单发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给供应商保存站内消息,发送企业微信消息
     * @param bizOrder
     * @param remark
     */
    private void confirmOrderPush(BizOrder bizOrder, String remark) {
        SysUser supplierUser = sysUserMapper.selectUserByUserId(bizOrder.getSupplierUserId());
        WxClient wxClient = wxClientAddressMapper.selectClientByClientId(bizOrder.getClientId());
        if (supplierUser==null){
            throw new ServiceException("供应商用户不存在或被禁用");
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.ORDER_CONFIRM).senderId(SecurityUtils.getUserId())
                .build();
        if (StringUtils.isNotBlank(remark)&&remark.length()>20){
            remark=remark.substring(0,17)+"...";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("character_string1", bizOrder.getOrderNo())
                , new WxMaSubscribeMessage.MsgData("phrase2","已确认")
                , new WxMaSubscribeMessage.MsgData("time3",LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
                , new WxMaSubscribeMessage.MsgData("thing4", remark)
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Arrays.asList(
                new PushVo.TargetUserInfo(wxClient.getOpenId(), wxClient.getId(), wxClient.getPhone(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.NOTICE,MessageType.MINI_APP_MESSAGE))
                ,new PushVo.TargetUserInfo(supplierUser.getOpenId(), supplierUser.getUserId(), supplierUser.getPhonenumber(), null, MessageTargetUserType.SUPPLIER, Arrays.asList(MessageType.NOTICE,MessageType.WE_COM_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        push.push(pushVo);
    }


    /**
     * 客户订单列表
     * @param bizOrder
     * @return
     */
    @Override
    public List<BizOrder> clientGetList(BizOrder bizOrder) {
        //只看自己的订单
        bizOrder.setClientId(SecurityUtils.getLoginUser().getUser().getClientId());
        //只能看主材订单
        bizOrder.setProductType(OrderProductTypeEnum.PRODUCT.getCode());
        //处理退货状态
        if (StringUtils.isNotBlank(bizOrder.getReturnState())&&OrderReturnStateEnum.getByCode(bizOrder.getReturnState())!=null){
            switch (OrderReturnStateEnum.getByCode(bizOrder.getReturnState())){
                case BEING_RETURNED:
                    bizOrder.setReturnStatusList(Arrays.asList(OrderReturnStatusEnum.BEING_RETURNED.getCode(),OrderReturnStatusEnum.TO_BE_PROCESSED.getCode()));
                    break;
                case COMPLETED:
                    bizOrder.setReturnStatus(OrderReturnStatusEnum.COMPLETED.getCode());
                    break;
                default:break;
            }
        }
        //订单信息
        List<BizOrder> orderList = bizOrderMapper.selectBizOrderList(bizOrder);
        getOrderProduct(orderList);
        return orderList;
    }

    /**
     * 订单商品信息
     * @param orderList
     */
    private void getOrderProduct(List<BizOrder> orderList) {
        if (CollectionUtils.isEmpty(orderList)){
            return;
        }
        List<BizOrderProduct> orderProductList = bizOrderProductMapper.selectListByOrderNoList(orderList.stream().map(BizOrder::getOrderNo).collect(Collectors.toList()));
        Map<String, List<BizOrderProduct>> orderProductMap = orderProductList.stream().collect(Collectors.groupingBy(BizOrderProduct::getOrderNo));
        orderList.forEach(p->p.setOrderProductList(orderProductMap.getOrDefault(p.getOrderNo(),new ArrayList<>())));
    }

    /**
     * 修改订单
     *
     * @param bizOrder 订单
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int updateBizOrder(BizOrder bizOrder) {
        bizOrder.setUpdateTime(DateUtils.getNowDate());
        return bizOrderMapper.updateBizOrder(bizOrder);
    }

    /**
     * 批量删除订单
     *
     * @param ids 需要删除的订单主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizOrderByIds(Long[] ids) {
        return bizOrderMapper.deleteBizOrderByIds(ids);
    }

    /**
     * 删除订单信息
     *
     * @param id 订单主键
     * @return 结果
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int deleteBizOrderById(Long id) {
        return bizOrderMapper.deleteBizOrderById(id);
    }

    /**
     * 下单
     * 以商品维度生成订单,一种商品一个订单
     * @param createVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int createOrder(BizOrderCreateVo createVo) {
        List<BizOrderCreateProductVo> productList = createVo.getProductList();
        //下单商品请求参数map key:商品id value:商品数量
        Map<Long, Long> orderCreateProductVoMap = productList.stream().collect(Collectors.toMap(BizOrderCreateProductVo::getProductId, BizOrderCreateProductVo::getProductCount));
        //查询商品信息
        List<BizProduct> bizProductList = bizProductMapper.selectByIdList(productList.stream().map(BizOrderCreateProductVo::getProductId).collect(Collectors.toList()));
        if (bizProductList.isEmpty()|| bizProductList.size() < productList.size()){
            throw new RuntimeException("下单失败,已下架商品不能下单");
        }
        //查询供应商信息
        List<SysSupplier> supplierList = sysSupplierMapper.selectBySupplierIdList(bizProductList.stream().map(BizProduct::getSupplierId).collect(Collectors.toList()));
        //供应商信息map key:供应商id value:供应商信息
        Map<Long, SysSupplier> supplierMap = supplierList.stream().collect(Collectors.toMap(SysSupplier::getId, v -> v));
        //登录用户信息
        SysUser user = SecurityUtils.getLoginUser().getUser();
        //客户地址信息
        WxClientAddress wxClientAddress = wxClientAddressMapper.selectWxClientAddressById(createVo.getClientAddressId());
        //订单商品信息列表
        List<BizOrderProduct> bizOrderProductList = new ArrayList<>();
        List<BizOrder> bizOrderList = new ArrayList<>();
        for (BizProduct bizProduct : bizProductList) {
            SysSupplier sysSupplier = supplierMap.get(bizProduct.getSupplierId());
            bizProduct.setProductCount(orderCreateProductVoMap.get(bizProduct.getId()));
            //保存订单
            BizOrder bizOrder = saveOrder(createVo, user, wxClientAddress, sysSupplier, bizProduct);
            bizOrderList.add(bizOrder);
            bizOrderProductList.addAll(getOrderProductList(bizOrder, Collections.singletonList(bizProduct)));
            //保存订单操作记录
            saveOrderOperationRecord(bizOrder,null,OrderOperatorEnum.CLIENT.getValue(),bizOrder.getClientId(),null,OrderOperateDescEnum.CLIENT_SUBMIT.getCode());
        }
        //保存订单商品信息
        bizOrderProductMapper.batchInsert(bizOrderProductList);
        //修改商品库存和销量
        bizProductMapper.batchUpdate(bizOrderProductList,user.getNickName());
        //发送消息
        createOrderPush(bizOrderList,SecurityUtils.getLoginUser().getUser());
        return Constants.NUM_ONE;
    }

    /**
     * 创建订单发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给供应商保存站内消息,发送企业微信消息
     * @param bizOrderList
     * @param clientUser
     */
    private void createOrderPush(List<BizOrder> bizOrderList, SysUser clientUser) {
        List<Long> supplierUserIdList = bizOrderList.stream().map(BizOrder::getSupplierUserId).distinct().collect(Collectors.toList());
        List<SysUser> supplierUserList = sysUserMapper.selectUserByUserIdList(supplierUserIdList);
        Map<Long, SysUser> supplierUserMap = supplierUserList.stream().collect(Collectors.toMap(SysUser::getUserId, v -> v));
        for (BizOrder bizOrder : bizOrderList) {
            try {
                SysUser supplierUser = supplierUserMap.get(bizOrder.getSupplierUserId());
                if (supplierUser==null){
                    throw new ServiceException("供应商用户不存在或被禁用");
                }
                PushVo pushVo = getCreateOrderPushVo(bizOrder, clientUser.getClientId());
                List<PushVo.TargetUserInfo> targetUserInfoList = Arrays.asList(
                        new PushVo.TargetUserInfo(clientUser.getOpenId(), clientUser.getClientId(), clientUser.getPhonenumber(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.NOTICE,MessageType.MINI_APP_MESSAGE))
                        ,new PushVo.TargetUserInfo(supplierUser.getOpenId(), supplierUser.getUserId(), supplierUser.getPhonenumber(), null, MessageTargetUserType.SUPPLIER, Arrays.asList(MessageType.NOTICE,MessageType.WE_COM_MESSAGE))
                );
                pushVo.setTargetUserInfoList(targetUserInfoList);
                push.push(pushVo);
            } catch (Exception e) {
                logger.error("客户下单后发送消息失败\n订单信息:{}\n异常信息:{}\n异常", bizOrder,e.getMessage(), e);
            }
        }
    }

    private PushVo getCreateOrderPushVo(BizOrder bizOrder,Long senderId) {
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.NEW_ORDER_REMIND).senderId(senderId)
                .build();
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("character_string1", bizOrder.getOrderNo())
                , new WxMaSubscribeMessage.MsgData("thing9",OrderSourceEnum.getDesc(bizOrder.getOrderSource()))
                , new WxMaSubscribeMessage.MsgData("amount4", bizOrder.getOrderAmount().setScale(0, RoundingMode.HALF_UP)+"元")
                , new WxMaSubscribeMessage.MsgData("thing12", bizOrder.getClientNickName())
                , new WxMaSubscribeMessage.MsgData("date8", DateUtils.parseDateToStr( DateUtils.YYYY_MM_DD_HH_MM_SS, bizOrder.getCreateTime()))
        );
        pushVo.setDataList(dataList);
        return pushVo;
    }

    /**
     * 平台创建订单
     * @param projectInfo
     * @param bizOrderProductList
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void platformCreateOrder(BizProjectInfo projectInfo, List<BizOrderProduct> bizOrderProductList) {
        //查询供应商信息
        List<SysSupplier> supplierList = sysSupplierMapper.selectBySupplierIdList(bizOrderProductList.stream().map(BizOrderProduct::getSupplierId).collect(Collectors.toList()));
        //供应商信息map key:供应商id value:供应商信息
        Map<Long, SysSupplier> supplierMap = supplierList.stream().collect(Collectors.toMap(SysSupplier::getId, v -> v));
        //客户信息
        WxClient wxClient = wxClientAddressMapper.selectClientByClientId(projectInfo.getClientId());
        //客户默认地址信息
        WxClientAddress wxClientAddress = wxClientAddressService.getDefaultAddress(projectInfo.getClientId());
        if (wxClientAddress==null){
            throw new ServiceException("创建订单失败,客户没有默认地址");
        }
        List<BizOrder> bizOrderList=new ArrayList<>();
        //订单商品信息列表
        for (BizOrderProduct bizOrderProduct : bizOrderProductList) {
            SysSupplier sysSupplier = supplierMap.get(bizOrderProduct.getSupplierId());
            //保存订单
            BizOrder bizOrder = platformSaveOrder(wxClient, wxClientAddress, sysSupplier, bizOrderProduct,projectInfo);
            bizOrderList.add(bizOrder);
            bizOrderProduct.setOrderNo(bizOrder.getOrderNo());
            EntityUtils.setCreate(bizOrderProduct);
            //保存订单操作记录
            saveOrderOperationRecord(bizOrder,null,OrderOperatorEnum.PLATFORM.getValue(),SecurityUtils.getUserId(),null,OrderOperateDescEnum.PLATFORM_SUBMIT.getCode());
        }
        //保存订单商品信息
        bizOrderProductMapper.batchInsert(bizOrderProductList);
        //修改商品库存和销量
        bizProductMapper.batchUpdate(bizOrderProductList,SecurityUtils.getNickName());
        //修改辅材库存和销量
        bizAuxiliaryMaterialMapper.batchUpdate(bizOrderProductList,SecurityUtils.getNickName());
        //发送消息
        platformCreateOrderPush(bizOrderList,wxClient);
    }

    /**
     * 平台创建订单发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给供应商保存站内消息,发送企业微信消息
     * @param bizOrderList
     * @param wxClient
     */
    private void platformCreateOrderPush(List<BizOrder> bizOrderList, WxClient wxClient) {
        SysUser clientUser=new SysUser();
        clientUser.setPhonenumber(wxClient.getPhone());
        clientUser.setClientId(wxClient.getId());
        clientUser.setOpenId(wxClient.getOpenId());
        createOrderPush(bizOrderList,clientUser);
    }

    /**
     * 取消订单
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int cancelOrder(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        int result = cancelOrder(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("8");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.CLIENT.getValue(),SecurityUtils.getLoginUser().getClientId(),null,OrderOperateDescEnum.CLIENT_CANCEL.getCode());
            //发送消息
            try {
                cancelOrderPush(order,bizOrderOperateVo.getRemark());
            } catch (Exception e) {
                logger.error("取消订单发送消息失败,订单信息:{}", order, e);
            }
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 供应商取消订单
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int supplierCancelOrder(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        int result = cancelOrder(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("8");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),null,OrderOperateDescEnum.SUPPLIER_CANCEL.getCode());
            //发送消息
            try {
                cancelOrderPush(order,bizOrderOperateVo.getRemark());
            } catch (Exception e) {
                logger.error("取消订单发送消息失败,订单信息:{}", order, e);
            }
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 取消订单发送消息
     * 给客户保存站内消息,发送小程序消息
     * 给供应商保存站内消息,发送企业微信消息
     * @param bizOrder
     * @param remark
     */
    private void cancelOrderPush(BizOrder bizOrder, String remark) {
        SysUser supplierUser = sysUserMapper.selectUserByUserId(bizOrder.getSupplierUserId());
        WxClient wxClient = wxClientAddressMapper.selectClientByClientId(bizOrder.getClientId());
        if (supplierUser==null){
            throw new ServiceException("供应商用户不存在或被禁用");
        }
        PushVo pushVo = PushVo.builder()
                .templateEnum(MessageTemplateEnum.ORDER_CANCEL).senderId(SecurityUtils.getUserId())
                .build();
        if (StringUtils.isNotBlank(remark)&&remark.length()>20){
            remark=remark.substring(0,17)+"...";
        }
        List<WxMaSubscribeMessage.MsgData> dataList = Arrays.asList(
                new WxMaSubscribeMessage.MsgData("character_string5", bizOrder.getOrderNo())
                , new WxMaSubscribeMessage.MsgData("thing1",SecurityUtils.getNickName())
                , new WxMaSubscribeMessage.MsgData("thing3",remark)
                , new WxMaSubscribeMessage.MsgData("time4",LocalDateTime.now().format(DateTimeFormatter.ofPattern(DateUtils.YYYY_MM_DD_HH_MM_SS)))
        );
        pushVo.setDataList(dataList);
        List<PushVo.TargetUserInfo> targetUserInfoList = Arrays.asList(
                new PushVo.TargetUserInfo(wxClient.getOpenId(), wxClient.getId(), wxClient.getPhone(), WeiXinMpType.CLIENT, MessageTargetUserType.CLIENT, Arrays.asList(MessageType.NOTICE,MessageType.MINI_APP_MESSAGE))
                ,new PushVo.TargetUserInfo(supplierUser.getOpenId(), supplierUser.getUserId(), supplierUser.getPhonenumber(), null, MessageTargetUserType.SUPPLIER, Arrays.asList(MessageType.NOTICE,MessageType.WE_COM_MESSAGE))
        );
        pushVo.setTargetUserInfoList(targetUserInfoList);
        push.push(pushVo);
    }

    /**
     * 上传付款凭证
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int uploadPaymentProof(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_UPLOAD_PROOF.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,只有已确认的订单才能上传付款凭证");
        }
        //校验退货状态
        verifyReturn(order.getOrderNo());
        //需要定制,订单状态改为待安装,否则改为待发货
        if (String.valueOf(Constants.NUM_ONE).equals(order.getCustomFlag())){
            order.setStatus(OrderStatusEnum.TO_PRODUCE.getCode());
        }else {
            order.setStatus(OrderStatusEnum.TO_SENT.getCode());
        }
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("3");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.PLATFORM.getValue(),SecurityUtils.getUserId(),bizOrderOperateVo.getImageUrl(),OrderOperateDescEnum.CLIENT_PAY.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 校验退货状态
     * @param orderNo
     */
    private void verifyReturn(String orderNo){
        //校验是否已申请退货
        BizOrderReturnApplication selectParam=new BizOrderReturnApplication();
        selectParam.setOrderNo(orderNo);
        selectParam.setApplicationStatusList(Arrays.asList(ReturnApplicationStatusEnum.TO_BE_PROCESSED.getCode()
                ,ReturnApplicationStatusEnum.BEING_RETURNED.getCode()
                ,ReturnApplicationStatusEnum.COMPLETED.getCode()));
        List<BizOrderReturnApplication> applicationList = bizOrderReturnApplicationMapper.selectBizOrderReturnApplicationList(selectParam);
        if (!CollectionUtils.isEmpty(applicationList)){
            throw new ServiceException("订单已申请退货,不能进行此操作");
        }
    }

    /**
     * 上传生产凭证
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int uploadProductionProof(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_PRODUCE.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,只有待生产的订单才能上传生产凭证");
        }
        //校验退货状态
        verifyReturn(order.getOrderNo());
        order.setStatus(OrderStatusEnum.TO_SENT.getCode());
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("2");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),bizOrderOperateVo.getImageUrl(),OrderOperateDescEnum.SUPPLIER_PRODUCE.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 确认发货
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int confirmDelivery(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_SENT.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,只有待发货的订单才能确认发货");
        }
        //校验退货状态
        verifyReturn(order.getOrderNo());
        order.setStatus(OrderStatusEnum.TO_RECEIVE.getCode());
        order.setTrackingNumber(bizOrderOperateVo.getTrackingNumber());
        order.setDeliveryType(bizOrderOperateVo.getDeliveryType());
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("4");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),bizOrderOperateVo.getImageUrl(),OrderOperateDescEnum.SUPPLIER_SENT.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 上传送货凭证
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int uploadDeliveryProof(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (String.valueOf(Constants.NUM_ONE).equals(order.getSupplierDeliveryFlag())){
            throw new ServiceException("订单已上传送货凭证");
        }
        if (!(OrderStatusEnum.TO_RECEIVE.getCode().equals(order.getStatus())||OrderStatusEnum.TO_INSTALL.getCode().equals(order.getStatus())||OrderStatusEnum.COMPLETED.getCode().equals(order.getStatus()))){
            throw new ServiceException("操作失败,该订单不能上传送货凭证");
        }
        //校验退货状态
        verifyReturn(order.getOrderNo());
        order.setSupplierDeliveryFlag(String.valueOf(Constants.NUM_ONE));
        //辅材订单上传送货凭证后订单状态改为已完成
        if (OrderProductTypeEnum.AUXILIARY_MATERIAL.getCode().equals(order.getProductType())){
            order.setStatus(OrderStatusEnum.COMPLETED.getCode());
        }
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("4.5");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),bizOrderOperateVo.getImageUrl(),OrderOperateDescEnum.SUPPLIER_HAS_DELIVERY.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 上传安装凭证
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int uploadInstallProof(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_INSTALL.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,只有待安装的订单才能上传安装凭证");
        }
        //校验退货状态
        verifyReturn(order.getOrderNo());
        order.setStatus(OrderStatusEnum.TO_CHECK.getCode());
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("6");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),bizOrderOperateVo.getImageUrl(),OrderOperateDescEnum.SUPPLIER_HAS_INSTALL.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 上传验收凭证
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int uploadCheckProof(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!(OrderStatusEnum.TO_CHECK.getCode().equals(order.getStatus())&&String.valueOf(Constants.NUM_ZERO).equals(order.getSupplierCheckFlag()))){
            throw new ServiceException("操作失败,只有待验收的订单才能上传验收凭证");
        }
        order.setSupplierCheckFlag(String.valueOf(Constants.NUM_ONE));
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("7.5");
            saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.SUPPLIER.getValue(),SecurityUtils.getUserId(),bizOrderOperateVo.getImageUrl(),OrderOperateDescEnum.SUPPLIER_APPLY_CLIENT_CHECK.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 取消订单
     * @param order
     * @return
     */
    private int cancelOrder(BizOrder order) {
        if (order ==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_BE_CONFIRM.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,只有待确认的订单才能取消");
        }
        order.setStatus(OrderStatusEnum.CANCELLED.getCode());
        EntityUtils.setUpdate(order);
        return bizOrderMapper.updateByOrderNo(order);
    }

    /**
     * 确认收货
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int confirmReceipt(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_RECEIVE.getCode().equals(order.getStatus())){
            throw new ServiceException("操作失败,只有待收货的订单才能确认收货");
        }
        //需要安装,订单状态改为待安装,否则改为已完成
        if (String.valueOf(Constants.NUM_ONE).equals(order.getInstallFlag())){
            order.setStatus(OrderStatusEnum.TO_INSTALL.getCode());
        }else {
            order.setStatus(OrderStatusEnum.COMPLETED.getCode());
        }
        //校验退货状态
        verifyReturn(order.getOrderNo());
        EntityUtils.setUpdate(order);
        int result = bizOrderMapper.updateByOrderNo(order);
        if (result >0){
            //保存订单操作记录
            order.setStatus("5");
            saveOrderOperationRecord(order,null,OrderOperatorEnum.CLIENT.getValue(),SecurityUtils.getLoginUser().getClientId(),null,OrderOperateDescEnum.CLIENT_CONFIRM_RECEIPT.getCode());
            return Constants.NUM_ONE;
        }
        return result;
    }

    /**
     * 验收
     * @param bizOrderOperateVo
     * @return
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public int check(BizOrderOperateVo bizOrderOperateVo) {
        BizOrder order = bizOrderMapper.selectBizOrderByOrderNo(bizOrderOperateVo.getOrderNo());
        if (order==null){
            throw new ServiceException("订单不存在");
        }
        if (!OrderStatusEnum.TO_CHECK.getCode().equals(order.getStatus())||String.valueOf(Constants.NUM_ZERO).equals(order.getSupplierCheckFlag())){
            throw new ServiceException("操作失败,只有待验收并且商家已上传过验收凭证的订单才能验收");
        }
        //验收通过
        boolean pass = String.valueOf(Constants.NUM_ONE).equals(order.getCustomFlag());
        if (pass){
            order.setStatus(OrderStatusEnum.COMPLETED.getCode());
            EntityUtils.setUpdate(order);
            bizOrderMapper.updateByOrderNo(order);
        }
        //保存订单操作记录
        order.setStatus("7");
        saveOrderOperationRecord(order,bizOrderOperateVo.getRemark(),OrderOperatorEnum.CLIENT.getValue(),SecurityUtils.getLoginUser().getClientId(),bizOrderOperateVo.getImageUrl(),pass?OrderOperateDescEnum.CLIENT_CHECK.getCode():OrderOperateDescEnum.CLIENT_REJECT_CHECK.getCode());
        return Constants.NUM_ONE;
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
     * 获取订单商品信息列表
     * @param bizOrder
     * @param products
     * @return
     */
    private List<BizOrderProduct> getOrderProductList(BizOrder bizOrder, List<BizProduct> products) {
        List<BizOrderProduct> bizOrderProductList = new ArrayList<>();
        for (BizProduct product : products) {
            BizOrderProduct bizOrderProduct = new BizOrderProduct();
            bizOrderProduct.setOrderNo(bizOrder.getOrderNo());
            bizOrderProduct.setProductName(product.getProductName());
            bizOrderProduct.setProductNo(product.getProductNo());
            bizOrderProduct.setClassificationId(product.getClassificationId());
            bizOrderProduct.setBrand(product.getBrand());
            bizOrderProduct.setPrice(product.getPrice());
            bizOrderProduct.setSales(product.getSales());
            bizOrderProduct.setStocks(product.getStocks());
            bizOrderProduct.setModel(product.getModel());
            bizOrderProduct.setSpecification(product.getSpecification());
            bizOrderProduct.setSupplierId(product.getSupplierId());
            bizOrderProduct.setSupplierName(bizOrder.getSupplierName());
            bizOrderProduct.setSupplierUserId(bizOrder.getSupplierUserId());
            bizOrderProduct.setColor(product.getColor());
            bizOrderProduct.setMaterial(product.getMaterial());
            bizOrderProduct.setProductPackage(product.getProductPackage());
            bizOrderProduct.setDescription(product.getDescription());
            bizOrderProduct.setImageUrl(product.getImageUrl());
            bizOrderProduct.setInstallFlag(product.getInstallFlag());
            bizOrderProduct.setCustomFlag(product.getCustomFlag());
            bizOrderProduct.setGraphicDescription(product.getGraphicDescription());
            bizOrderProduct.setClassificationName(product.getClassificationName());
            bizOrderProduct.setProductAmount(product.getPrice().multiply(BigDecimal.valueOf(product.getProductCount())));
            bizOrderProduct.setProductCount(product.getProductCount());
            bizOrderProduct.setProductType(bizOrder.getProductType());
            bizOrderProduct.setPriceUnit(product.getPriceUnit());
            bizOrderProduct.setInventoryUnit(product.getInventoryUnit());
            EntityUtils.setCreate(bizOrderProduct);
            bizOrderProductList.add(bizOrderProduct);
        }
        return bizOrderProductList;
    }

    /**
     * 保存订单
     * @param createVo
     * @param user
     * @param wxClientAddress
     * @param sysSupplier
     * @param product
     * @return
     */
    private BizOrder saveOrder(BizOrderCreateVo createVo, SysUser user, WxClientAddress wxClientAddress, SysSupplier sysSupplier, BizProduct product) {
        BizOrder bizOrder=new BizOrder();
        bizOrder.setClientId(user.getClientId());
        bizOrder.setClientNickName(user.getNickName());
        bizOrder.setClientUserName(user.getUserName());
        //订单来源:客户
        bizOrder.setOrderSource(OrderSourceEnum.CLIENT.getCode());
        bizOrder.setStatus(OrderStatusEnum.TO_BE_CONFIRM.getCode());
        bizOrder.setExpectedArrivalDate(createVo.getExpectedArrivalDate());
        bizOrder.setRecipientPhone(wxClientAddress.getPhone());
        bizOrder.setRecipientName(wxClientAddress.getNickName());
        bizOrder.setRecipientSex(wxClientAddress.getSex());
        bizOrder.setDeliveryAddress(wxClientAddress.getProvince()+wxClientAddress.getCity()+wxClientAddress.getDistrict()+wxClientAddress.getDetailedAddress());
        bizOrder.setSupplierId(sysSupplier.getId());
        bizOrder.setSupplierUserId(product.getSupplierUserId());
        bizOrder.setSupplierPhone(sysSupplier.getContactPhone());
        bizOrder.setSupplierContactPerson(sysSupplier.getContactPerson());
        bizOrder.setSupplierName(sysSupplier.getCompany());
        bizOrder.setSupplierAddress(sysSupplier.getCompanyAddress());
        //商品类型:商品
        bizOrder.setProductType(OrderProductTypeEnum.PRODUCT.getCode());
        bizOrder.setOrderNo(getOrderNo(OrderProductTypeEnum.PRODUCT.getCode()));
        bizOrder.setOrderAmount(product.getPrice().multiply(BigDecimal.valueOf(product.getProductCount())));
        bizOrder.setProductCount(product.getProductCount());
        bizOrder.setInstallFlag(product.getInstallFlag());
        bizOrder.setCustomFlag(product.getCustomFlag());
        bizOrder.setSupplierCheckFlag(String.valueOf(Constants.NUM_ZERO));
        bizOrder.setSupplierDeliveryFlag(String.valueOf(Constants.NUM_ZERO));
        bizOrder.setReturnStatus(OrderReturnStatusEnum.DEFAULT.getCode());
        bizOrder.setAutomaticDeliveryDate(product.getAutomaticDeliveryDate());
        EntityUtils.setCreate(bizOrder);
        bizOrderMapper.insertBizOrder(bizOrder);
        return bizOrder;
    }

    /**
     * 平台下单
     * @param wxClient
     * @param wxClientAddress
     * @param sysSupplier
     * @param bizOrderProduct
     * @param projectInfo
     * @return
     */
    private BizOrder platformSaveOrder(WxClient wxClient, WxClientAddress wxClientAddress, SysSupplier sysSupplier, BizOrderProduct bizOrderProduct, BizProjectInfo projectInfo) {
        BizOrder bizOrder=new BizOrder();
        bizOrder.setClientId(wxClient.getId());
        bizOrder.setClientNickName(wxClient.getNickName());
        bizOrder.setClientUserName(wxClient.getUserName());
        //订单来源:平台
        bizOrder.setOrderSource(OrderSourceEnum.PLATFORM.getCode());
        bizOrder.setStatus(OrderStatusEnum.TO_BE_CONFIRM.getCode());
        bizOrder.setExpectedArrivalDate(bizOrderProduct.getExpectedArrivalDate());
        bizOrder.setRecipientPhone(wxClientAddress.getPhone());
        bizOrder.setRecipientName(wxClientAddress.getNickName());
        bizOrder.setRecipientSex(wxClientAddress.getSex());
        bizOrder.setDeliveryAddress(wxClientAddress.getProvince()+wxClientAddress.getCity()+wxClientAddress.getDistrict()+wxClientAddress.getDetailedAddress());
        bizOrder.setSupplierId(sysSupplier.getId());
        bizOrder.setSupplierUserId(bizOrderProduct.getSupplierUserId());
        bizOrder.setSupplierPhone(sysSupplier.getContactPhone());
        bizOrder.setSupplierContactPerson(sysSupplier.getContactPerson());
        bizOrder.setSupplierName(sysSupplier.getCompany());
        bizOrder.setSupplierAddress(sysSupplier.getCompanyAddress());
        bizOrder.setProductType(bizOrderProduct.getProductType());
        /**生成订单**/
        bizOrder.setOrderNo(getOrderNo(bizOrderProduct.getProductType()));
        bizOrder.setOrderAmount(bizOrderProduct.getProductAmount());
        bizOrder.setProductCount(bizOrderProduct.getProductCount());
        bizOrder.setInstallFlag(bizOrderProduct.getInstallFlag());
        bizOrder.setCustomFlag(bizOrderProduct.getCustomFlag());
        bizOrder.setSupplierCheckFlag(String.valueOf(Constants.NUM_ZERO));
        bizOrder.setSupplierDeliveryFlag(String.valueOf(Constants.NUM_ZERO));
        bizOrder.setReturnStatus(OrderReturnStatusEnum.DEFAULT.getCode());
        bizOrder.setAutomaticDeliveryDate(bizOrderProduct.getAutomaticDeliveryDate());
        bizOrder.setProjectCode(projectInfo.getProjectCode());
        bizOrder.setProjectName(projectInfo.getProjectName());
        EntityUtils.setCreate(bizOrder);
        bizOrderMapper.insertBizOrder(bizOrder);
        return bizOrder;
    }

    /**
     * 获取订单编号
     * @return
     */
    private String getOrderNo(String productType) {
        LocalDateTime time = LocalDateTime.now().withMinute(0).withSecond(0).withNano(0);
        Long count = bizOrderMapper.selectCount(time, time.plusHours(1),productType);
        if(productType.equals("1")){
            /**主材商品订单**/
            return String.format("M"+CodeFormatEnum.ORDER_NO.getCode(), time.format(DateTimeFormatter.ofPattern(DateUtils.YYYYMMDDHH)), SecurityUtils.getUserId(), count + 1);
        }else {
            /**辅材商品订单**/
            return String.format("A"+CodeFormatEnum.ORDER_NO.getCode(), time.format(DateTimeFormatter.ofPattern(DateUtils.YYYYMMDDHH)), SecurityUtils.getUserId(), count + 1);
        }
    }
}
