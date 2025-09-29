package com.soft863.biz.service;

import com.soft863.biz.domain.BizArchitectAppointConfig;
import com.soft863.biz.domain.request.BizArchitectAppointConfigUpdateVO;

import java.util.List;

/**
 * 设计师量房预约配置Service接口
 *
 * @author tianyakun
 * @date 2025-03-31
 */
public interface IBizArchitectAppointConfigService
{
    /**
     * 查询设计师量房预约配置
     *
     * @param id 设计师量房预约配置主键
     * @return 设计师量房预约配置
     */
    public BizArchitectAppointConfig selectBizArchitectAppointConfigById(Long id);

    /**
     * 查询设计师量房预约配置列表
     *
     * @param bizArchitectAppointConfig 设计师量房预约配置
     * @return 设计师量房预约配置集合
     */
    public List<BizArchitectAppointConfig> selectBizArchitectAppointConfigList(BizArchitectAppointConfig bizArchitectAppointConfig);

    /**
     * 新增设计师量房预约配置
     *
     * @param bizArchitectAppointConfig 设计师量房预约配置
     * @return 结果
     */
    public int insertBizArchitectAppointConfig(BizArchitectAppointConfig bizArchitectAppointConfig);

    /**
     * 修改设计师量房预约配置
     *
     * @return 结果
     */
    public int updateBizArchitectAppointConfig(BizArchitectAppointConfigUpdateVO updateVO);

    /**
     * 批量删除设计师量房预约配置
     *
     * @param ids 需要删除的设计师量房预约配置主键集合
     * @return 结果
     */
    public int deleteBizArchitectAppointConfigByIds(Long[] ids);

    /**
     * 删除设计师量房预约配置信息
     *
     * @param id 设计师量房预约配置主键
     * @return 结果
     */
    public int deleteBizArchitectAppointConfigById(Long id);

    /**
     * 月预约配置列表
     * @param bizArchitectAppointConfig
     * @return
     */
    List<BizArchitectAppointConfig> monthAppointConfigList(BizArchitectAppointConfig bizArchitectAppointConfig);

    /**
     * 下周预约配置列表
     * @return
     */
    List<BizArchitectAppointConfig> nextWeekAppointConfigList();

    List<BizArchitectAppointConfig> getBizArchitectAppointConfigs(BizArchitectAppointConfig bizArchitectAppointConfig);
}
