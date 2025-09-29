package com.soft863.biz.service;

import com.soft863.biz.domain.BizMeasureHouseAppointConfig;
import com.soft863.biz.domain.BizMeasureHouseCost;

import java.util.List;

/**
 * 量房预约配置Service接口
 *
 * @author tianyakun
 * @date 2025-03-28
 */
public interface IBizMeasureHouseAppointConfigService {
    /**
     * 查询量房预约配置
     *
     * @param id 量房预约配置主键
     * @return 量房预约配置
     */
    public BizMeasureHouseAppointConfig selectBizMeasureHouseAppointConfigById(Long id);

    /**
     * 查询量房预约配置列表
     *
     * @param bizMeasureHouseAppointConfig 量房预约配置
     * @return 量房预约配置集合
     */
    public List<BizMeasureHouseAppointConfig> selectBizMeasureHouseAppointConfigList(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig);

    /**
     * 新增量房预约配置
     *
     * @param bizMeasureHouseAppointConfig 量房预约配置
     * @return 结果
     */
    public int insertBizMeasureHouseAppointConfig(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig);

    /**
     * 修改量房预约配置
     *
     * @param bizMeasureHouseAppointConfig 量房预约配置
     * @return 结果
     */
    public int updateBizMeasureHouseAppointConfig(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig);

    /**
     * 批量删除量房预约配置
     *
     * @param ids 需要删除的量房预约配置主键集合
     * @return 结果
     */
    public int deleteBizMeasureHouseAppointConfigByIds(Long[] ids);

    /**
     * 删除量房预约配置信息
     *
     * @param id 量房预约配置主键
     * @return 结果
     */
    public int deleteBizMeasureHouseAppointConfigById(Long id);

    /**
     * 获取量房费用
     *
     * @return
     */
    BizMeasureHouseCost getMeasureCost();

    /**
     * 设置量房费用
     *
     * @param bizMeasureHouseCost
     * @return
     */
    int updateMeasureCost(BizMeasureHouseCost bizMeasureHouseCost);

    /**
     * 修改量房预约配置状态
     *
     * @param bizMeasureHouseAppointConfig
     * @return
     */
    int updateStatus(BizMeasureHouseAppointConfig bizMeasureHouseAppointConfig);
}
