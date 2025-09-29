package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.staistics.BizBehaviorProductOrderStaistics;
import com.soft863.biz.mapper.BizBehaviorProductOrderStaisticsMapper;
import com.soft863.biz.service.IBizBehaviorProductOrderStaisticsService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户行为统计_商品下单量Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class BizBehaviorProductOrderStaisticsServiceImpl implements IBizBehaviorProductOrderStaisticsService
{
    @Autowired
    private BizBehaviorProductOrderStaisticsMapper bizBehaviorProductOrderStaisticsMapper;

    /**
     * 查询用户行为统计_商品下单量列表
     *
     * @param bizBehaviorProductOrderStaistics 用户行为统计_商品下单量
     * @return 用户行为统计_商品下单量
     */
    @Override
    public List<BizBehaviorProductOrderStaistics> selectBizBehaviorProductOrderStaisticsList(BizBehaviorProductOrderStaistics bizBehaviorProductOrderStaistics)
    {
        return bizBehaviorProductOrderStaisticsMapper.selectBizBehaviorProductOrderStaisticsList(bizBehaviorProductOrderStaistics);
    }

    /**
     * 新增用户行为统计_商品下单量
     *
     * @param bizBehaviorProductOrderStaistics 用户行为统计_商品下单量
     * @return 结果
     */
    @Override
    public int insertBizBehaviorProductOrderStaistics(BizBehaviorProductOrderStaistics bizBehaviorProductOrderStaistics)
    {
        EntityUtils.setCreate(bizBehaviorProductOrderStaistics);
        return bizBehaviorProductOrderStaisticsMapper.insertBizBehaviorProductOrderStaistics(bizBehaviorProductOrderStaistics);
    }
}
