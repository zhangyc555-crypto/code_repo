package com.soft863.biz.service;

import com.soft863.biz.domain.staistics.BizBehaviorProductOrderStaistics;

import java.util.List;

/**
 * 用户行为统计_商品下单量Service接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface IBizBehaviorProductOrderStaisticsService 
{
    /**
     * 查询用户行为统计_商品下单量列表
     * 
     * @param bizBehaviorProductOrderStaistics 用户行为统计_商品下单量
     * @return 用户行为统计_商品下单量集合
     */
    public List<BizBehaviorProductOrderStaistics> selectBizBehaviorProductOrderStaisticsList(BizBehaviorProductOrderStaistics bizBehaviorProductOrderStaistics);

    /**
     * 新增用户行为统计_商品下单量
     * 
     * @param bizBehaviorProductOrderStaistics 用户行为统计_商品下单量
     * @return 结果
     */
    public int insertBizBehaviorProductOrderStaistics(BizBehaviorProductOrderStaistics bizBehaviorProductOrderStaistics);
}
