package com.soft863.biz.mapper;

import com.soft863.biz.domain.staistics.BizBehaviorClientActiveStaistics;
import com.soft863.biz.domain.vo.BizClientActiveVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 用户行为统计_用户活跃量Mapper接口
 * 
 * @author soft863
 * @date 2025-04-25
 */
public interface BizBehaviorClientActiveStaisticsMapper 
{
    /**
     * 查询用户行为统计_用户活跃量
     * 
     * @param id 用户行为统计_用户活跃量主键
     * @return 用户行为统计_用户活跃量
     */
    public BizBehaviorClientActiveStaistics selectBizBehaviorClientActiveStaisticsById(Long id);

    /**
     * 查询用户行为统计_用户活跃量列表
     * 
     * @param bizBehaviorClientActiveStaistics 用户行为统计_用户活跃量
     * @return 用户行为统计_用户活跃量集合
     */
    public List<BizBehaviorClientActiveStaistics> selectBizBehaviorClientActiveStaisticsList(BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics);

    /**
     * 新增用户行为统计_用户活跃量
     * 
     * @param bizBehaviorClientActiveStaistics 用户行为统计_用户活跃量
     * @return 结果
     */
    public int insertBizBehaviorClientActiveStaistics(BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics);

    /**
     * 修改用户行为统计_用户活跃量
     * 
     * @param bizBehaviorClientActiveStaistics 用户行为统计_用户活跃量
     * @return 结果
     */
    public int updateBizBehaviorClientActiveStaistics(BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics);

    /**
     * 删除用户行为统计_用户活跃量
     * 
     * @param id 用户行为统计_用户活跃量主键
     * @return 结果
     */
    public int deleteBizBehaviorClientActiveStaisticsById(Long id);

    /**
     * 批量删除用户行为统计_用户活跃量
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizBehaviorClientActiveStaisticsByIds(Long[] ids);

    public BizClientActiveVO getClientActiveStatistic();

    public BizBehaviorClientActiveStaistics getClientActive(@Param("clientId") Long clientId);
}
