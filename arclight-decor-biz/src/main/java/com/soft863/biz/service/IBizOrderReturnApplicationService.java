package com.soft863.biz.service;

import com.soft863.biz.domain.BizOrderReturnApplication;
import com.soft863.biz.domain.request.BizOrderReturnApplicationDisposeVO;
import com.soft863.biz.domain.request.BizOrderReturnApplicationQueryVo;
import com.soft863.biz.domain.response.BizOrderReturnApplicationStatisticsVo;

import java.util.List;

/**
 * 订单退货申请Service接口
 *
 * @author tianyakun
 * @date 2025-04-14
 */
public interface IBizOrderReturnApplicationService {
    /**
     * 查询订单退货申请
     *
     * @param id 订单退货申请主键
     * @return 订单退货申请
     */
    public BizOrderReturnApplication selectBizOrderReturnApplicationById(Long id);

    /**
     * 退货申请详细信息
     * @param id
     * @return
     */
    public BizOrderReturnApplication returnApplicationDetail(Long id);

    /**
     * 查询订单退货申请列表
     *
     * @param queryVo 订单退货申请
     * @return 订单退货申请集合
     */
    public List<BizOrderReturnApplication> selectBizOrderReturnApplicationList(BizOrderReturnApplicationQueryVo queryVo);

    /**
     * 新增订单退货申请
     *
     * @param bizOrderReturnApplication 订单退货申请
     * @return 结果
     */
    public int insertBizOrderReturnApplication(BizOrderReturnApplication bizOrderReturnApplication);

    /**
     * 修改订单退货申请
     *
     * @param bizOrderReturnApplication 订单退货申请
     * @return 结果
     */
    public int updateBizOrderReturnApplication(BizOrderReturnApplication bizOrderReturnApplication);

    /**
     * 批量删除订单退货申请
     *
     * @param ids 需要删除的订单退货申请主键集合
     * @return 结果
     */
    public int deleteBizOrderReturnApplicationByIds(Long[] ids);

    /**
     * 删除订单退货申请信息
     *
     * @param id 订单退货申请主键
     * @return 结果
     */
    public int deleteBizOrderReturnApplicationById(Long id);

    /**
     * 退货申请统计
     * @param queryVo
     * @return
     */
    BizOrderReturnApplicationStatisticsVo statistics(BizOrderReturnApplicationQueryVo queryVo);

    /**
     *  处理
     * @param disposeVO
     * @return
     */
    int dispose(BizOrderReturnApplicationDisposeVO disposeVO);

    /**
     * 确认收货
     * @param disposeVO
     * @return
     */
    int confirmReceipt(BizOrderReturnApplicationDisposeVO disposeVO);
}
