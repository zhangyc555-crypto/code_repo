package com.soft863.biz.mapper;

import com.soft863.biz.domain.staistics.BizBehaviorCaseVsStaistics;
import com.soft863.biz.domain.vo.BizHotActiveVO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 用户行为统计_装修案例浏览量和分享量统计Mapper接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface BizBehaviorCaseVsStaisticsMapper 
{

    /**
     * 查询用户行为统计_装修案例浏览量和分享量统计列表
     * 
     * @param bizBehaviorCaseVsStaistics 用户行为统计_装修案例浏览量和分享量统计
     * @return 用户行为统计_装修案例浏览量和分享量统计集合
     */
    public List<BizBehaviorCaseVsStaistics> selectBizBehaviorCaseVsStaisticsList(BizBehaviorCaseVsStaistics bizBehaviorCaseVsStaistics);

    /**
     * 新增用户行为统计_装修案例浏览量和分享量统计
     * 
     * @param bizBehaviorCaseVsStaistics 用户行为统计_装修案例浏览量和分享量统计
     * @return 结果
     */
    public int insertBizBehaviorCaseVsStaistics(BizBehaviorCaseVsStaistics bizBehaviorCaseVsStaistics);

    public List<BizHotActiveVO> getCaseStatistics(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

}
