package com.soft863.biz.mapper;

import com.soft863.biz.domain.BizArchitectCase;
import com.soft863.biz.domain.request.BizArchitectCaseListQueryVO;
import com.soft863.biz.domain.response.MyArchitectCaseStatistics;
import org.apache.ibatis.annotations.Param;

import java.time.LocalDate;
import java.util.List;

/**
 * 设计师案例Mapper接口
 *
 * @author tianyakun
 * @date 2025-03-27
 */
public interface BizArchitectCaseMapper {
    /**
     * 查询设计师案例
     *
     * @param id 设计师案例主键
     * @return 设计师案例
     */
    public BizArchitectCase selectBizArchitectCaseById(Long id);

    public BizArchitectCase getBizArchitectCaseById(@Param("id") Long id, @Param("clientId") Long clientId);

    /**
     * 查询设计师案例列表
     *
     * @param bizArchitectCase 设计师案例
     * @return 设计师案例集合
     */
    public List<BizArchitectCase> selectBizArchitectCaseList(BizArchitectCase bizArchitectCase);

    public List<BizArchitectCase> getBizArchitectCaseList(BizArchitectCase bizArchitectCase);

    /**
     * 新增设计师案例
     *
     * @param bizArchitectCase 设计师案例
     * @return 结果
     */
    public int insertBizArchitectCase(BizArchitectCase bizArchitectCase);

    /**
     * 修改设计师案例
     *
     * @param bizArchitectCase 设计师案例
     * @return 结果
     */
    public int updateBizArchitectCase(BizArchitectCase bizArchitectCase);

    /**
     * 删除设计师案例
     *
     * @param id 设计师案例主键
     * @return 结果
     */
    public int deleteBizArchitectCaseById(Long id);

    /**
     * 批量删除设计师案例
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBizArchitectCaseByIds(Long[] ids);

    /**
     * 根据设计师用户id获取案例统计
     *
     * @param userId
     * @return
     */
    MyArchitectCaseStatistics myCaseStatistics(@Param("userId") Long userId);

    Long selectCountByData(@Param("startDate") LocalDate startDate, @Param("endDate") LocalDate endDate);


    List<BizArchitectCase> fitmentCaseList(BizArchitectCaseListQueryVO queryVO);

    int incrementViews(@Param("id") Long id);
}
