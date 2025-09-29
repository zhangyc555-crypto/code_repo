package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.staistics.BizBehaviorProductDealStaistics;
import com.soft863.biz.mapper.BizBehaviorProductDealStaisticsMapper;
import com.soft863.biz.service.IBizBehaviorProductDealStaisticsService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户行为统计_商品成交金额Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class BizBehaviorProductDealStaisticsServiceImpl implements IBizBehaviorProductDealStaisticsService
{
    @Autowired
    private BizBehaviorProductDealStaisticsMapper bizBehaviorProductDealStaisticsMapper;

    /**
     * 查询用户行为统计_商品成交金额列表
     *
     * @param bizBehaviorProductDealStaistics 用户行为统计_商品成交金额
     * @return 用户行为统计_商品成交金额
     */
    @Override
    public List<BizBehaviorProductDealStaistics> selectBizBehaviorProductDealStaisticsList(BizBehaviorProductDealStaistics bizBehaviorProductDealStaistics)
    {
        return bizBehaviorProductDealStaisticsMapper.selectBizBehaviorProductDealStaisticsList(bizBehaviorProductDealStaistics);
    }

    /**
     * 新增用户行为统计_商品成交金额
     *
     * @param bizBehaviorProductDealStaistics 用户行为统计_商品成交金额
     * @return 结果
     */
    @Override
    public int insertBizBehaviorProductDealStaistics(BizBehaviorProductDealStaistics bizBehaviorProductDealStaistics)
    {
        EntityUtils.setCreate(bizBehaviorProductDealStaistics);
        return bizBehaviorProductDealStaisticsMapper.insertBizBehaviorProductDealStaistics(bizBehaviorProductDealStaistics);
    }
}
