package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizMeasureHouseAppoint;
import com.soft863.biz.domain.vo.WxArchitectTaskListVO;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 量房预约Mapper接口
 *
 * @author tianyakun
 * @date 2025-04-02
 */
public interface BizMeasureHouseAppointMapper
{
    /**
     * 查询量房预约
     *
     * @param id 量房预约主键
     * @return 量房预约
     */
    public BizMeasureHouseAppoint selectBizMeasureHouseAppointById(Long id);
    public BizMeasureHouseAppoint selectBizMeasureHouseAppointDetail(Long id);

    /**
     * 查询量房预约列表
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 量房预约集合
     */
    public List<BizMeasureHouseAppoint> selectBizMeasureHouseAppointList(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    public List<BizMeasureHouseAppoint> getBizMeasureHouseAppointList(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 新增量房预约
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 结果
     */
    public int insertBizMeasureHouseAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 修改量房预约
     *
     * @param bizMeasureHouseAppoint 量房预约
     * @return 结果
     */
    public int updateBizMeasureHouseAppoint(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    /**
     * 删除量房预约
     *
     * @param id 量房预约主键
     * @return 结果
     */
    public int deleteBizMeasureHouseAppointById(Long id);

    /**
     * 批量删除量房预约
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizMeasureHouseAppointByIds(Long[] ids);

    List<LocalDate> selectAppointDateList(@Param("startDate") LocalDate startDate,@Param("endDate") LocalDate endDate,@Param("architectUserId") Long architectUserId);

    Long selectCount(@Param("startTime") LocalDateTime startTime,@Param("endTime")  LocalDateTime endTime);

    Integer existByParam(BizMeasureHouseAppoint bizMeasureHouseAppoint);

    List<LocalDate> selectListByParam(@Param("dateList") List<LocalDate> dateList, @Param("architectUserId") Long architectUserId);

    WxArchitectTaskListVO selectCountByArchitectUserId(@Param("architectUserId") Long architectUserId);
}
