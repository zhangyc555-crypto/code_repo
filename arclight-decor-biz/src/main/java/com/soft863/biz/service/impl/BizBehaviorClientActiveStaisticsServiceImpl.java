package com.soft863.biz.service.impl;

import java.util.List;

import com.soft863.biz.domain.staistics.BizBehaviorClientActiveStaistics;
import com.soft863.biz.domain.vo.BizClientActiveVO;
import com.soft863.biz.mapper.BizBehaviorClientActiveStaisticsMapper;
import com.soft863.biz.service.IBizBehaviorClientActiveStaisticsService;
import com.soft863.common.utils.DateUtils;
import com.soft863.common.utils.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 用户行为统计_用户活跃量Service业务层处理
 *
 * @author soft863
 * @date 2025-04-25
 */
@Service
public class BizBehaviorClientActiveStaisticsServiceImpl implements IBizBehaviorClientActiveStaisticsService
{
    @Autowired
    private BizBehaviorClientActiveStaisticsMapper bizBehaviorClientActiveStaisticsMapper;

    /**
     * 查询用户行为统计_用户活跃量
     *
     * @param id 用户行为统计_用户活跃量主键
     * @return 用户行为统计_用户活跃量
     */
    @Override
    public BizBehaviorClientActiveStaistics selectBizBehaviorClientActiveStaisticsById(Long id)
    {
        return bizBehaviorClientActiveStaisticsMapper.selectBizBehaviorClientActiveStaisticsById(id);
    }

    /**
     * 查询用户行为统计_用户活跃量列表
     *
     * @param bizBehaviorClientActiveStaistics 用户行为统计_用户活跃量
     * @return 用户行为统计_用户活跃量
     */
    @Override
    public List<BizBehaviorClientActiveStaistics> selectBizBehaviorClientActiveStaisticsList(BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics)
    {
        return bizBehaviorClientActiveStaisticsMapper.selectBizBehaviorClientActiveStaisticsList(bizBehaviorClientActiveStaistics);
    }

    /**
     * 新增用户行为统计_用户活跃量
     *
     * @param bizBehaviorClientActiveStaistics 用户行为统计_用户活跃量
     * @return 结果
     */
    @Override
    public int insertBizBehaviorClientActiveStaistics(BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics)
    {
        /**判断当前登录人当天是否已经统计**/
        Long clientId = SecurityUtils.getUserId();
        BizBehaviorClientActiveStaistics activeStaistics = bizBehaviorClientActiveStaisticsMapper.getClientActive(clientId);
        if(activeStaistics == null){
            bizBehaviorClientActiveStaistics.setClientId(clientId);
            bizBehaviorClientActiveStaistics.setCreateTime(DateUtils.getNowDate());
            return bizBehaviorClientActiveStaisticsMapper.insertBizBehaviorClientActiveStaistics(bizBehaviorClientActiveStaistics);
        }
        return 1;
    }

    /**
     * 修改用户行为统计_用户活跃量
     *
     * @param bizBehaviorClientActiveStaistics 用户行为统计_用户活跃量
     * @return 结果
     */
    @Override
    public int updateBizBehaviorClientActiveStaistics(BizBehaviorClientActiveStaistics bizBehaviorClientActiveStaistics)
    {
        bizBehaviorClientActiveStaistics.setUpdateTime(DateUtils.getNowDate());
        return bizBehaviorClientActiveStaisticsMapper.updateBizBehaviorClientActiveStaistics(bizBehaviorClientActiveStaistics);
    }

    /**
     * 批量删除用户行为统计_用户活跃量
     *
     * @param ids 需要删除的用户行为统计_用户活跃量主键
     * @return 结果
     */
    @Override
    public int deleteBizBehaviorClientActiveStaisticsByIds(Long[] ids)
    {
        return bizBehaviorClientActiveStaisticsMapper.deleteBizBehaviorClientActiveStaisticsByIds(ids);
    }

    /**
     * 删除用户行为统计_用户活跃量信息
     *
     * @param id 用户行为统计_用户活跃量主键
     * @return 结果
     */
    @Override
    public int deleteBizBehaviorClientActiveStaisticsById(Long id)
    {
        return bizBehaviorClientActiveStaisticsMapper.deleteBizBehaviorClientActiveStaisticsById(id);
    }

    @Override
    public BizClientActiveVO getClientActiveStatistic(){
        return bizBehaviorClientActiveStaisticsMapper.getClientActiveStatistic();
    }
}
