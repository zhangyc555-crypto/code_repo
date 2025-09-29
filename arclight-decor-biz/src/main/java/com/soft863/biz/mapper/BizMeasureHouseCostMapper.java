package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizMeasureHouseCost;

import java.util.List;

/**
 * 量房费用Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-28
 */
public interface BizMeasureHouseCostMapper {
    /**
     * 查询量房费用
     *
     * @param id 量房费用主键
     * @return 量房费用
     */
    public BizMeasureHouseCost selectBizMeasureHouseCostById(Long id);

    /**
     * 查询量房费用列表
     *
     * @param bizMeasureHouseCost 量房费用
     * @return 量房费用集合
     */
    public List<BizMeasureHouseCost> selectBizMeasureHouseCostList(BizMeasureHouseCost bizMeasureHouseCost);

    /**
     * 新增量房费用
     *
     * @param bizMeasureHouseCost 量房费用
     * @return 结果
     */
    public int insertBizMeasureHouseCost(BizMeasureHouseCost bizMeasureHouseCost);

    /**
     * 修改量房费用
     *
     * @param bizMeasureHouseCost 量房费用
     * @return 结果
     */
    public int updateBizMeasureHouseCost(BizMeasureHouseCost bizMeasureHouseCost);

    /**
     * 删除量房费用
     *
     * @param id 量房费用主键
     * @return 结果
     */
    public int deleteBizMeasureHouseCostById(Long id);

    /**
     * 批量删除量房费用
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizMeasureHouseCostByIds(Long[] ids);
}
