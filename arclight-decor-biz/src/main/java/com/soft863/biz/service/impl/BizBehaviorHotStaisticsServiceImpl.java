package com.soft863.biz.service.impl;

import java.util.Date;
import java.util.List;

import com.soft863.biz.domain.staistics.BizBehaviorHotStaistics;
import com.soft863.biz.domain.vo.BizHotActiveVO;
import com.soft863.biz.domain.vo.BizOfferActiveVO;
import com.soft863.biz.mapper.BizBehaviorHotStaisticsMapper;
import com.soft863.biz.service.IBizBehaviorHotStaisticsService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户行为统计_热门功能统计Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class BizBehaviorHotStaisticsServiceImpl implements IBizBehaviorHotStaisticsService
{
    @Autowired
    private BizBehaviorHotStaisticsMapper bizBehaviorHotStaisticsMapper;

    /**
     * 查询用户行为统计_热门功能统计列表
     *
     * @param bizBehaviorHotStaistics 用户行为统计_热门功能统计
     * @return 用户行为统计_热门功能统计
     */
    @Override
    public List<BizBehaviorHotStaistics> selectBizBehaviorHotStaisticsList(BizBehaviorHotStaistics bizBehaviorHotStaistics)
    {
        return bizBehaviorHotStaisticsMapper.selectBizBehaviorHotStaisticsList(bizBehaviorHotStaistics);
    }

    /**
     * 新增用户行为统计_热门功能统计
     *
     * @param bizBehaviorHotStaistics 用户行为统计_热门功能统计
     * @return 结果
     */
    @Override
    public int insertBizBehaviorHotStaistics(BizBehaviorHotStaistics bizBehaviorHotStaistics)
    {
        bizBehaviorHotStaistics.setCreateTime(new Date());
        bizBehaviorHotStaistics.setCreateBy("系统");
        return bizBehaviorHotStaisticsMapper.insertBizBehaviorHotStaistics(bizBehaviorHotStaistics);
    }

    @Override
    public List<BizHotActiveVO> getHotStatistics(Date startDate, Date endDate){
        return bizBehaviorHotStaisticsMapper.getHotStatistics(startDate, endDate);
    }

    @Override
    public List<BizOfferActiveVO> getOfferStatistics(Date startDate, Date endDate,String dateStr){
        return bizBehaviorHotStaisticsMapper.getOfferStatistics(startDate, endDate,dateStr);
    }
}
