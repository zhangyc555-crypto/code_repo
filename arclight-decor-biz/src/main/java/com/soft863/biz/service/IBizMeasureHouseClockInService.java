package com.soft863.biz.service;

import com.soft863.biz.domain.BizMeasureHouseClockIn;

import java.util.List;

/**
 * 量房打卡Service接口
 *
 * @author tianyakun
 * @date 2025-04-02
 */
public interface IBizMeasureHouseClockInService {
    /**
     * 查询量房打卡
     *
     * @param id 量房打卡主键
     * @return 量房打卡
     */
    public BizMeasureHouseClockIn selectBizMeasureHouseClockInById(Long id);

    /**
     * 查询量房打卡列表
     *
     * @param bizMeasureHouseClockIn 量房打卡
     * @return 量房打卡集合
     */
    public List<BizMeasureHouseClockIn> selectBizMeasureHouseClockInList(BizMeasureHouseClockIn bizMeasureHouseClockIn);

    /**
     * 新增量房打卡
     *
     * @param bizMeasureHouseClockIn 量房打卡
     * @return 结果
     */
    public int insertBizMeasureHouseClockIn(BizMeasureHouseClockIn bizMeasureHouseClockIn);

    /**
     * 修改量房打卡
     *
     * @param bizMeasureHouseClockIn 量房打卡
     * @return 结果
     */
    public int updateBizMeasureHouseClockIn(BizMeasureHouseClockIn bizMeasureHouseClockIn);

    /**
     * 批量删除量房打卡
     *
     * @param ids 需要删除的量房打卡主键集合
     * @return 结果
     */
    public int deleteBizMeasureHouseClockInByIds(Long[] ids);

    /**
     * 删除量房打卡信息
     *
     * @param id 量房打卡主键
     * @return 结果
     */
    public int deleteBizMeasureHouseClockInById(Long id);
}
