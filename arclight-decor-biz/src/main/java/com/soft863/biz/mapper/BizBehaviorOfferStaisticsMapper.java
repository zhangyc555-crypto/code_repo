package com.soft863.biz.mapper;

import com.soft863.biz.domain.staistics.BizBehaviorOfferStaistics;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 用户行为统计_装修报价使用量统计Mapper接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface BizBehaviorOfferStaisticsMapper 
{
    /**
     * 查询用户行为统计_装修报价使用量统计列表
     * 
     * @param bizBehaviorOfferStaistics 用户行为统计_装修报价使用量统计
     * @return 用户行为统计_装修报价使用量统计集合
     */
    public List<BizBehaviorOfferStaistics> selectBizBehaviorOfferStaisticsList(BizBehaviorOfferStaistics bizBehaviorOfferStaistics);

    /**
     * 新增用户行为统计_装修报价使用量统计
     * 
     * @param bizBehaviorOfferStaistics 用户行为统计_装修报价使用量统计
     * @return 结果
     */
    public int insertBizBehaviorOfferStaistics(BizBehaviorOfferStaistics bizBehaviorOfferStaistics);

    /**
     * 修改用户行为统计_装修报价使用量统计
     *
     * @param bizBehaviorOfferStaistics 用户行为统计_装修报价使用量统计
     * @return 结果
     */
    public int updateBizBehaviorOfferStaistics(BizBehaviorOfferStaistics bizBehaviorOfferStaistics);


    /**判断当天的数据是否存在**/
    public BizBehaviorOfferStaistics getTodayInfo(@Param("today") String today);
}
