package com.soft863.biz.service.impl;

import java.util.Date;
import java.util.List;

import com.soft863.biz.domain.staistics.BizBehaviorCaseVsStaistics;
import com.soft863.biz.domain.vo.BizHotActiveVO;
import com.soft863.biz.mapper.BizBehaviorCaseVsStaisticsMapper;
import com.soft863.biz.service.IBizBehaviorCaseVsStaisticsService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.uuid.EntityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户行为统计_装修案例浏览量和分享量统计Service业务层处理
 *
 * @author soft863
 * @date 2025-03-25
 */
@Service
public class BizBehaviorCaseVsStaisticsServiceImpl implements IBizBehaviorCaseVsStaisticsService
{
    @Autowired
    private BizBehaviorCaseVsStaisticsMapper bizBehaviorCaseVsStaisticsMapper;

    /**
     * 查询用户行为统计_装修案例浏览量和分享量统计列表
     *
     * @param bizBehaviorCaseVsStaistics 用户行为统计_装修案例浏览量和分享量统计
     * @return 用户行为统计_装修案例浏览量和分享量统计
     */
    @Override
    public List<BizBehaviorCaseVsStaistics> selectBizBehaviorCaseVsStaisticsList(BizBehaviorCaseVsStaistics bizBehaviorCaseVsStaistics)
    {
        return bizBehaviorCaseVsStaisticsMapper.selectBizBehaviorCaseVsStaisticsList(bizBehaviorCaseVsStaistics);
    }

    /**
     * 新增用户行为统计_装修案例浏览量和分享量统计
     *
     * @param bizBehaviorCaseVsStaistics 用户行为统计_装修案例浏览量和分享量统计
     * @return 结果
     */
    @Override
    public int insertBizBehaviorCaseVsStaistics(BizBehaviorCaseVsStaistics bizBehaviorCaseVsStaistics)
    {
        bizBehaviorCaseVsStaistics.setCreateBy("系统");
        bizBehaviorCaseVsStaistics.setCreateTime(new Date());
        return bizBehaviorCaseVsStaisticsMapper.insertBizBehaviorCaseVsStaistics(bizBehaviorCaseVsStaistics);
    }

    @Override
    public List<BizHotActiveVO> getCaseStatistics(Date startDate, Date endDate){
        return bizBehaviorCaseVsStaisticsMapper.getCaseStatistics(startDate, endDate);
    }
}
