package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizArchitectAppointConfig;
import org.apache.ibatis.annotations.Param;

import java.util.List;

/**
 * 设计师量房预约配置Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-31
 */
public interface BizArchitectAppointConfigMapper {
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
     * @param bizArchitectAppointConfig 设计师量房预约配置
     * @return 结果
     */
    public int updateBizArchitectAppointConfig(BizArchitectAppointConfig bizArchitectAppointConfig);

    /**
     * 删除设计师量房预约配置
     *
     * @param id 设计师量房预约配置主键
     * @return 结果
     */
    public int deleteBizArchitectAppointConfigById(Long id);

    /**
     * 批量删除设计师量房预约配置
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizArchitectAppointConfigByIds(Long[] ids);

    List<BizArchitectAppointConfig> selectList(BizArchitectAppointConfig bizArchitectAppointConfig);

    int batchInsert(@Param("list") List<BizArchitectAppointConfig> insertList);


    int batchUpdate(@Param("list") List<BizArchitectAppointConfig> insertList);
}
