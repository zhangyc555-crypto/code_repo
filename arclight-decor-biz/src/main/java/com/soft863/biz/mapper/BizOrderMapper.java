package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizOrder;
import com.soft863.biz.domain.request.BizOrderQueryVo;
import com.soft863.biz.domain.response.BizOrderStatisticsVo;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-10
 */
public interface BizOrderMapper {
    /**
     * 查询订单
     *
     * @param id 订单主键
     * @return 订单
     */
    public BizOrder selectBizOrderById(Long id);

    public BizOrder selectBizOrderByOrderNo(@Param("orderNo") String orderNo);

    /**
     * 查询订单列表
     *
     * @param bizOrder 订单
     * @return 订单集合
     */
    public List<BizOrder> selectBizOrderList(BizOrder bizOrder);

    public List<BizOrder> selectList(BizOrderQueryVo queryVo);

    /**
     * 新增订单
     *
     * @param bizOrder 订单
     * @return 结果
     */
    public int insertBizOrder(BizOrder bizOrder);

    /**
     * 修改订单
     *
     * @param bizOrder 订单
     * @return 结果
     */
    public int updateBizOrder(BizOrder bizOrder);

    public int updateByOrderNo(BizOrder bizOrder);

    /**
     * 删除订单
     *
     * @param id 订单主键
     * @return 结果
     */
    public int deleteBizOrderById(Long id);

    /**
     * 批量删除订单
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizOrderByIds(Long[] ids);

    Long selectCount(@Param("startTime") LocalDateTime startTime,
                     @Param("endTime")  LocalDateTime endTime,
                     @Param("productType") String productType);

    BizOrderStatisticsVo statistics(BizOrderQueryVo queryVo);

    List<BizOrder> selectOrderList();
}
