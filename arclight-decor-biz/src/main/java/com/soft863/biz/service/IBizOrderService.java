package com.soft863.biz.service;

import com.soft863.biz.domain.BizOrder;
import com.soft863.biz.domain.BizOrderProduct;
import com.soft863.biz.domain.project.BizProjectInfo;
import com.soft863.biz.domain.request.BizOrderCreateVo;
import com.soft863.biz.domain.request.BizOrderOperateVo;
import com.soft863.biz.domain.request.BizOrderQueryVo;
import com.soft863.biz.domain.response.BizOrderStatisticsVo;

import java.util.List;

/**
 * 订单Service接口
 *
 * @author tianyakun
 * @date 2025-04-10
 */
public interface IBizOrderService {
    /**
     * 查询订单
     *
     * @param id 订单主键
     * @return 订单
     */
    public BizOrder selectBizOrderById(Long id);

    /**
     * 订单详情
     * @param orderNo
     * @return
     */
    public BizOrder orderDetail(String orderNo);

    /**
     * 查询订单列表
     *
     * @param queryVo 订单
     * @return 订单集合
     */
    public List<BizOrder> selectBizOrderList(BizOrderQueryVo queryVo);

    /**
     * 客户订单列表
     * @param bizOrder
     * @return
     */
    public List<BizOrder> clientGetList(BizOrder bizOrder);

    /**
     * 修改订单
     *
     * @param bizOrder 订单
     * @return 结果
     */
    public int updateBizOrder(BizOrder bizOrder);

    /**
     * 批量删除订单
     *
     * @param ids 需要删除的订单主键集合
     * @return 结果
     */
    public int deleteBizOrderByIds(Long[] ids);

    /**
     * 删除订单信息
     *
     * @param id 订单主键
     * @return 结果
     */
    public int deleteBizOrderById(Long id);

    /**
     * 下单
     * @param createVo
     * @return
     */
    int createOrder(BizOrderCreateVo createVo);

    /**
     * 取消订单
     * @param bizOrderOperateVo
     * @return
     */
    int cancelOrder(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 确认收货
     * @param bizOrderOperateVo
     * @return
     */
    int confirmReceipt(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 验收
     * @param bizOrderOperateVo
     * @return
     */
    int check(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 订单统计
     * @param queryVo
     * @return
     */
    BizOrderStatisticsVo statistics(BizOrderQueryVo queryVo);

    /**
     * 确认订单
     * @param bizOrderOperateVo
     * @return
     */
    int confirmOrder(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 供应商取消订单
     * @param bizOrderOperateVo
     * @return
     */
    int supplierCancelOrder(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 上传付款凭证
     * @param bizOrderOperateVo
     * @return
     */
    int uploadPaymentProof(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 上传生产凭证
     * @param bizOrderOperateVo
     * @return
     */
    int uploadProductionProof(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 确认发货
     * @param bizOrderOperateVo
     * @return
     */
    int confirmDelivery(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 上传送货凭证
     * @param bizOrderOperateVo
     * @return
     */
    int uploadDeliveryProof(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 上传安装凭证
     * @param bizOrderOperateVo
     * @return
     */
    int uploadInstallProof(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 上传验收凭证
     * @param bizOrderOperateVo
     * @return
     */
    int uploadCheckProof(BizOrderOperateVo bizOrderOperateVo);

    /**
     * 平台创建订单
     * @param projectInfo
     * @param orderProductList
     */
    void platformCreateOrder(BizProjectInfo projectInfo, List<BizOrderProduct> orderProductList);
}
