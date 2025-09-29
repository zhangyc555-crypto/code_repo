package com.soft863.biz.service;

import com.soft863.biz.domain.staistics.BizBehaviorProductDealStaistics;

import java.util.List;

/**
 * 用户行为统计_商品成交金额Service接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface IBizBehaviorProductDealStaisticsService 
{
    /**
     * 查询用户行为统计_商品成交金额列表
     * 
     * @param bizBehaviorProductDealStaistics 用户行为统计_商品成交金额
     * @return 用户行为统计_商品成交金额集合
     */
    public List<BizBehaviorProductDealStaistics> selectBizBehaviorProductDealStaisticsList(BizBehaviorProductDealStaistics bizBehaviorProductDealStaistics);

    /**
     * 新增用户行为统计_商品成交金额
     * 
     * @param bizBehaviorProductDealStaistics 用户行为统计_商品成交金额
     * @return 结果
     */
    public int insertBizBehaviorProductDealStaistics(BizBehaviorProductDealStaistics bizBehaviorProductDealStaistics);
}
