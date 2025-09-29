package com.soft863.biz.mapper;

import com.soft863.biz.domain.staistics.BizBehaviorHotStaistics;
import com.soft863.biz.domain.vo.BizHotActiveVO;
import com.soft863.biz.domain.vo.BizOfferActiveVO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 用户行为统计_热门功能统计Mapper接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface BizBehaviorHotStaisticsMapper 
{

    /**
     * 查询用户行为统计_热门功能统计列表
     * 
     * @param bizBehaviorHotStaistics 用户行为统计_热门功能统计
     * @return 用户行为统计_热门功能统计集合
     */
    public List<BizBehaviorHotStaistics> selectBizBehaviorHotStaisticsList(BizBehaviorHotStaistics bizBehaviorHotStaistics);

    /**
     * 新增用户行为统计_热门功能统计
     * 
     * @param bizBehaviorHotStaistics 用户行为统计_热门功能统计
     * @return 结果
     */
    public int insertBizBehaviorHotStaistics(BizBehaviorHotStaistics bizBehaviorHotStaistics);

    public List<BizHotActiveVO> getHotStatistics(@Param("startDate") Date startDate, @Param("endDate") Date endDate);

    /**装修报价使用量**/
    public List<BizOfferActiveVO> getOfferStatistics(@Param("startDate") Date startDate, @Param("endDate") Date endDate, @Param("dateStr") String dateStr);

}
