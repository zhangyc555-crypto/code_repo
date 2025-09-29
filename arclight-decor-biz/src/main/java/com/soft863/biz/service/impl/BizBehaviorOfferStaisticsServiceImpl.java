package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.staistics.BizBehaviorOfferStaistics;
import com.soft863.biz.mapper.BizBehaviorOfferStaisticsMapper;
import com.soft863.biz.service.IBizBehaviorOfferStaisticsService;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户行为统计_装修报价使用量统计Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class BizBehaviorOfferStaisticsServiceImpl implements IBizBehaviorOfferStaisticsService
{
    @Autowired
    private BizBehaviorOfferStaisticsMapper bizBehaviorOfferStaisticsMapper;

    /**
     * 查询用户行为统计_装修报价使用量统计列表
     *
     * @param bizBehaviorOfferStaistics 用户行为统计_装修报价使用量统计
     * @return 用户行为统计_装修报价使用量统计
     */
    @Override
    public List<BizBehaviorOfferStaistics> selectBizBehaviorOfferStaisticsList(BizBehaviorOfferStaistics bizBehaviorOfferStaistics)
    {
        return bizBehaviorOfferStaisticsMapper.selectBizBehaviorOfferStaisticsList(bizBehaviorOfferStaistics);
    }

    /**
     * 新增用户行为统计_装修报价使用量统计
     *
     * @param bizBehaviorOfferStaistics 用户行为统计_装修报价使用量统计
     * @return 结果
     */
    @Override
    public int insertBizBehaviorOfferStaistics(BizBehaviorOfferStaistics bizBehaviorOfferStaistics)
    {
        EntityUtils.setCreate(bizBehaviorOfferStaistics);
        return bizBehaviorOfferStaisticsMapper.insertBizBehaviorOfferStaistics(bizBehaviorOfferStaistics);
    }
}
