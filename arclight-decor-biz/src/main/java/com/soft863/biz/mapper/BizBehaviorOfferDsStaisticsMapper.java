package com.soft863.biz.mapper;

import com.soft863.biz.domain.staistics.BizBehaviorOfferDsStaistics;
import com.soft863.biz.domain.vo.BizOfferDownAShareVO;
import org.apache.ibatis.annotations.Param;

import java.util.Date;
import java.util.List;

/**
 * 用户行为统计_装修报价使用量统计Mapper接口
 * 
 * @author soft863
 * @date 2025-03-25
 */
public interface BizBehaviorOfferDsStaisticsMapper 
{

    /**
     * 查询用户行为统计_装修报价使用量统计列表
     * 
     * @param bizBehaviorOfferDsStaistics 用户行为统计_装修报价使用量统计
     * @return 用户行为统计_装修报价使用量统计集合
     */
    public List<BizBehaviorOfferDsStaistics> selectBizBehaviorOfferDsStaisticsList(BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics);

    /**
     * 新增用户行为统计_装修报价使用量统计
     * 
     * @param bizBehaviorOfferDsStaistics 用户行为统计_装修报价使用量统计
     * @return 结果
     */
    public int insertBizBehaviorOfferDsStaistics(BizBehaviorOfferDsStaistics bizBehaviorOfferDsStaistics);

    public List<BizOfferDownAShareVO> getDownAShare(@Param("startDate") Date startDate, @Param("endDate") Date endDate,
                                                    @Param("dateStr") String dateStr, @Param("type") String type);
}
